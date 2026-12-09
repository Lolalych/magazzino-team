public class ProdottoAbigliamento extends Prodotto {
    private String taglia;
    public ProdottoAbigliamento(String nome, double prezzo, int quantita, String misura){
        super (nome, prezzo, quantita);
        this.taglia = taglia;
    }

    public String getTaglia() {
        return taglia;
    }
    @Override
    public String descrivi (){return "[Abigliamento] " + super.descrivi() + " | Taglia: " + taglia;}

}
