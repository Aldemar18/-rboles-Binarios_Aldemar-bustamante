public class Main {
    public static void main(String[] args) {
        ArbolBST arbolA = new ArbolBST();
        int[] clavesA = {10,43,24,-10,54,0,23,82,43};
        for (int c : clavesA) arbolA.insertar(c);

        ArbolBST arbolB = new ArbolBST();
        int[] clavesB = {32,67,43,25,52,56,78,64,23,67};
        for (int c : clavesB) arbolB.insertar(c);

        ArbolBSTChar arbolC = new ArbolBSTChar();
        char[] clavesC = {'A','Y','E','F','G','X','W','U','Z','R','B'};
        for (char c : clavesC) arbolC.insertar(c);

        System.out.println("Árboles creados correctamente.");
    }
}
