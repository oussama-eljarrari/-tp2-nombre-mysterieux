package com.tp2.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class JeuBeanTest {

    @Test
    void etatInitialValide() {
        JeuBean jeu = new JeuBean();

        assertTrue(jeu.getNombreMysterieux() >= JeuBean.MIN && jeu.getNombreMysterieux() <= JeuBean.MAX);
        assertNull(jeu.getNombreSaisi());
        assertEquals(0, jeu.getNbTentatives());
        assertEquals(3, jeu.getMaxTentatives());
        assertEquals("", jeu.getMessage());
        assertFalse(jeu.isTrouve());
        assertFalse(jeu.isPerdu());
    }

    @Test
    void propositionPlusPetite() {
        JeuBean jeu = new JeuBean(50);

        jeu.verifier(30);

        assertEquals(30, jeu.getNombreSaisi());
        assertEquals(1, jeu.getNbTentatives());
        assertFalse(jeu.isTrouve());
        assertFalse(jeu.isPerdu());
        assertEquals("Le nombre que vous avez saisi est plus petit que le nombre recherché", jeu.getMessage());
    }

    @Test
    void propositionPlusGrande() {
        JeuBean jeu = new JeuBean(50);

        jeu.verifier(80);

        assertEquals(80, jeu.getNombreSaisi());
        assertEquals(1, jeu.getNbTentatives());
        assertFalse(jeu.isTrouve());
        assertFalse(jeu.isPerdu());
        assertEquals("Le nombre que vous avez saisi est plus grand que le nombre recherché", jeu.getMessage());
    }

    @Test
    void victoirePremiereTentative() {
        JeuBean jeu = new JeuBean(42);

        jeu.verifier(42);

        assertEquals(1, jeu.getNbTentatives());
        assertTrue(jeu.isTrouve());
        assertFalse(jeu.isPerdu());
    }

    @Test
    void victoireDerniereTentativeNestPasPerdue() {
        JeuBean jeu = new JeuBean(42);

        jeu.verifier(10);
        jeu.verifier(80);
        jeu.verifier(42);

        assertEquals(3, jeu.getNbTentatives());
        assertTrue(jeu.isTrouve());
        assertFalse(jeu.isPerdu(), "Trouver au 3e essai ne doit jamais être considéré comme perdu");
    }

    @Test
    void defaiteApresTroisTentativesEtBlocageSuite() {
        JeuBean jeu = new JeuBean(42);

        jeu.verifier(10);
        jeu.verifier(20);
        assertFalse(jeu.isPerdu());

        jeu.verifier(30);
        assertEquals(3, jeu.getNbTentatives());
        assertFalse(jeu.isTrouve());
        assertTrue(jeu.isPerdu());

        // Une tentative supplémentaire après défaite doit être ignorée
        jeu.verifier(42);
        assertEquals(3, jeu.getNbTentatives());
        assertFalse(jeu.isTrouve());
        assertTrue(jeu.isPerdu());
    }

    @Test
    void reinitialiserRemetPartieAZero() {
        JeuBean jeu = new JeuBean(42);
        jeu.verifier(10);
        jeu.verifier(20);
        jeu.verifier(30);
        assertTrue(jeu.isPerdu());

        jeu.reinitialiser();

        assertTrue(jeu.getNombreMysterieux() >= JeuBean.MIN && jeu.getNombreMysterieux() <= JeuBean.MAX);
        assertNull(jeu.getNombreSaisi());
        assertEquals(0, jeu.getNbTentatives());
        assertEquals("", jeu.getMessage());
        assertFalse(jeu.isTrouve());
        assertFalse(jeu.isPerdu());
    }
}
