package examen;

public class Botella {
    private boolean llena;
    private int capacidad;
    private String color;

    public Botella(boolean llena, int capacidad) {
        this.llena = llena;
        this.capacidad = capacidad;
        this.color = "transparente";
    }

    public void cambiarColor(String nuevoColor) {
        this.color = nuevoColor;
    }
    public void verBotella() {
    	System.out.printf("La botella está %b llena con capacidad %d y es de color %s",
    			llena ? "llena" : "vacia",capacidad,color);
    }

    public static void main(String[] args) {
        Botella b1 = new Botella(false, 10);
        b1.verBotella();
        System.out.println("Color inicial: " + b1.color);
        b1.cambiarColor("azul");
        System.out.println("Color cambiado: " + b1.color);

        int numero = (int) (Math.random() * 10 + 1);
        for (int i = 1; i <= numero; i++) {
            System.out.println(i);
        }

        System.out.println("¿Está llena? " + b1.estaLlena());
        b1.setLlena(true);
    }

    public boolean estaLlena() {
        return llena;
    }

    public void setLlena(boolean llena) {
        this.llena = llena;
    }
}