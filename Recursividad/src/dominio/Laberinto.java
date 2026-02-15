package dominio;

public class Laberinto {
    private static final int[][] DIRECCIONES = {
            {-1, 0},  // Arriba
            {1, 0},   // Abajo
            {0, -1},  // Izquierda
            {0, 1}    // Derecha
    };

    /**
     * Determina si existe un camino de salida en el laberinto
     * @param laberinto Matriz donde 'S' = inicio, 'E' = salida, '#' = muro, ' ' = camino
     * @return true si hay un camino de salida, false en caso contrario
     */
    public static boolean tieneSalida(char[][] laberinto) {
        // Encontrar posición inicial 'S'
        int filaInicio = -1, colInicio = -1;

        for (int i = 0; i < laberinto.length; i++) {
            for (int j = 0; j < laberinto[i].length; j++) {
                if (laberinto[i][j] == 'S') {
                    filaInicio = i;
                    colInicio = j;
                    break;
                }
            }
            if (filaInicio != -1) break;
        }

        if (filaInicio == -1) {
            return false; // No hay punto de inicio
        }

        // Matriz para marcar visitados
        boolean[][] visitado = new boolean[laberinto.length][laberinto[0].length];

        // Iniciamos búsqueda recursiva
        return buscarSalida(laberinto, filaInicio, colInicio, visitado);
    }

    /**
     * Método recursivo que busca la salida usando backtracking
     */
    private static boolean buscarSalida(char[][] laberinto, int fila, int col, boolean[][] visitado) {
        // Validar límites
        if (fila < 0 || fila >= laberinto.length ||
                col < 0 || col >= laberinto[0].length) {
            return false;
        }

        // Si encontramos la salida, ¡éxito!
        if (laberinto[fila][col] == 'E') {
            return true;
        }

        // Si es muro o ya visitado, no es camino válido
        if (laberinto[fila][col] == '#' || visitado[fila][col]) {
            return false;
        }

        // Marcar como visitado
        visitado[fila][col] = true;

        // Probar las 4 direcciones
        for (int[] dir : DIRECCIONES) {
            int nuevaFila = fila + dir[0];
            int nuevaCol = col + dir[1];

            if (buscarSalida(laberinto, nuevaFila, nuevaCol, visitado)) {
                return true; // Encontramos salida
            }
        }

        // Backtrack: desmarcar visitado (opcional, pero buena práctica)
        // visitado[fila][col] = false;

        return false; // No hay salida desde esta posición
    }

    /**
     * Versión que retorna el camino completo
     */
    public static boolean encontrarCamino(char[][] laberinto, int[][] camino, int[] longitudCamino) {
        int filaInicio = -1, colInicio = -1;

        for (int i = 0; i < laberinto.length; i++) {
            for (int j = 0; j < laberinto[i].length; j++) {
                if (laberinto[i][j] == 'S') {
                    filaInicio = i;
                    colInicio = j;
                    break;
                }
            }
            if (filaInicio != -1) break;
        }

        boolean[][] visitado = new boolean[laberinto.length][laberinto[0].length];
        longitudCamino[0] = 0;

        return buscarCaminoConRuta(laberinto, filaInicio, colInicio, visitado, camino, longitudCamino);
    }

    private static boolean buscarCaminoConRuta(char[][] laberinto, int fila, int col,
                                               boolean[][] visitado, int[][] camino, int[] longitudCamino) {
        if (fila < 0 || fila >= laberinto.length ||
                col < 0 || col >= laberinto[0].length) {
            return false;
        }

        if (laberinto[fila][col] == 'E') {
            camino[longitudCamino[0]][0] = fila;
            camino[longitudCamino[0]][1] = col;
            longitudCamino[0]++;
            return true;
        }

        if (laberinto[fila][col] == '#' || visitado[fila][col]) {
            return false;
        }

        visitado[fila][col] = true;
        camino[longitudCamino[0]][0] = fila;
        camino[longitudCamino[0]][1] = col;
        longitudCamino[0]++;

        for (int[] dir : DIRECCIONES) {
            if (buscarCaminoConRuta(laberinto, fila + dir[0], col + dir[1],
                    visitado, camino, longitudCamino)) {
                return true;
            }
        }

        longitudCamino[0]--; // Backtrack
        return false;
    }

    public static void main(String[] args) {
        // Ejemplo de laberinto
        char[][] laberinto1 = {
                {'#', '#', '#', '#', '#'},
                {'#', 'S', ' ', ' ', '#'},
                {'#', '#', '#', ' ', '#'},
                {'#', ' ', ' ', ' ', 'E'},
                {'#', '#', '#', '#', '#'}
        };

        char[][] laberinto2 = {
                {'#', '#', '#', '#', '#'},
                {'#', 'S', ' ', ' ', '#'},
                {'#', '#', '#', '#', '#'},
                {'#', ' ', ' ', ' ', 'E'},
                {'#', '#', '#', '#', '#'}
        };

        System.out.println("Laberinto 1 tiene salida: " + tieneSalida(laberinto1)); // true
        System.out.println("Laberinto 2 tiene salida: " + tieneSalida(laberinto2)); // false

        // Mostrar camino
        int[][] camino = new int[100][2];
        int[] longitud = {0};

        if (encontrarCamino(laberinto1, camino, longitud)) {
            System.out.println("\nCamino encontrado:");
            for (int i = 0; i < longitud[0]; i++) {
                System.out.println("(" + camino[i][0] + ", " + camino[i][1] + ")");
            }
        }

        // Visualizar laberinto con camino
        imprimirLaberinto(laberinto1);
    }

    private static void imprimirLaberinto(char[][] laberinto) {
        System.out.println("\nLaberinto:");
        for (char[] fila : laberinto) {
            for (char celda : fila) {
                System.out.print(celda + " ");
            }
            System.out.println();
        }
    }
}