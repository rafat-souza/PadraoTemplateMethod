package PreparoBebidas;

public class Cha extends Bebida {

    public String prepararIngredientes() {
        if (this.calcularVolumeTotal() >= 300.0f) {
            return "Chá Diluído Preparado (sachê e água quente)";
        }
        else {
            return "Chá Concentrado Preparado (sachê e água quente)";
        }
    }

    @Override
    public String getTipo() {
        return "Chá Especial";
    }

}
