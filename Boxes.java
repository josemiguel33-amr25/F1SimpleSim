package f1;



import java.util.ArrayList;
import java.util.List;

public class Boxes { 
    public int cantidadMecanicosLibres = 2;
    public boolean vulcanizadoresDisponibles = true;
    public int vulcanizadorContador = 0;
    public boolean aceiteCambiado = false;
    public boolean ruedasCambiadas = false;
    public int cocheEsperandoAceite = 0;
    public boolean cocheEsperandoRuedas = false;
    public int contadorRuedasCambiadas = 0;
    public List<Coche> listaCoches = new ArrayList<>();

    synchronized public void entrarBoxes(Coche coche) {
        while (true) {
            while (cantidadMecanicosLibres < 1 || !vulcanizadoresDisponibles ) {
                try {    
                    wait();
            } catch (InterruptedException em) {
                System.out.println("Error Fatal |14|");
            }
            }
            if (cantidadMecanicosLibres >= 1 && !coche.isAceiteCambiado()) {
                solicitarCambioAceite(coche);
            } else if (vulcanizadoresDisponibles && !coche.isRuedasCambiadas() && !cocheEsperandoRuedas) {
                solicitarCambioRuedas(coche);
            }

            if (coche.isAceiteCambiado() && coche.isRuedasCambiadas()) {
                salirBoxes();
                break;
            }
        }

    }

    synchronized public void solicitarCambioAceite(Coche coche) {
        cocheEsperandoAceite++;
        coche.setAceiteEsperando(true);
        while (!coche.isAceiteCambiado())  {
            notifyAll();
            try {
                wait();
            } catch (InterruptedException em) {
                System.out.println("ERROR FATAL |14|");
            }
        }
        System.out.println("ACEITE del coche de  " + coche.getNombreCoche() + " cambiado");
    }

    synchronized public void solicitarCambioRuedas(Coche coche) {
        cocheEsperandoRuedas = true;
        coche.setRuedasEsperando(true);
        while (!coche.isRuedasEsperando())  {
            notifyAll();
            try {
                wait();
            } catch (InterruptedException em) {
                System.out.println("ERROR FATAL |14|");
            }
        }
 
        System.out.println("Ruedas del coche  " + coche.getNombreCoche() + " cambiado");
        cocheEsperandoRuedas = false;
        coche.setRuedasCambiadas(true);
    }


    synchronized public void realizarCambioAceite() {
        while (cocheEsperandoAceite < 1 && !Coche.carreraTerminada) {
            try {    
                wait();
            } catch (InterruptedException em) {
                System.out.println("ERROR FATAL |14|");
            }
        }

        if (!Coche.carreraTerminada) {
            cantidadMecanicosLibres--;
            System.out.println("Realizando cambio de aceite....");

           try {
            Thread.sleep(3000);
           }catch (InterruptedException em) {
             System.out.println("ERROR FATAL |14|");
            }

            for (Coche c : listaCoches) {
                if (c.isAceiteEsperando()) {
                    c.setAceiteEsperando(false);
                    c.setAceiteCambiado(true);
                    System.out.println(c.getNombreCoche() + " aceite cambiado");
                    break;
                }
            }
            
            cantidadMecanicosLibres++;
            cocheEsperandoAceite--;
        }

        notifyAll();
    }

    synchronized public void realizarCambioRuedas(Vulcanizador v) {
        while (!cocheEsperandoRuedas  && !Coche.carreraTerminada) {
            try {    
                wait();
            } catch (InterruptedException em) {
                System.out.println("ERROR FATAL |14|");
            }
        }

        if (!Coche.carreraTerminada) {
            contadorRuedasCambiadas = contadorRuedasCambiadas + 2;
            System.out.println("Realizando cambio de ruedas.... " + v.getNombre());
            try {
                Thread.sleep(3000);
            } catch (InterruptedException em) {
                System.out.println("ERROR FATAL |14|");
            }

            if (contadorRuedasCambiadas == 4) {
                for (Coche c : listaCoches) {
                    if (c.isRuedasEsperando()) {
                        c.setRuedasEsperando(false);
                        c.setRuedasCambiadas(true);
                        System.out.println("LAs ruedas del coche cambiado: " + c.getNombreCoche());
                        break;
                    }
                }
                contadorRuedasCambiadas = 0;
            }
        }

        notifyAll();
    }

    synchronized public void salirBoxes() {
        System.out.println("El coche esta saliendo de boxes...");
    }

    public int getCantidadMecanicosLibres() {
        return cantidadMecanicosLibres;
    }

    public boolean isVulcanizadoresDisponibles() {
        return vulcanizadoresDisponibles;
    }

    public int getCocheEsperandoAceite() {
        return cocheEsperandoAceite;
    }

    public boolean getCocheEsperandoRuedas() {
        return cocheEsperandoRuedas;
    }


    synchronized public void terminarCarrera() {
        System.out.println("CARRERA TERMINADA");
        notifyAll();
    }

    public List<Coche> getListaCoches() {
        return listaCoches;
    }

}
