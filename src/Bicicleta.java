import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Bicicleta {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String modelo = br.readLine();
        int nivelBateria = Integer.parseInt(br.readLine());

        BicicletaInterna bicicleta = new BicicletaInterna(modelo, nivelBateria);

        System.out.println(bicicleta.obterMensagem());
    }

    // Definição da classe interna com as chaves corretamente abertas e fechadas
    static class BicicletaInterna {
        private String modelo;
        private int nivelBateria;

        public BicicletaInterna(String modelo, int nivelBateria) {
            this.modelo = modelo;
            this.nivelBateria = nivelBateria;
        }

        public double calcularDistancia() {
            return nivelBateria * 0.5;
        }

        public String obterMensagem() {
            return String.format("%s: Distancia estimada = %.1f km", modelo, calcularDistancia());
        }
    }
}