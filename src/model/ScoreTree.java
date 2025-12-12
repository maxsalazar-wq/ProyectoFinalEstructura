package model;

public class ScoreTree {

    // Clase interna para el Nodo del árbol
    private class Node {
        int score;
        String playerName;
        Node left, right;

        public Node(int score, String playerName) {
            this.score = score;
            this.playerName = playerName;
            this.left = null;
            this.right = null;
        }
    }

    private Node root;

    public ScoreTree() {
        this.root = null;
    }

    // Método público para insertar
    public void insert(int score, String playerName) {
        root = insertRec(root, score, playerName);
    }

    // Método recursivo para insertar en la posición correcta
    private Node insertRec(Node root, int score, String playerName) {
        if (root == null) {
            root = new Node(score, playerName);
            return root;
        }

        // Si la puntuación es menor, va a la izquierda
        if (score < root.score) {
            root.left = insertRec(root.left, score, playerName);
        } 
        // Si es mayor o igual, va a la derecha
        else if (score >= root.score) {
            root.right = insertRec(root.right, score, playerName);
        }

        return root;
    }

    // Método para obtener el texto del ranking (Recorrido In-Order Inverso: Mayor a Menor)
    public String getHighScores() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== TABLA DE PUNTUACIONES ===\n");
        inOrderDesc(root, sb);
        return sb.toString();
    }

    // Recorrido recursivo (Derecha -> Raíz -> Izquierda) para obtener de mayor a menor
    private void inOrderDesc(Node node, StringBuilder sb) {
        if (node != null) {
            inOrderDesc(node.right, sb); // Primero los mayores
            sb.append(node.playerName).append(": ").append(node.score).append(" pts\n");
            inOrderDesc(node.left, sb);  // Luego los menores
        }
    }
}