package javauem;

import org.example.Searcher;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class SearcherTestCase {

    public Searcher searcher;
    public List<String> lista;

    @BeforeEach
    public void setUp() {
        searcher = new Searcher();
        lista = List.of("java", "python", "javascript", "c++");
    }

    @Test
    void searchWordTest() {
        assertTrue(searcher.searchWord("java", lista));
        assertFalse(searcher.searchWord("piton", lista));
    }

    @Test
    void getWordByIndexTest() {
        assertEquals("python", searcher.getWordByIndex(lista, 1));
        assertNull(searcher.getWordByIndex(lista, -1));
        assertNull(searcher.getWordByIndex(lista, 99));
    }

    @Test
    void searchByPrefixTest() {
        List<String> resultado = searcher.searchByPrefix("java", lista);
        assertEquals(2, resultado.size());
        assertTrue(resultado.contains("java"));
        assertTrue(resultado.contains("javascript"));
    }

    @Test
    void filterByKeywordTest() {
        List<String> resultado = searcher.filterByKeyword("script", lista);
        assertEquals(1, resultado.size());
        assertTrue(resultado.contains("javascript"));

        List<String> sinCoincidencias = searcher.filterByKeyword("R", lista);
        assertTrue(sinCoincidencias.isEmpty());
    }

    @Test
    void searchExactPhraseTest() {
        List<String> frases = List.of("hola usuario", "aprende a programar", "otro dia");
        assertTrue(searcher.searchExactPhrase("otro dia", frases));
    }
}

