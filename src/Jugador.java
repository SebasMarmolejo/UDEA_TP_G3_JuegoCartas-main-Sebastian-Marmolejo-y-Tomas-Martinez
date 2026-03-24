import java.util.Random;
import javax.swing.JPanel;

public class Jugador {

    private final int TOTAL_CARTAS = 10;
    private final int MARGEN_SUPERIOR = 10;
    private final int MARGEN_IZQUIERDO = 10;
    private final int DISTANCIA = 40;

    private Carta[] cartas = new Carta[TOTAL_CARTAS];
    private boolean[] cartasUsadas = new boolean[TOTAL_CARTAS];
    private Random r = new Random();

    public void repartir() {
        for (int i = 0; i < TOTAL_CARTAS; i++) {
            cartas[i] = new Carta(r);
            cartasUsadas[i] = false;
        }
    }


    public void mostrar(JPanel pnl) {
        pnl.removeAll();
        int posicion = MARGEN_IZQUIERDO + DISTANCIA * (TOTAL_CARTAS - 1);
        for (Carta carta : cartas) {
            carta.mostrar(pnl, posicion, MARGEN_SUPERIOR);
            posicion -= DISTANCIA;
        }
        pnl.repaint();
    }

    public String getGrupos() {
        int[] contadores = new int[NombreCarta.values().length];
        for (Carta carta : cartas) {
            contadores[carta.getNombre().ordinal()]++;
        }

        String resultado = "";
        for (int i = 0; i < contadores.length; i++) {
            if (contadores[i] >= 2) {
                resultado += Grupo.values()[contadores[i]] + " de " + NombreCarta.values()[i] + "\n";

                for (int j = 0; j < cartas.length; j++) {
                    if (cartas[j].getNombre().ordinal() == i) {
                        cartasUsadas[j] = true;
                    }
                }
            }
        }
        return resultado;
    }

    public String getEscaleras() {
        String resultado = "";
    
        resultado += buscarEscaleraPorPinta(Pinta.PICA, "Picas");
        resultado += buscarEscaleraPorPinta(Pinta.CORAZON, "Corazones");
        resultado += buscarEscaleraPorPinta(Pinta.DIAMANTE, "Diamantes");
        resultado += buscarEscaleraPorPinta(Pinta.TREBOL, "Tréboles");

        if (resultado.equals("")) {
            resultado = "No se encontraron escaleras. \n";
        }
        return resultado;
    }

    private String buscarEscaleraPorPinta(Pinta pinta, String nombrePinta) {    
        String resultado = "";
        int[] posiciones = new int[13];
        for (int i = 0; i < 13; i++) {
            posiciones[i] = -1;
        }

        for (int i = 0; i < cartas.length; i++) {
            if (cartas[i].getPinta() == pinta) {
                posiciones[cartas[i].getNombre().ordinal()] = i;
            }
        }

        int consecutivos = 0;
        int inicio = -1;

        for (int i = 0; i <=13; i++) {
            if (i < 13 && posiciones[i] != -1) {
                if (consecutivos == 0) inicio = i;
                consecutivos++;
            } else {
                if (consecutivos >= 2) {
                    NombreCarta nombreInicio = NombreCarta.values()[inicio];
                    NombreCarta nombreFin = NombreCarta.values()[inicio + consecutivos - 1];
                    resultado += Grupo.values()[consecutivos] + " de " + nombrePinta + " desde " + nombreInicio + " hasta " + nombreFin + "\n";
                    for (int j = inicio; j < inicio + consecutivos; j++) {
                        cartasUsadas[posiciones[j]] = true;
                    }
                }
                consecutivos = 0;
            }
        }
        return resultado;                
        
    }

    public String getSobrantes() {
        String resultado = "Cartas sobrantes;\n";
        boolean haySobrantes = false;

        for (int i = 0; i < cartas.length; i++) {
            if (!cartasUsadas[i]) {
                resultado += cartas[i].getNombre() + " de " + cartas[i].getPinta() + "\n";
                haySobrantes = true;
            }
        }
        if (!haySobrantes) {
            resultado += "No hay cartas sobrantes.";
        }
        return resultado;
    }

    public int getPuntaje() {
        int total = 0; 
        for (int i = 0; i < cartas.length; i++) {
            if (!cartasUsadas[i]) {
                NombreCarta n = cartas[i].getNombre();

                if (n == NombreCarta.AS || n == NombreCarta.JACK || n == NombreCarta.QUEEN || n == NombreCarta.KING) {
                    total += 10;
                } else {
                    total += n.ordinal() + 1; 
                }
            }
        }
        return total;
    }
}