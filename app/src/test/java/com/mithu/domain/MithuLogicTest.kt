package com.mithu.domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Test

class MithuLogicTest {

    @Test
    fun everyTaleIsStructurallySound() {
        for (tale in Tales.all) {
            val problems = tale.validate()
            assertTrue("${tale.id}: $problems", problems.isEmpty())
        }
    }

    @Test
    fun everyTaleHasABranchAndAnEnding() {
        for (tale in Tales.all) {
            assertTrue("${tale.id} needs a choice moment", tale.scenes.values.any { it.isBranch })
            assertTrue("${tale.id} needs an ending", tale.scenes.values.any { it.isEnding })
        }
    }

    @Test
    fun engineWalksAuthoredPathAndBranches() {
        val tale = Tales.byId("heer-ranjha")!!
        val engine = StoryEngine(tale)
        assertEquals("riverbank", engine.current.id)
        engine.advance()
        assertEquals("first-sight", engine.current.id)
        assertTrue(engine.current.isBranch)
        engine.choose(1) // teach her the flute
        assertEquals("lesson", engine.current.id)
        engine.advance()
        assertEquals("promise", engine.current.id)
        assertTrue(engine.finished)
        assertNull(engine.advance())
        assertEquals(listOf("riverbank", "first-sight", "lesson", "promise"), engine.path)
    }

    @Test
    fun engineRefusesToSkipAChoice() {
        val engine = StoryEngine(Tales.byId("clever-crow")!!)
        engine.advance() // the-well, a branch
        try {
            engine.advance()
            fail("advance() past a branch must throw")
        } catch (expected: IllegalStateException) {
            // listener must choose — engine never picks for them
        }
    }

    @Test
    fun engineRejectsBadChoiceIndex() {
        val engine = StoryEngine(Tales.byId("moon-and-river")!!)
        engine.advance()
        try {
            engine.choose(99)
            fail("out-of-range choice must throw")
        } catch (expected: IllegalArgumentException) {
            // expected
        }
    }

    @Test
    fun brainStartsTaleByName() {
        val reply = MithuBrain.reply("Heer Ranjha sunao")
        assertTrue(reply is MithuBrain.Reply.StartTale)
        assertEquals("heer-ranjha", (reply as MithuBrain.Reply.StartTale).tale.id)
        assertEquals(MithuBrain.Source.AUTHORED, reply.source)
    }

    @Test
    fun brainOffersMenuWhenAskedForStory() {
        val reply = MithuBrain.reply("koi kahani sunao")
        assertTrue(reply.text.contains("Heer and Ranjha"))
        assertTrue(reply.text.contains("Clever Crow"))
    }

    @Test
    fun brainAdmitsWhenItDoesNotKnow() {
        val reply = MithuBrain.reply("quantum physics samjhao")
        assertTrue(reply.text.contains("samajh se bahar"))
        assertEquals(MithuBrain.Source.AUTHORED, reply.source)
    }

    @Test
    fun brainGreetsAndSaysGoodbye() {
        assertTrue(MithuBrain.reply("Assalam-o-Alaikum").text.contains("Mithu"))
        assertEquals(Mood.SLEEPY, MithuBrain.reply("Allah Hafiz").mood)
    }

    @Test
    fun menuListsEveryTale() {
        val menu = Tales.menu()
        for (tale in Tales.all) assertTrue(menu.contains(tale.title))
        assertFalse(menu.isBlank())
    }
}
