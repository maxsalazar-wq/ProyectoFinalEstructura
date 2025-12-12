package model;

import java.awt.Point;
import java.util.ArrayList; // Importar ArrayList
import java.util.List;
import java.util.Stack;

public class player {
    private int x;
    private int y;
    private Stack<Point> history;
    
    // NUEVO: Estructura Lineal 2 (ArrayList)
    private List<Item> inventory; 

    public player(int startX, int startY) {
        this.x = startX;
        this.y = startY;
        this.history = new Stack<>();
        this.inventory = new ArrayList<>(); // Inicializar inventario
    }

    public void move(int newX, int newY) {
        history.push(new Point(x, y));
        this.x = newX;
        this.y = newY;
    }

    public void undo() {
        if (!history.isEmpty()) {
            Point lastPos = history.pop();
            this.x = lastPos.x;
            this.y = lastPos.y;
        }
    }
    
    // NUEVO: Métodos para el inventario
    public void collectItem(Item item) {
        inventory.add(item);
        System.out.println("¡Recogiste: " + item.toString() + "!");
    }
    
    public List<Item> getInventory() {
        return inventory;
    }

    public int getX() { return x; }
    public int getY() { return y; }
}