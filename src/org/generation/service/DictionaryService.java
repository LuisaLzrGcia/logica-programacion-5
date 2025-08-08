package org.generation.service;

import java.util.*;

public class DictionaryService {

    public Map<String, String> dictionary = new HashMap<>();

    public DictionaryService() {
        loadDictionary();
    }

    private void loadDictionary() {
        dictionary.put("casa", "house");
        dictionary.put("perro", "dog");
        dictionary.put("gato", "cat");
        dictionary.put("libro", "book");
        dictionary.put("manzana", "apple");
        dictionary.put("rojo", "red");
        dictionary.put("verde", "green");
        dictionary.put("azul", "blue");
        dictionary.put("coche", "car");
        dictionary.put("escuela", "school");
        dictionary.put("mesa", "table");
        dictionary.put("silla", "chair");
        dictionary.put("puerta", "door");
        dictionary.put("ventana", "window");
        dictionary.put("ciudad", "city");
        dictionary.put("pueblo", "town");
        dictionary.put("cielo", "sky");
        dictionary.put("mar", "sea");
        dictionary.put("rio", "river");
        dictionary.put("montaña", "mountain");
    }

    public List<String> getRandomSpanishWords(int count) {
        List<String> words = new ArrayList<>(dictionary.keySet());
        Collections.shuffle(words);
        return words.subList(0, count);
    }

    public boolean checkTranslation(String spanish, String english) {
        return dictionary.get(spanish).equalsIgnoreCase(english.trim());
    }
}
