package PreparoBebidas;

public abstract class Bebida {

    private int idBebida;
    protected String nomeBebida;
    private float quantidadeAgua;
    private float quantidadeIngrediente;

    public int getIdBebida() {
        return idBebida;
    }

    public void setIdBebida(int idBebida) {
        this.idBebida = idBebida;
    }

    public String getNomeBebida() {
        return nomeBebida;
    }

    public void setNomeBebida(String nomeBebida) {
        this.nomeBebida = nomeBebida;
    }

    public float getQuantidadeAgua() {
        return quantidadeAgua;
    }

    public void setQuantidadeAgua(float quantidadeAgua) {
        this.quantidadeAgua = quantidadeAgua;
    }

    public float getQuantidadeIngrediente() {
        return quantidadeIngrediente;
    }

    public void setQuantidadeIngrediente(float quantidadeIngrediente) {
        this.quantidadeIngrediente = quantidadeIngrediente;
    }

    public float calcularVolumeTotal() {
        return (this.quantidadeAgua + this.quantidadeIngrediente);
    }

    public abstract String prepararIngredientes();

    public String getTipo() {
        return "Bebida Quente";
    }

    public String getInfo() {
        return getTipo() + "{" +
                "idBebida=" + this.idBebida +
                ", nomeBebida='" + this.nomeBebida + '\'' +
                ", preparo=" + this.prepararIngredientes() +
                '}';
    }

}
