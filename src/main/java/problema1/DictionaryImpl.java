package problema1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DictionaryImpl implements Dictionary {
    private final Map<String, List<String>> entries = new HashMap<>();

    @Override
    public void defineWord(String word, String definition) throws AlreadyDefinedException {
        checkNotBlank(word, "La palabra");
        checkNotBlank(definition, "La definición");
        List<String> definitions = entries.computeIfAbsent(word, w -> new ArrayList<>());
        if (definitions.contains(definition)) {
            throw new AlreadyDefinedException("Definición ya incluida para " + word + ": " + definition);
        }
        definitions.add(definition);
    }

    @Override
    public List<String> getDefinitions(String word) throws NotDefinedException {
        checkNotBlank(word, "La palabra");
        List<String> definitions = entries.get(word);
        if (definitions == null) {
            throw new NotDefinedException("No incluida en diccionario: " + word);
        }
        return new ArrayList<>(definitions);
    }

    private static void checkNotBlank(String value, String what) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(what + " no puede ser nula ni vacía");
        }
    }
}
