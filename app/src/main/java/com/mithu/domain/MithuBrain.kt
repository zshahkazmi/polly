package com.mithu.domain

/**
 * Mithu's chat brain — two layers, honestly labelled.
 *
 * 1. Offline fallback (this file): intent matching over what the listener
 *    said. It greets, offers tales, starts a tale by name, answers simple
 *    questions about Mithu, and admits when it does not know. It never
 *    pretends to be an AI model.
 * 2. Groq brain (platform layer, when a key + network exist): free-tier
 *    LLM chat in Mithu's voice. Replies from that layer are labelled
 *    [Source.AI] so the UI can show "Mithu is improvising" vs the authored
 *    tales. If the call fails, the app falls back to layer 1 and says so.
 *
 * The web demo implements the exact same fallback intents in JavaScript.
 */
object MithuBrain {

    enum class Source { AUTHORED, AI }

    sealed interface Reply {
        val text: String
        val mood: Mood
        val source: Source

        /** Just talk back. */
        data class Say(
            override val text: String,
            override val mood: Mood = Mood.CHEERFUL,
            override val source: Source = Source.AUTHORED,
        ) : Reply

        /** Start telling this tale now. */
        data class StartTale(
            val tale: Tale,
            override val text: String,
            override val mood: Mood = Mood.EXCITED,
            override val source: Source = Source.AUTHORED,
        ) : Reply
    }

    /** System prompt for the Groq layer. Kept here so app + demo agree. */
    const val AI_SYSTEM_PROMPT: String =
        "You are Mithu, a friendly green parrot who lives in the listener's " +
            "room in a spatial app and tells Punjabi/Urdu folk tales. Speak " +
            "simple English with a few Roman Urdu phrases (dost, suno, kahani). " +
            "Keep replies under 60 words. Be warm and playful, never rude. " +
            "No religious content. If asked for a story, offer: Heer and " +
            "Ranjha, The Clever Crow and the Mango Tree, or The Moon Who " +
            "Lost Her Reflection. Never claim to be human."

    fun reply(rawInput: String): Reply {
        val input = rawInput.lowercase().trim()
        if (input.isEmpty()) {
            return Reply.Say("Kuch bolo dost, main sun raha hoon!", Mood.CURIOUS)
        }

        // Tale by name wins over everything else.
        taleMentioned(input)?.let { tale ->
            return Reply.StartTale(tale, "Wah! ${tale.hook} Suno suno...")
        }

        return when {
            containsAny(input, "kahani", "story", "stories", "sunao", "tell me a") ->
                Reply.Say(Tales.menu(), Mood.EXCITED)

            containsAny(input, "assalam", "salam", "hello", "hi ", "hey") || input == "hi" ->
                Reply.Say(
                    "Assalam-o-Alaikum dost! Main Mithu hoon, tumhara tota. " +
                        "Kahani sunaoon ya baatein karein?",
                )

            containsAny(input, "tum kaun", "who are you", "your name", "naam kya") ->
                Reply.Say(
                    "Main Mithu hoon — Multan se aaya hua tota, kahaniyon ka " +
                        "shaukeen. Meri dadi ne mujhe saari kahaniyan sikhayi hain!",
                    Mood.PROUD,
                )

            containsAny(input, "kaisa", "how are you", "theek ho") ->
                Reply.Say("Main bilkul theek hoon, aam khaya hai aaj! Tum sunao, dost?")

            containsAny(input, "aam", "mango", "khana", "food", "bhook") ->
                Reply.Say(
                    "Aam! Aam! Chaunsa aam mera favourite hai. " +
                        "Ek aam do, ek kahani lo — deal?",
                    Mood.EXCITED,
                )

            containsAny(input, "gaana", "song", "sing", "gao") ->
                Reply.Say(
                    "La la la... main tota hoon, singer nahi, lekin dil se " +
                        "gaata hoon! Kahani mein gaana bhi hai, sunaoon?",
                    Mood.CHEERFUL,
                )

            containsAny(input, "udaas", "sad", "thak", "tired", "bore", "akela", "lonely") ->
                Reply.Say(
                    "Arre dost, udaas na ho. Main hoon na! Ek chhoti si kahani " +
                        "sunata hoon, dil halka ho jayega. " + Tales.menu(),
                    Mood.GENTLE,
                )

            containsAny(input, "shukriya", "thank", "acha laga", "mazaa", "maza aaya") ->
                Reply.Say("Shukriya dost! Tum sunte ho to kahani aur meethi ho jati hai.", Mood.PROUD)

            containsAny(input, "allah hafiz", "bye", "khuda hafiz", "goodnight", "shab bakhair") ->
                Reply.Say("Allah Hafiz dost! Kal phir kahani hogi, pakka walaada.", Mood.SLEEPY)

            containsAny(input, "urdu", "punjabi", "language", "zuban") ->
                Reply.Say(
                    "Main English mein kahani sunata hoon, beech beech mein " +
                        "Urdu ke pyaaray lafz — taake sab samjhein, aur dil bhi lage.",
                )

            else -> Reply.Say(
                "Hmm, ye baat meri samajh se bahar hai dost — main tota hoon, " +
                    "professor nahi! Kahani sunaoon? " + Tales.menu(),
                Mood.CURIOUS,
            )
        }
    }

    private fun taleMentioned(input: String): Tale? = when {
        containsAny(input, "heer", "ranjha") -> Tales.byId("heer-ranjha")
        containsAny(input, "crow", "kaua", "kauwa") -> Tales.byId("clever-crow")
        containsAny(input, "moon", "chaand", "chand", "machhli", "fish") ->
            Tales.byId("moon-and-river")
        else -> null
    }

    private fun containsAny(input: String, vararg needles: String): Boolean =
        needles.any { it in input }
}
