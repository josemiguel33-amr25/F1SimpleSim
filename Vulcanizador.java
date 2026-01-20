package f1;

public class Vulcanizador implements Runnable {
    private Boxes box;
    private String nombre;

    public Vulcanizador(Boxes box, String nombre) {
        this.box = box;
        this.nombre = nombre;
    }

    @Override
    public void run() {
        while (!Coche.carreraTerminada) {
            box.realizarCambioRuedas(this);
        }
        
    }

    public String getNombre() {
        return nombre;
    }

}
