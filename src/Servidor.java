import java.io.*;
import java.net.*;

/**
 * Clase Servidor
 */
public class Servidor {

    /**
     * Método main que espera a recibir una conexión de un usuario y pedirle números hasta que lo adivine
     * @param args
     */
    public static void main(String[] args) {
        int numeroSecreto = (int)(Math.random() * 100) +1; // 1 to 100
        int intentos = 1;
        String entradaUsr = "";
        try {
            ServerSocket servidor = new ServerSocket(6666);
            System.out.println("Esperando conexiones...");


            Socket cliente = servidor.accept();
            System.out.println("Conectado desde " + cliente.getInetAddress());

            BufferedReader entrada = new BufferedReader(new InputStreamReader(cliente.getInputStream()));
            PrintWriter salida = new PrintWriter(cliente.getOutputStream(), true);

            salida.println("Intenta adivinar el número (1-100):");
            while(true) {
                entradaUsr = entrada.readLine();
                if(entradaUsr.toLowerCase().compareTo("adios") == 0){
                    salida.println("ADIOS");
                    break;
                }

                try {
                    int numUsr = Integer.parseInt(entradaUsr);
                    if (numUsr < numeroSecreto) {
                        salida.println("MAYOR");
                    } else if (numUsr > numeroSecreto) {
                        salida.println("MENOR");
                    } else {
                        salida.println("ACIERTO en " + intentos + " intentos");
                        break;
                    }
                    intentos++;
                }catch (NumberFormatException e){
                    //No lo cuenta como intento
                    salida.println("ERR Comando no válido");

                }
            }
            
            entrada.close();
            salida.close();
            cliente.close();
            servidor.close();


        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }catch(NullPointerException e){
            if(entradaUsr == null){
                System.out.println("El usuario se ha desconectado");
            }else{
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}