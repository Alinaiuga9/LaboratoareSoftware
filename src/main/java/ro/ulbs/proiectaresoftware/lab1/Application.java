package ro.ulbs.proiectaresoftware.lab1;

public class Application {

    // Metodă care execută cerințele b și c
    public void ruleazaLaboratorul() {
        // b) Generare alfabet
        String alfabet = "";
        for (char c = 'a'; c <= 'z'; c++) {
            alfabet += c;
        }

        System.out.println("Litere mici: " + alfabet.toLowerCase());
        System.out.println("Majuscule:   " + alfabet.toUpperCase());
        System.out.println("---");

        // c) Segmentare în Array
        String vocale = "aeiou";
        int nrVocale = 0;
        for (int i = 0; i < alfabet.length(); i++) {
            if (vocale.indexOf(alfabet.charAt(i)) != -1) nrVocale++;
        }

        String[] array = new String[nrVocale];
        int index = 0;
        int start = -1;

        for (int i = 0; i < alfabet.length(); i++) {
            if (vocale.indexOf(alfabet.charAt(i)) != -1) {
                if (start != -1) {
                    array[index++] = alfabet.substring(start, i);
                }
                start = i;
            }
        }
        if (start != -1) array[index] = alfabet.substring(start);

        // Afișare array
        for (int i = 0; i < array.length; i++) {
            System.out.println("array[" + i + "] = \"" + array[i] + "\";");
        }
    }
}