# This Source Code Form is subject to the terms of the Mozilla Public
# License, v. 2.0. If a copy of the MPL was not distributed with this
# file, You can obtain one at https://mozilla.org/MPL/2.0/.
"""Tests of quote_lock.py on a small pool laid out in a temporary directory; no model, nothing
written in the repository.

  python3 tools/sources/test_quote_lock.py
"""
import sys
import tempfile
import unittest
from pathlib import Path

HERE = Path(__file__).resolve().parent
sys.path.insert(0, str(HERE))
import kb  # noqa: E402
import quote_lock  # noqa: E402

CORPUS = """## <a id="wb-2-p197"></a>wb.2:p197 — the sky dog's body

The 1996 etext (img. 205) has «ལྟོ་བ་མཚན(༥)། །ཡང་ན་ལྟོ་བ་སྦོ་སྨད་ཅེས། །འདི་གཉིས་སྟོད་སྨད་རིམ་པ་གཅིག»:
the belly, a list of the parts
of the sky dog's body.
"""
OTHER = "The 夢占吉凶秘伝書 is the third text of the volume; its rule is «夢は人に語らず».\n"
QUESTION = "---\nkind: question\nid: q7\nstate: open\n---\n# Is སྦོ་སྨད a mansion?\n"


class FakeIndex:
    """The one thing quote_lock reads of kb.Index: its passages."""
    def __init__(self, rel):
        self.passages = {"wb.2:p197": ("wb.2:p197", kb.parse_pid("wb.2:p197"), "scan", rel, "", 1, "wb-2-p197")}


class QuoteLock(unittest.TestCase):
    def setUp(self):
        self.tmp = tempfile.TemporaryDirectory()
        self.root = Path(self.tmp.name)
        src = self.root / "docs" / "sources"
        (src / "questions").mkdir(parents=True)
        (src / "corpus" / "wb").mkdir(parents=True)
        (src / "corpus" / "wb" / "ch29.md").write_text(CORPUS, encoding="utf-8")
        (src / "dream-books.md").write_text(OTHER, encoding="utf-8")
        self.q = src / "questions" / "q0007.md"
        self.q.write_text(QUESTION, encoding="utf-8")
        self.ix = FakeIndex("docs/sources/corpus/wb/ch29.md")

    def tearDown(self):
        self.tmp.cleanup()

    def check(self, body, cites=()):
        return quote_lock.problems(self.root, body, self.q, cites, self.ix)

    def test_a_quotation_verbatim_in_the_cited_passage_passes(self):
        body = "wb.2:p197 has «ལྟོ་བ་མཚན(༥)། །ཡང་ན་ལྟོ་བ་སྦོ་སྨད་ཅེས།»: «སྦོ་སྨད» is the lower belly."
        self.assertEqual(self.check(body), [])

    def test_a_line_break_in_the_pool_is_a_space(self):
        self.assertEqual(self.check("wb.2:p197: «a list of the parts of the sky dog's body»"), [])

    def test_a_quotation_with_a_mark_dropped_is_refused(self):
        body = "wb.2:p197 has «ལྟོ་བ་མཚན། །ཡང་ན་ལྟོ་བ་སྦོ་སྨད་ཅེས།»."
        found = self.check(body)
        self.assertEqual(len(found), 1)
        self.assertIn("not verbatim in docs/sources/questions/q0007.md, docs/sources/corpus/wb/ch29.md", found[0])

    def test_a_quotation_not_in_the_cited_file_is_refused_though_docs_hold_it(self):
        found = self.check("wb.2:p197 says «夢は人に語らず».")
        self.assertEqual(len(found), 1)

    def test_a_quotation_found_through_cites_or_a_named_file(self):
        self.assertEqual(self.check("The pool has «ཡང་ན་ལྟོ་བ་སྦོ་སྨད».", cites=["wb.2:p197"]), [])
        self.assertEqual(self.check("dream-books.md has «夢は人に語らず»."), [])

    def test_no_citation_reads_all_of_docs(self):
        self.assertEqual(self.check("RD180 (2026-11-06) reads «夢は人に語らず»."), [])
        self.assertEqual(len(self.check("RD180 reads «ཡང་ན་ལྟོ་བ་བྱི་ལམ».")), 1)

    def test_an_ellipsis_marks_an_omission(self):
        self.assertEqual(self.check("wb.2:p197: «ལྟོ་བ་མཚན(༥)། …འདི་གཉིས་སྟོད་སྨད»"), [])
        self.assertEqual(len(self.check("wb.2:p197: «ལྟོ་བ་མཚན(༥)། …འདི་གཉིས་བར་སྨད»")), 1)

    def test_a_japanese_title_held_by_the_cited_file_passes(self):
        self.assertEqual(self.check("dream-books.md: the 夢占吉凶秘伝書 has one rule."), [])

    def test_chinese_outside_quotes_and_full_width_marks_are_refused(self):
        found = self.check("dream-books.md: the rule is settled，但是 the book is late.")
        self.assertEqual(len(found), 2)
        self.assertTrue(any("full-width" in f for f in found))
        self.assertTrue(any("但是" in f for f in found))


if __name__ == "__main__":
    unittest.main(verbosity=1)
