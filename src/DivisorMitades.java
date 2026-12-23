public class DivisorMitades {

    // TODO 1: Calcular el punto medio seguro evitando desbordamiento.
    public int calcularPuntoMedio(int izq, int der) {
        return izq + (der - izq) / 2;
    }

    // TODO 1: Copiar los elementos arr[izq..medio].
    public int[] copiarIzquierda(int[] arr, int izq, int medio) {
        int[] izquierda = new int[medio - izq + 1];

        for (int i = 0; i < izquierda.length; i++) {
            izquierda[i] = arr[izq + i];
        }

        return izquierda;
    }

    // TODO 1: Copiar los elementos arr[medio+1..der].
    public int[] copiarDerecha(int[] arr, int medio, int der) {
        int[] derecha = new int[der - medio];

        for (int i = 0; i < derecha.length; i++) {
            derecha[i] = arr[medio + 1 + i];
        }

        return derecha;
    }
}
