public class ProdottoAbbigliamento extends Prodotto {
    private String taglia;
    public ProdottoAbbigliamento(String nome, double prezzo, int quantita, String misura){
        super (nome, prezzo, quantita);
        this.taglia = taglia;
    }

    public String getTaglia() {
        return taglia;
    }
    @Override
    public String descrivi (){return "[Abigliamento] " + super.descrivi() + " | Taglia: " + taglia;}

}
