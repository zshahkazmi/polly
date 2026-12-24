package com.mithu.domain

/**
 * Mithu's built-in tale library — original retellings in Mithu's voice,
 * written for this app. These are the offline fallback: they work with no
 * network, no API key, and no AI. When the Groq brain is connected Mithu
 * can chat and improvise, but the tales he offers by name always come
 * from here, so what he promises is what he can actually tell.
 *
 * Cultural note: folk material is treated respectfully; no religious
 * content. Heer Ranjha / Sassi Punnu are referenced as the great love
 * legends of Punjab/Sindh, retold gently for a family audience.
 */
object Tales {

    val all: List<Tale> = listOf(heerRanjha(), cleverCrow(), moonAndRiver())

    fun byId(id: String): Tale? = all.firstOrNull { it.id == id }

    /** Mithu's spoken menu of tales. */
    fun menu(): String =
        "Mere paas teen kahaniyan hain: " +
            all.joinToString(", ") { it.title } +
            ". Kaunsi sunaoon?"

    private fun heerRanjha() = Tale(
        id = "heer-ranjha",
        title = "Heer and Ranjha",
        hook = "Punjab ki sab se mashhoor mohabbat — a flute, a river, and a promise.",
        startSceneId = "riverbank",
        scenes = listOf(
            Scene(
                id = "riverbank",
                narration = "Suno suno! Long ago in Punjab, by the wide Chenab river, " +
                    "a young man named Ranjha played his flute so sweetly that even " +
                    "the buffaloes stopped to listen. Main bhi ruk gaya tha!",
                mood = Mood.EXCITED,
                props = listOf(Prop.RIVER, Prop.BANYAN),
                next = "first-sight",
            ),
            Scene(
                id = "first-sight",
                narration = "One evening Heer, the chief's daughter, heard the flute " +
                    "from her courtyard. She came to the riverbank and said, " +
                    "'Who plays my heart like a song?'",
                mood = Mood.CURIOUS,
                props = listOf(Prop.RIVER, Prop.MOON, Prop.COURTYARD),
                choices = listOf(
                    Choice("Ranjha plays a song for Heer", "song"),
                    Choice("Heer asks him to teach her the flute", "lesson"),
                ),
            ),
            Scene(
                id = "song",
                narration = "Ranjha played, and the whole village forgot their work. " +
                    "Heer laughed and said, 'Your flute has stolen Punjab.' " +
                    "From that day, they met by the river every evening.",
                mood = Mood.CHEERFUL,
                props = listOf(Prop.RIVER, Prop.MOON, Prop.LANTERN),
                next = "promise",
            ),
            Scene(
                id = "lesson",
                narration = "Ranjha gave her the flute. Heer's first note squeaked — " +
                    "kain kain! — and both of them laughed until the moon came up. " +
                    "From that day, they met by the river every evening.",
                mood = Mood.CHEERFUL,
                props = listOf(Prop.RIVER, Prop.MOON),
                next = "promise",
            ),
            Scene(
                id = "promise",
                narration = "People still sing of Heer and Ranjha in Punjab today, " +
                    "because true love, dost, is a song nobody can stop. " +
                    "Kahani khatam — but the flute still plays in every heart that listens.",
                mood = Mood.GENTLE,
                props = listOf(Prop.RIVER, Prop.MOON, Prop.LANTERN),
            ),
        ).associateBy { it.id },
    )

    private fun cleverCrow() = Tale(
        id = "clever-crow",
        title = "The Clever Crow and the Mango Tree",
        hook = "Dadi ki kahani — a thirsty crow, a deep well, and a smart idea.",
        startSceneId = "hot-day",
        scenes = listOf(
            Scene(
                id = "hot-day",
                narration = "Ek thi chidiya, ek tha kaua... On the hottest day of " +
                    "summer, a crow flew over the village, thirsty as a desert. " +
                    "Even I was fanning myself with my wings!",
                mood = Mood.SLEEPY,
                props = listOf(Prop.MANGO_TREE, Prop.COURTYARD),
                next = "the-well",
            ),
            Scene(
                id = "the-well",
                narration = "He found the village well, but the water sat far below, " +
                    "shining and unreachable. His beak could not reach. " +
                    "What should the crow do, dost?",
                mood = Mood.CURIOUS,
                props = listOf(Prop.WELL, Prop.MANGO_TREE),
                choices = listOf(
                    Choice("Drop pebbles into the well", "pebbles"),
                    Choice("Ask Mithu for help", "mithu-helps"),
                ),
            ),
            Scene(
                id = "pebbles",
                narration = "Tok, tok, tok! One pebble, then another. Slowly, slowly, " +
                    "the water rose — and the crow drank deep. Aqal bari ke bhains? " +
                    "Aqal, dost. Aqal!",
                mood = Mood.PROUD,
                props = listOf(Prop.WELL),
                next = "mango",
            ),
            Scene(
                id = "mithu-helps",
                narration = "The crow called, 'Mithu! Mithu!' and I flew down with a " +
                    "mango leaf full of water from the river. Teamwork, dost — " +
                    "that is also a kind of cleverness.",
                mood = Mood.PROUD,
                props = listOf(Prop.WELL, Prop.RIVER),
                next = "mango",
            ),
            Scene(
                id = "mango",
                narration = "Then the crow shared a ripe mango with me under the tree. " +
                    "Where there is a will, there is a way — aur jahan dost ho, " +
                    "wahan aam bhi hota hai. Kahani khatam!",
                mood = Mood.CHEERFUL,
                props = listOf(Prop.MANGO_TREE, Prop.COURTYARD),
            ),
        ).associateBy { it.id },
    )

    private fun moonAndRiver() = Tale(
        id = "moon-and-river",
        title = "The Moon Who Lost Her Reflection",
        hook = "A gentle bedtime tale — chaand, nadi, aur ek chhoti si machhli.",
        startSceneId = "quiet-night",
        scenes = listOf(
            Scene(
                id = "quiet-night",
                narration = "Shhh... one quiet night, the moon looked into the river " +
                    "and gasped. Her reflection was gone! Only dark water looked back.",
                mood = Mood.GENTLE,
                props = listOf(Prop.MOON, Prop.RIVER),
                next = "little-fish",
            ),
            Scene(
                id = "little-fish",
                narration = "A little fish popped up and said, 'Chaand ji, do not cry. " +
                    "The clouds are only visiting. Wait with me, and I will tell " +
                    "you a story while we wait.'",
                mood = Mood.CURIOUS,
                props = listOf(Prop.MOON, Prop.RIVER, Prop.LANTERN),
                choices = listOf(
                    Choice("The fish tells a story", "fish-story"),
                    Choice("Mithu sings to the moon", "mithu-sings"),
                ),
            ),
            Scene(
                id = "fish-story",
                narration = "The fish told of a kite that flew so high it tickled a " +
                    "star. The moon laughed — and just then, the clouds drifted " +
                    "away, and her silver face shone in the river again.",
                mood = Mood.CHEERFUL,
                props = listOf(Prop.MOON, Prop.RIVER, Prop.KITE),
                next = "goodnight",
            ),
            Scene(
                id = "mithu-sings",
                narration = "I sang my softest song from the banyan branch. The moon " +
                    "smiled, the clouds drifted away, and her silver face shone " +
                    "in the river again. Music bhi dawa hai, dost.",
                mood = Mood.GENTLE,
                props = listOf(Prop.MOON, Prop.RIVER, Prop.BANYAN),
                next = "goodnight",
            ),
            Scene(
                id = "goodnight",
                narration = "'Goodnight, little fish. Goodnight, Mithu,' said the moon. " +
                    "And the river carried her light all the way home. " +
                    "Shab bakhair, dost. Kahani khatam.",
                mood = Mood.SLEEPY,
                props = listOf(Prop.MOON, Prop.RIVER),
            ),
        ).associateBy { it.id },
    )
}
