// Forza 4 — Programmazione Orientata agli Oggetti e Laboratorio, Udine, a.a. 2026-27
package forza4;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * I vostri test: almeno cinque, scritti da voi PRIMA del codice di Forza4, partendo dal contratto
 * nei commenti di Forza4 (prepara, chiama, controlla).
 *
 * Sopra ogni test, una riga di commento, da sola, che comincia con «// Perché:» e dice quale errore
 * troverebbe nel codice di Forza4. La forma:
 *
 *     // Perché: un codice che … farebbe … invece di …
 *     @Test
 *     void unNomeCheDiceIlCaso() {
 *         Forza4 p = new Forza4();          // prepara
 *         …                                 // chiama
 *         assertEquals(…, …);               // controlla
 *     }
 *
 * Non copiate i test di Forza4Test: scrivete i vostri.
 *
 * Questo file è vostro: i test ufficiali non lo toccano. ConsegnaTest controlla che qui dentro ci
 * siano almeno cinque test, ognuno con il suo «Perché:».
 */
class MieiTest {

    /**
     * Un aiuto, se vi serve: gioca le colonne date, una dopo l'altra (comincia ROSSO), in una
     * partita nuova. Per esempio: Forza4 p = giocaTutte(new int[] {0, 0, 1});
     */
    private static Forza4 giocaTutte(int[] colonne) {
        Forza4 p = new Forza4();
        for (int c : colonne) {
            p.gioca(c);
        }
        return p;
    }

    // Perché: un codice che non dà il primo turno a ROSSO sbaglia la regola 1.
    @Test
    void cominciaRosso() {
        Forza4 p = new Forza4();
        assertEquals(Disco.ROSSO, p.getTurno());
    }

    // Perché: un codice che non impostasse il turno iniziale a ROSSO o non lasciasse tutte le caselle vuote farebbe fallire il controllo invece di avere partita vuota e turno a ROSSO.
    @Test
    void partitaNuovaCasellaVuoteTurnoRosso(){
        Forza4 p = new Forza4();
        assertEquals(Disco.ROSSO, p.getTurno());
        for(int r = 0; r < Forza4.RIGHE; r++){
            for(int c = 0; c < Forza4.COLONNE; c++){
                assertNull(p.get(r, c));
            }
        }
    }

    // Perchè: un codice che non lanciasse IllegalArgumentException per indici fuori dai limiti non rispetta contratto
    @Test
    void fuoriDaiLimiti(){
        Forza4 p = new Forza4();
        assertThrows(IllegalArgumentException.class, () -> p.get(-1, 0));
    }

    // Perchè: un codice che lanciasse eccezzioni per colonne fuori da 0-6 o return true per colonne inesistenti violerebbe il contratto
    @Test
    void isValidaColonnaFuoriIntervallo(){
        Forza4 p = new Forza4();
        assertFalse(p.isValida(-1));
        assertFalse(p.isValida(7));
    }

    // Perchè: codice che non facesse scendere il disco nella casella libera più in basso o non restituisse indice di riga violerebbe contratto
    @Test
    void giocaInserisceBassoRestituisceRiga(){
        Forza4 p = new Forza4();
        int r = p.gioca(3);
        assertEquals(0, r);
        assertEquals(Disco.ROSSO, p.get(0, 3));
        assertEquals(Disco.GIALLO, p.getTurno());
    }





    

}
