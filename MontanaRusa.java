import java.util.concurrent.Semaphore;

class Atraccion {

    // Semáforo para controlar los asientos disponibles (capacidad = 2)
    private final Semaphore asientosDisponibles = new Semaphore(2);

    // Semáforo para proteger el contador
    private final Semaphore controlContador = new Semaphore(1);

    private int totalVisitantes = 0;

    public void subirAtraccion(int idCliente) {

        try {

            System.out.println("Cliente " + idCliente + " está haciendo fila...");

            // Tomar asiento
            asientosDisponibles.acquire();

            System.out.println(">>> Cliente " + idCliente + " SUBIÓ a la atracción.");

            // Simular recorrido
            Thread.sleep(2000);

            System.out.println("<<< Cliente " + idCliente + " bajando de la atracción.");

            // Sección crítica
            controlContador.acquire();

            totalVisitantes++;
            System.out.println("[LOG] Total de personas que han subido hoy: " + totalVisitantes);

            controlContador.release();

            // Liberar asiento
            asientosDisponibles.release();

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

public class MontanaRusa {

    public static void main(String[] args) {

        Atraccion atraccion = new Atraccion();

        // Crear 5 clientes (hilos)
        for (int i = 1; i <= 5; i++) {

            final int id = i;

            Thread cliente = new Thread(() -> {
                atraccion.subirAtraccion(id);
            });

            cliente.start();
        }
    }
}
