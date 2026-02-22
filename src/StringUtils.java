//contiene strumenti di utilità riusabili.
//per ora ha solo il metodo per calcolare SHA-256,

//SHA-256 è un algoritmo crittografico che:
// - prende in input una stringa di qualsiasi lunghezza
// - restituisce SEMPRE una stringa di esattamente 64 caratteri
// - È a senso unico: dall'output NON si può risalire all'input
// - È deterministico: lo stesso input dà SEMPRE lo stesso output
// - È sensibile": cambiare 1 solo carattere cambia tutto l'output

import java.security.MessageDigest; //libreria Java standard per la crittografia

public class StringUtils {

    // spplica l'algoritmo SHA-256 a una stringa e restituisce
    // il risultato come stringa esadecimale di 64 caratteri.

    // È static così non serve creare un oggetto
    //stringUtils per chiamarlo si scrive StringUtils.applySHA256(...)

    public static String applySHA256(String input) {
        try {
            // chiede a Java di prepararci l'algoritmo SHA-256
            MessageDigest digest = MessageDigest.getInstance("SHA-256");

            // converte la stringa in byte e calcola l'hash
            // il risultato è un array
            byte[] hashBytes = digest.digest(input.getBytes("UTF-8"));

            // convertire quei byte in una stringa leggibile
            // formato esadecimale, ogni byte diventa 2 caratteri 0-9 / a-f
            StringBuilder hexString = new StringBuilder();
            for (byte b : hashBytes) {
                // "0xff & b" converte il byte in un intero senza segno (0-255)
                String hex = Integer.toHexString(0xff & b);

                // se il risultato è un solo carattere (es. "a"), aggiunge uno "0" davanti
                // per mantenere sempre 2 caratteri per byte (es. "0a" invece di "a")
                if (hex.length() == 1) hexString.append('0');

                hexString.append(hex);
            }

            // restituisce la stringa finale di 64 caratteri esadecimali
            return hexString.toString();

        } catch (Exception e) {
            // se qualcosa non va (es. algoritmo non trovato) manda un errore
            throw new RuntimeException("Errore nel calcolo SHA-256: " + e.getMessage());
        }
    }
}