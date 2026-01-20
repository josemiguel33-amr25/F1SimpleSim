package f1;

import com.sun.source.tree.Tree;
import java.util.Random;

public class Coche implements  Runnable {
    private String nombreCoche;
    private String escuderia;
    private double contadorTiempoCircuito = 0;
    private Boxes box;
    private boolean aceiteCambiado = false;
    private boolean ruedasCambiadas = false;
    private boolean aceiteEsperando = false;
    private boolean  ruedasEsperando = false;
    public static boolean  carreraTerminada = false;

    public Coche (String nombreCoche, String escuderia, Boxes box) {
        this.nombreCoche = nombreCoche;
        this.escuderia = escuderia;
        this.box = box;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {
            int paradaBoxes = 0;
            Random generador = new Random();
            int tiempoVuelta = generador.nextInt(1000,4000);
            try {
                Thread.sleep(tiempoVuelta);
            } catch (InterruptedException em) {
                System.out.println("ERROR FATAL |14|");
            }
            //int dado = generador.nextInt(1,3);
            int dado = 1;
            System.out.println("EL coche " + nombreCoche + " ha tardado en realizar una vuelta al circuito de Australia:  \n " + "|"+ tiempoVuelta  + "|");
            if (dado == 1) {
                paradaBoxes = generador.nextInt(1,4);
                System.out.println("El coche de " + nombreCoche + " va a realizar una parada en boxes, mecanicos preparandose...");
                box.entrarBoxes(this);
                if (paradaBoxes < 2) {
                    System.out.println("Los mecanicos de " + escuderia + "\n se han lucido, acaban de hacer la parada mas rapida del circuito ");
                } else if (paradaBoxes >=2 && paradaBoxes < 3) {
                    System.out.println("Antonio hay que fijarse que la parada ha sido bastante buena ");
                } else 
                    System.out.println("Antonio la parada es un desastre: ....");
            }

            ruedasCambiadas = false;
            aceiteCambiado = false;   
            contadorTiempoCircuito = contadorTiempoCircuito + tiempoVuelta + paradaBoxes;

            System.out.println("TIEMPO TOTAL VUELTA: " + contadorTiempoCircuito);

        }
        Coche.carreraTerminada = true;
        box.terminarCarrera();
    }

    public boolean isAceiteCambiado() {
        return aceiteCambiado;
    }

    public boolean isRuedasCambiadas() {
        return ruedasCambiadas;
    }

    public void setAceiteCambiado(boolean aceiteCambiado) {
        this.aceiteCambiado = aceiteCambiado;
    }

    public void setRuedasCambiadas(boolean ruedasCambiadas) {
        this.ruedasCambiadas = ruedasCambiadas;
    }

    public String getNombreCoche() {
        return nombreCoche;
    }

    public String getEscuderia() {
        return escuderia;
    }

    public void setAceiteEsperando(boolean aceiteEsperando) {
        this.aceiteEsperando = aceiteEsperando;
    }

    public void setRuedasEsperando(boolean ruedasEsperando) {
        this.ruedasEsperando = ruedasEsperando;
    }

    public boolean isRuedasEsperando() {
        return ruedasEsperando;
    }

    public static boolean isCarreraTerminada() {
        return carreraTerminada;
    }

    public boolean isAceiteEsperando() {
        return aceiteEsperando;
    }
}
