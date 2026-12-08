public class ProdottoAlimentare extends Prodotto {
    private String dataScadenza;

    public ProdottoAlimentare(String nome, double prezzo, int quantita, String dataScadenza) {
        super(nome, prezzo, quantita);
        this.dataScadenza = dataScadenza;
    }

    public String getDataScadenza() {
        return dataScadenza;
    }

    public String descrivii() {
        return "[Alimentare] " + super.descrivi() + " | Scadenza: " + dataScadenza;
    }
}
