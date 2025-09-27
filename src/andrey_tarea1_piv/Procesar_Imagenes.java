package andrey_tarea1_piv;
import java.lang.Runnable;
import java.lang.Thread;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;



public class Procesar_Imagenes {
    
    private int CantidadHilos = 2 ;
    
    public void ConfigurarHilos(int hilos){
        int MaxNucleos = Runtime.getRuntime().availableProcessors();
        
        if(hilos < 2){
            throw new IllegalArgumentException("La cantidad de hilos debe ser minimo de 2");
        }
    
        if(hilos % 2 != 0){
            throw new IllegalArgumentException("La cantidad de hilos debe ser un numero par");
        }
    
        if(hilos > MaxNucleos){
            throw new IllegalArgumentException("La cantidad de hilos no puede sobrepasar la cantidad maxima de equipo que es de:" +MaxNucleos);
        }
        
        this.CantidadHilos = hilos;
        System.out.println("Cantidad de hilos configurada: " + CantidadHilos);
    }
    
    public int getCantidadHilos() { return CantidadHilos; }

    // ============= MÉTODO 2: DIVIDIR EN REGIONES =============
 
    public List<int[]> dividirEnRegiones(BufferedImage imagen) {
        if (imagen == null) {
            throw new IllegalArgumentException("La imagen no puede ser nula.");
        }
        int alto = imagen.getHeight();
        int hilos = Math.min(CantidadHilos, Math.max(2, alto)); // evita más hilos que filas

        List<int[]> regiones = new ArrayList<>(hilos);

        
        int base = alto / hilos;
        int resto = alto % hilos;

        int filaActual = 0;
        for (int i = 0; i < hilos; i++) {
            int tam = base + (i < resto ? 1 : 0);     // distribuye filas extra
            int inicio = filaActual;                  // inclusive
            int fin = inicio + tam - 1;               // inclusive
            regiones.add(new int[]{inicio, fin});
            filaActual = fin + 1;
        }

        return regiones;
    }

 //======= MEATODO 3 ================
    public BufferedImage aplicarFiltrarInverso(BufferedImage original){
        if(original == null){
            throw new IllegalArgumentException("No  puede tener un valor nulo");
        }
        final int ancho =original.getWidth();
        final int alto = original.getHeight();
        
        int tipo = original.getType();
        if(tipo == 0) tipo = BufferedImage.TYPE_INT_ARGB;
        BufferedImage destino = new  BufferedImage(ancho,alto,tipo);
        
        List<int[]> regiones = dividirEnRegiones(original);
        
        List<Thread> hilos = new ArrayList<>(regiones.size());
        for (int[] r : regiones) {
        int filaIni = r[0];
        int filaFin = r[1];
        Runnable tarea = new TareaInversion(original, destino, filaIni, filaFin);
        Thread t = new Thread(tarea);
        hilos.add(t);
        t.start();
    }

    // 3) Esperar a que todos los hilos terminen 
    for (Thread t : hilos) {
        try {
            t.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Procesamiento interrumpido.", e);
        }
    }

    // 4) Devolver imagen invertida
    return destino;
}

// ============= INVERTIR UNA FRANJA =============
private static class TareaInversion implements Runnable {
    private final BufferedImage src;
    private final BufferedImage dst;
    private final int filaInicio; // inclusive
    private final int filaFin;    // inclusive

    TareaInversion(BufferedImage src, BufferedImage dst, int filaInicio, int filaFin) {
        this.src = src;
        this.dst = dst;
        this.filaInicio = filaInicio;
        this.filaFin = filaFin;
    }

    @Override
    public void run() {
        final int ancho = src.getWidth();

        for (int y = filaInicio; y <= filaFin; y++) {
            for (int x = 0; x < ancho; x++) {
                int rgba = src.getRGB(x, y);

                int a = (rgba >>> 24) & 0xFF;
                int r = (rgba >>> 16) & 0xFF;
                int g = (rgba >>>  8) & 0xFF;
                int b = (rgba       ) & 0xFF;

                // Inversión por canal: 255 - valor
                int ri = 255 - r;
                int gi = 255 - g;
                int bi = 255 - b;

                int nuevo = (a << 24) | (ri << 16) | (gi << 8) | bi;
                dst.setRGB(x, y, nuevo);
            }
        }
    }
}
}

