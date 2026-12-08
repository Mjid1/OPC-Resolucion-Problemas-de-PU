package problema1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DictionaryImplTest {

    private static final String CASA_1 = "Edificio para habitar";
    private static final String CASA_2 = "Familia o conjunto de personas que viven juntas";
    private static final String CASA_3 = "Descendencia o linaje";
    private static final String PERRO_1 = "Mamífero doméstico de la familia de los cánidos";

    private Dictionary dictionary;

    @BeforeEach
    void setUp() {
        dictionary = new DictionaryImpl();
    }

    // ---- Palabras no definidas ----

    @Test
    void getDefinitionsOnEmptyDictionaryThrowsNotDefined() {
        assertThrows(NotDefinedException.class, () -> dictionary.getDefinitions("casa"));
    }

    @Test
    void getDefinitionsOfUnknownWordThrowsNotDefined() throws AlreadyDefinedException {
        dictionary.defineWord("casa", CASA_1);

        NotDefinedException e = assertThrows(NotDefinedException.class,
                () -> dictionary.getDefinitions("perro"));
        assertTrue(e.getMessage().contains("perro"));
    }

    @Test
    void wordsAreCaseSensitive() throws AlreadyDefinedException {
        dictionary.defineWord("casa", CASA_1);

        assertThrows(NotDefinedException.class, () -> dictionary.getDefinitions("Casa"));
    }

    // ---- Añadir y consultar definiciones ----

    @Test
    void newWordIsAddedWithItsDefinition() throws NotDefinedException, AlreadyDefinedException {
        dictionary.defineWord("casa", CASA_1);

        assertEquals(List.of(CASA_1), dictionary.getDefinitions("casa"));
    }

    @Test
    void definitionsAreAddedToTheExistingOnesInOrder() throws NotDefinedException, AlreadyDefinedException {
        dictionary.defineWord("casa", CASA_1);
        dictionary.defineWord("casa", CASA_2);
        dictionary.defineWord("casa", CASA_3);

        assertEquals(List.of(CASA_1, CASA_2, CASA_3), dictionary.getDefinitions("casa"));
    }

    @Test
    void definitionsOfDifferentWordsAreKeptApart() throws NotDefinedException, AlreadyDefinedException {
        dictionary.defineWord("casa", CASA_1);
        dictionary.defineWord("perro", PERRO_1);
        dictionary.defineWord("casa", CASA_2);

        assertEquals(List.of(CASA_1, CASA_2), dictionary.getDefinitions("casa"));
        assertEquals(List.of(PERRO_1), dictionary.getDefinitions("perro"));
    }

    @Test
    void sameDefinitionCanBelongToDifferentWords() throws NotDefinedException, AlreadyDefinedException {
        dictionary.defineWord("perro", PERRO_1);
        dictionary.defineWord("can", PERRO_1);

        assertEquals(List.of(PERRO_1), dictionary.getDefinitions("perro"));
        assertEquals(List.of(PERRO_1), dictionary.getDefinitions("can"));
    }

    @Test
    void modifyingTheReturnedListDoesNotChangeTheDictionary()
            throws NotDefinedException, AlreadyDefinedException {
        dictionary.defineWord("casa", CASA_1);

        List<String> definitions = dictionary.getDefinitions("casa");
        try {
            definitions.clear();
            definitions.add("Definición añadida desde fuera");
        } catch (UnsupportedOperationException ignored) {
            // Una lista inmodificable también protege el diccionario
        }

        assertEquals(List.of(CASA_1), dictionary.getDefinitions("casa"));
    }

    // ---- Excepción adicional: definición repetida ----

    @Test
    void repeatedDefinitionThrowsAlreadyDefined() throws NotDefinedException, AlreadyDefinedException {
        dictionary.defineWord("casa", CASA_1);

        AlreadyDefinedException e = assertThrows(AlreadyDefinedException.class,
                () -> dictionary.defineWord("casa", CASA_1));
        assertTrue(e.getMessage().contains("casa"));
        assertEquals(List.of(CASA_1), dictionary.getDefinitions("casa"));
    }

    // ---- Argumentos inválidos ----

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   ", "\t"})
    void defineWordRejectsBlankWord(String word) {
        assertThrows(IllegalArgumentException.class, () -> dictionary.defineWord(word, CASA_1));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   ", "\t"})
    void defineWordRejectsBlankDefinition(String definition) {
        assertThrows(IllegalArgumentException.class, () -> dictionary.defineWord("casa", definition));
    }

    @Test
    void rejectedDefinitionDoesNotCreateTheEntry() {
        assertThrows(IllegalArgumentException.class, () -> dictionary.defineWord("casa", null));

        assertThrows(NotDefinedException.class, () -> dictionary.getDefinitions("casa"));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   "})
    void getDefinitionsRejectsBlankWord(String word) {
        assertThrows(IllegalArgumentException.class, () -> dictionary.getDefinitions(word));
    }
}
