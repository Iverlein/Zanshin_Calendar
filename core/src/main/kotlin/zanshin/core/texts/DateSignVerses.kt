/* This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/. */

package zanshin.core.texts

import zanshin.core.tibetan.Trigram
import zanshin.core.tibetan.Trigram.*

/**
 * What the White Beryl names good and to avoid when a trigram or a sme ba rises on the date (vol. 2, ch. 33,
 * pp. 365–367, read on the Gser thang reprint in docs/sources/lunar-day-signs.md, *The date's trigram and sme ba
 * in WB's chapter 33*), as catalog wording keys in the verse's order (ROADMAP O13, the owner, 2026-12-02: weighed,
 * WB above the boxes). Left out: the words the reading leaves doubtful or unexplained (li's *hom* offering and
 * *ma tshun*, khon's *sgab gcod* and the place of quarrel, dwa's line of descendants, hidden bride and aims to the
 * east, kham's field channels, sent oath and the earth's *gnyan*, gin's dagger averting and *che 'don*, zin's white
 * oath, zon's forbidden oath and *'du long*, the one-white's child set up, the three-blue's *ne'u gsing* and the
 * bride's god, the four-green's widow, the five-yellow's *sa 'du* feast, the six-white's filth, the seven-red's
 * *dmar zhab* and *tshom sgrig*, the eight-white's auspicious words and defilement, the nine-red's ransoms) and
 * khen's customs, which are no works. Each sign's remedy from p. 367 is the reading's Remedy row.
 */
internal object DateSignVerses {
    val TRIGRAM: Map<Trigram, Pair<List<String>, List<String>>> = mapOf(
        LI to Pair(listOf("casting_iron_and_clay"), listOf("red_work", "taking_a_bride", "theft", "robbery", "reconciliation")),
        KHON to Pair(
            listOf("closing_the_earth_door", "felling_trees", "suppressing"),
            listOf("laying_foundations", "hiding_a_corpse", "councils", "bathing"),
        ),
        DWA to Pair(
            listOf("oaths", "drawing_the_effigy", "theft", "robbery", "felling_trees"),
            listOf("burning_a_lepers_corpse", "leading_an_army"),
        ),
        KHEN to Pair(
            listOf("closing_the_sky_door", "sending_a_gyalpo_thread_cross", "meeting_great_people", "virtuous_work"),
            listOf("laying_foundations", "roofing", "buying_and_selling_birds_and_dogs"),
        ),
        KHAM to Pair(
            listOf("offerings_to_the_nagas_and_gods", "sending_hail", "ironwork", "averting_rites"),
            listOf("crossing_a_great_river", "fishing", "attacking_enemies"),
        ),
        GIN to Pair(
            listOf("offerings_to_deities", "entering_the_dharma", "suppressing", "breaking_in_horses_and_livestock", "roofing", "laying_foundations"),
            listOf("reciting_scripture", "trade"),
        ),
        ZIN to Pair(listOf("offerings_to_deities", "putting_on_ornaments", "planting_trees", "laying_foundations"), listOf("felling_trees")),
        ZON to Pair(listOf("mantra_recitation", "averting_rites", "fierce_rites", "taming_the_mad"), listOf("setting_up_a_mortar_or_hand_mill")),
    )

    /** By the sme ba's number, one to nine. */
    val SME_BA: Map<Int, Pair<List<String>, List<String>>> = mapOf(
        1 to Pair(listOf("bathing", "offerings_to_the_nagas_and_gods"), listOf("taking_a_small_child_out_of_the_door")),
        2 to Pair(
            listOf("offerings_to_the_demons", "sorcery", "suppressing", "averting_rites"),
            listOf("mourning", "night_journeys", "taking_a_bride", "offerings_to_deities"),
        ),
        3 to Pair(listOf("naga_rites", "offerings_to_the_earth_lords"), listOf("felling_trees", "digging_ponds_and_wells")),
        4 to Pair(
            listOf("offerings_and_tormas", "offerings_to_the_eight_nagas", "medical_treatment", "preparing_medicine"),
            listOf("taking_a_small_child_out_of_the_door", "washing_the_hair"),
        ),
        5 to Pair(listOf("offerings_to_the_gyalpo", "restoring_temples", "consecration", "ordination", "teaching_dharma"), listOf("taking_in_a_dog")),
        6 to Pair(
            listOf("offerings_to_deities", "prosperity_rites", "bathing", "confession", "moving_house", "taking_a_bride"),
            listOf("mourning", "quarrels"),
        ),
        7 to Pair(listOf("offerings_to_the_planets_tsen_and_mu"), listOf("war", "robbery")),
        8 to Pair(
            listOf("offerings_to_deities", "bathing", "fulfilment_and_confession", "smoke_purification", "taking_a_bride", "fulfilling_the_protectors"),
            listOf("work_on_the_hearth"),
        ),
        9 to Pair(listOf("long_life_and_prosperity_rites", "trade"), emptyList()),
    )
}
