//definisce com'è fatto un singolo blocco della catena.
//
//  un blocco è come a una pagina di un registro contabile:
//  ogni pagina ha un numero (hash), riporta il numero della pagina
//  precedente (previousHash) e contiene le informazioni (data)
//  se si altera una pagina il numero non torna più

public class Block {

    // l'impronta digitale di QUESTO blocco
    // È una stringa di 64 caratteri generata dai suoi dati

    public String hash;

    // l'impronta digitale del blocco PRECEDENTE
    // questo collega un blocco all'altro

    public String previousHash;

    // il contenuto del blocco, può essere qualsiasi testo
    public String data;

    //il momento esatto in cui il blocco è stato creato
    //salvato in millisecondi
    public long timeStamp;

    // il numero usato durante il mining (Proof of Work)
    // viene incrementato finché l'hash non soddisfa la condizione
    // metodo mineBlock() più in basso per capirne l'utilizzo
    public int nonce;


    //  COSTRUTTORE
    //  viene chiamato ogni volta che crea un nuovo blocco
    //  riceve i dati da salvare e l'hash del blocco precedente
    public Block(String data, String previousHash) {
        this.data         = data;
        this.previousHash = previousHash;
        this.timeStamp    = System.currentTimeMillis();
        this.nonce        = 0;
        this.hash         = calculateHash();
    }


    //  METODO: calculateHash()
    //  calcola l'impronta digitale del blocco combinando
    //  tutti i suoi campi in un'unica stringa e passandola a SHA-256.
    public String calculateHash() {
        // concatena tutti i dati del blocco in un'unica stringa
        String input = previousHash + timeStamp + nonce + data;

        //passa la stringa al metodo SHA-256 definito in StringUtils
        return StringUtils.applySHA256(input);
    }


    //deve trovare un hash che inizi con un certo numero di zeri
    //  come funziona:
    //    1. definisce un "obiettivo" (es. difficulty=3 → obiettivo="000")
    //    2. calcola l'hash del blocco
    //    3. se non inizia con N zeri: incrementa il nonce e riprova
    //    4. se si inizia con N zeri: blocco minato! esce dal ciclo
    public void mineBlock(int difficulty) {
        String target = new String(new char[difficulty]).replace('\0', '0');

        System.out.println("  >> Mining in corso per: \"" + data + "\"");

        //il ciclo continua finché i primi N caratteri dell'hash non sono tutti zeri
        while (!hash.substring(0, difficulty).equals(target)) {
            nonce++;                 // Proviamo con il prossimo numero
            hash = calculateHash(); // Ricalcoliamo l'hash con il nuovo nonce
        }

        //quando esce dal ciclo ha trovato un hash valido
        System.out.println("  >> Blocco minato con successo!");
        System.out.println("     Nonce trovato : " + nonce);
        System.out.println("     Hash valido   : " + hash + "\n");
    }
}