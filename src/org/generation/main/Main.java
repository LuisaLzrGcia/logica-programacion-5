package org.generation.main;

import org.generation.service.DictionaryService;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DictionaryService service = new DictionaryService();

        int correct = 0;
        int incorrect = 0;

        List<String> randomWords = service.getRandomSpanishWords(5);

        System.out.println("Traduce las siguientes palabras al inglés:");

        for (String spanish : randomWords) {
            System.out.print(spanish + ": ");
            String answer = sc.nextLine();

            if (service.checkTranslation(spanish, answer)) {
                System.out.println("Correcto");
                correct++;
            } else {
                System.out.println("Incorrecto. Respuesta correcta: " + service.dictionary.get(spanish));
                incorrect++;
            }
        }

        System.out.println("\nResultados:");
        System.out.println(" Correctas: " + correct);
        System.out.println(" Incorrectas: " + incorrect);

        sc.close();
    }
}
