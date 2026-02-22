//È il file principale del programma (contiene il main).
//        fa tre cose:
//           1. crea e gestire la lista di blocchi (la "catena")
//           2. valida l'integrità della catena in qualsiasi momento
//           3. dimostra cosa succede quando qualcuno manomette un blocco

import java.util.ArrayList; //arraylist dinamica della libreria standard Java

public class Blockchain {

    public static ArrayList<Block> blockchain = new ArrayList<>();

    //  Quanti zeri deve avere l'inizio dell'hash per essere accettato
    //  difficulty = 3 → hash deve iniziare con "000..."
    //
    //si può cambiare per cambiare velocità
    public static int difficulty = 3;


    public static void main(String[] args) {

        System.out.println("==============================================");
        System.out.println("   BLOCKCHAIN  - Avvio       ");
        System.out.println("==============================================\n");

        //  COSTRUZIONE DELLA CATENA
        //  aggiunge i blocchi uno alla volta
        //
        //  il primo blocco si chiama "Genesis Block"
        //  non ha un blocco precedente quindi il suo previousHash
        //  è impostato a "0" (convenzione)
        //
        //  per ogni blocco successivo passa come previousHash
        //  l'hash dell'ultimo blocco già inserito nella lista.

        System.out.println("--- (FASE 1) Costruzione della catena ---\n");

        //blocco 0 - Genesis Block
        addBlock("Genesis Block - Inizio della catena", "0");

        // blocco 1 - colleghiamo all'hash dell'ultimo blocco nella lista
        addBlock("Mario paga Luigi 10 euro", getLastHash());

        // blocco 2
        addBlock("Luigi compra pizza per 5 euro", getLastHash());

        // blocco 3
        addBlock("Anna riceve stipendio di 1500 euro", getLastHash());


        //STAMPA DELLO STATO DELLA CATENA
        //  mostra tutti i blocchi con i loro dati
        System.out.println("--- (FASE 2) Stato attuale della catena ---");
        printChain();


        // VERIFICA INTEGRITÀ (catena originale, intatta)
        //  la catena non è stata toccata quindi deve risultare valida
        System.out.println("\n--- (FASE 3) Verifica integrità (catena originale) ---");
        checkAndPrint();


        //SIMULAZIONE DI UNA MANOMISSIONE
        //  modifica i dati del Blocco 1
        //  senza ricalcolare gli hash la catena si rompe

        //  questo dimostra l'immutabilità della blockchain
        //  qualsiasi modifica viene rilevata
        System.out.println("\n--- (FASE 4) Simulazione manomissione del Blocco #1 ---");
        System.out.println("  Cambio fraudolento: \"Mario paga Luigi 10 euro\"");
        System.out.println("              diventa: \"Mario paga Luigi 9999 euro\"");

        // modifica il dato del blocco 1 senza ricalcolare l'hash
        blockchain.get(1).data = "Mario paga Luigi 9999 euro";

        System.out.println("\n--- [FASE 5] Verifica integrità (dopo la manomissione) ---");
        checkAndPrint();
    }


    //crea un nuovo blocco lo mina e lo aggiunge alla catena
    public static void addBlock(String data, String previousHash) {
        Block newBlock = new Block(data, previousHash);
        newBlock.mineBlock(difficulty);
        blockchain.add(newBlock);
    }


    //  getLastHash()
    //  torna l'hash dell'ultimo blocco nella catena
    //  serve per collegare il prossimo blocco a questo

    public static String getLastHash() {
        return blockchain.get(blockchain.size() - 1).hash;
    }


    //  printChain()
    //  stampa tutti i blocchi della catena
    public static void printChain() {
        for (int i = 0; i < blockchain.size(); i++) {
            Block b = blockchain.get(i);
            System.out.println("\n  +----- Blocco #" + i + " -----+");
            System.out.println("  | Dato        : " + b.data);
            System.out.println("  | Timestamp   : " + b.timeStamp);
            System.out.println("  | Nonce       : " + b.nonce);
            System.out.println("  | Hash        : " + b.hash);
            System.out.println("  | Hash Prec.  : " + b.previousHash);
        }
        System.out.println();
    }


    //isChainValid()
    //  controlla se l'intera catena è integra (non manomessa)

    //  per ogni blocco (partendo dal secondo) verifica due cose:

    //  integrità interna del blocco
    //    l'hash salvato nel blocco corrisponde al ricalcolo dei suoi dati?
    //    se qualcuno ha modificato "data" o altri campi non corrisponde

    //  integrità del collegamento tra blocchi
    //    il campo "previousHash" del blocco attuale è uguale
    //    all'hash del blocco precedente?
    //    se un blocco è stato alterato → il collegamento è rotto

    //  torna TRUE se è tutto ok FALSE se trova un problema
    public static boolean isChainValid() {
        for (int i = 1; i < blockchain.size(); i++) {
            Block bloccoAttuale    = blockchain.get(i);
            Block bloccoPrecedente = blockchain.get(i - 1);

            //l'hash del blocco è ancora corretto?
            String hashRicalcolato = bloccoAttuale.calculateHash();
            if (!bloccoAttuale.hash.equals(hashRicalcolato)) {
                System.out.println("  ❌ ERRORE sul Blocco #" + i
                        + ": i dati sono stati modificati! L'hash non corrisponde più.");
                return false;
            }

            //il collegamento con il blocco precedente è intatto?
            if (!bloccoAttuale.previousHash.equals(bloccoPrecedente.hash)) {
                System.out.println("  ❌ ERRORE sul Blocco #" + i
                        + ": il collegamento con il Blocco #" + (i - 1) + " è rotto!");
                return false;
            }
        }

        //se arriva qui tutti i controlli sono passati
        return true;
    }


    //metodo che chiama isChainValid() e stampa
    //  il risultato. Evita di ripetere lo stesso
    //  codice ogni volta che vogliamo fare una verifica
    public static void checkAndPrint() {
        boolean valida = isChainValid();
        if (valida) {
            System.out.println("  ✅ La catena è VALIDA: nessuna manomissione rilevata.");
        } else {
            System.out.println("  ❌ La catena NON è valida: manomissione rilevata!");
        }
    }
}