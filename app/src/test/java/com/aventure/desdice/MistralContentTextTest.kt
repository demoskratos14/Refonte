package com.aventure.desdice

import org.json.JSONArray
import org.junit.Assert.assertEquals
import org.junit.Test

/** Décodage du contenu d'un message Mistral (chaîne, ou liste de morceaux "text" / "thinking"). */
class MistralContentTextTest {

    @Test
    fun chaineSimple_estRenduTelleQuelle() {
        assertEquals("Il était une fois", MistralClient.contentText("Il était une fois"))
    }

    @Test
    fun morceauxThinkingEtText_ignorentLesPensees() {
        // Format réellement reçu en mode raisonnement : "thinking" contient lui-même une liste.
        val content = JSONArray(
            """[{"type":"thinking","thinking":[{"type":"text","text":"L'utilisateur a lancé un dé"}]},
                {"type":"text","text":"La porte "},
                {"type":"text","text":"s'ouvre."}]"""
        )
        assertEquals("La porte s'ouvre.", MistralClient.contentText(content))
    }

    @Test
    fun seulementDesPensees_donneUnTexteVide() {
        val content = JSONArray("""[{"type":"thinking","thinking":[{"type":"text","text":"hmm"}]}]""")
        assertEquals("", MistralClient.contentText(content))
    }

    @Test
    fun contenuNul_donneUnTexteVide() {
        assertEquals("", MistralClient.contentText(null))
    }
}
