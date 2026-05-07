package PreparoBebidas;

public class Cafe extends Bebida {

    public String prepararIngredientes() {
        if (this.calcularVolumeTotal() >= 200.0f) {
            return "Café Longo Preparado (pó de café e água quente)";
        }
        else {
            return "Café Expresso Preparado (pó de café e água quente)";
        }
    }

}
