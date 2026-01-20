package f1;

public class Mecanico implements Runnable {
    private boolean mecanicoOcupado = false;
    private Boxes box;


    public Mecanico(Boxes box) {
        this.box = box;
    }
    

    @Override
    public void run() {
        while (!Coche.carreraTerminada) {
            box.realizarCambioAceite();
        }
    }




    public void setMecanicoOcupado(boolean mecanicoOcupado) {
        this.mecanicoOcupado = mecanicoOcupado;
    }




    public boolean isMecanicoOcupado() {
        return mecanicoOcupado;
    }
}
