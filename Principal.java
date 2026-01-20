package f1;



public class Principal {
    public static void main(String[] args) {
        System.out.println("¡Muy buenas a todos, amantes de la Fórmula 1!\n\nBienvenidos al Gran Premio que estamos a punto de vivir. Los monoplazas ya rugen en la parrilla de salida, los pilotos ajustan sus últimos detalles y la tensión se puede cortar con un cuchillo.\n\nTenemos por delante una carrera que promete emociones fuertes, adelantamientos imposibles y, quién sabe, quizá alguna sorpresa estratégica que lo cambie todo.\n\nEl semáforo se prepara...\nLas revoluciones suben...\n\n¡Y en unos instantes... va a comenzar la magia de la Fórmula 1!\n");
        Boxes box = new Boxes();

        Coche c1 = new Coche("Fernando Alonso", "Mclaren", box);
        Coche c2 = new Coche("Luis Hamilton", "Mclaren", box);
        Coche c3 = new Coche("Blando Norris", "Mclaren", box);
        Coche c4 = new Coche("Oscar Piastri", "Mclaren", box);
        box.getListaCoches().add(c1);
        box.getListaCoches().add(c2);
        box.getListaCoches().add(c3);
        box.getListaCoches().add(c4);


        Vulcanizador ve = new Vulcanizador(box, "Zanahorio");
        Vulcanizador vi = new Vulcanizador(box, "Adrian Newey");
        Mecanico me = new Mecanico(box);
        Mecanico mi = new Mecanico(box);
        Thread h1 = new Thread(c1);
        Thread h2 = new Thread(c2);
        Thread h33 = new Thread(c3);
        Thread h14 = new Thread(c4);
        Thread h3 = new Thread(me);
        Thread h4 = new Thread(mi);
        Thread h5 = new Thread(ve);
        Thread h6 = new Thread(vi);

        h1.start();
        h2.start();
        h33.start();
        h14.start();
        h3.start();
        h4.start();
        h5.start();
        h6.start();



    }
}
