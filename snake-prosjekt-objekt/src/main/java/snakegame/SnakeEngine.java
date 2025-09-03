package snakegame;

import java.util.LinkedList;



public class SnakeEngine {
    private LinkedList<Point> snakeBody;
    private Point direction;
    private int width;
    private int height;

    public class Point {
        public int x;
        public int y;
    
        public Point(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }
    

    public SnakeEngine(int width, int height) {
        this.width = width;
        this.height = height;
        this.snakeBody = new LinkedList<>();
        this.snakeBody.add(new Point(width / 2, height / 2));
        this.direction = new Point(20, 0);
    }

    public void move() {
        Point head = snakeBody.getFirst();
        Point newHead = new Point(head.x + direction.x, head.y + direction.y);
        snakeBody.addFirst(newHead);
        snakeBody.removeLast();
    }

    public void grow() {
        snakeBody.addLast(snakeBody.getLast());
    }

    public boolean checkCollision() {
        Point head = snakeBody.getFirst();
        for (int i = 1; i < snakeBody.size(); i++) {
            if (head.equals(snakeBody.get(i))) return true;
        }
        return false;
    }

    public boolean outOfBounds() {
        Point head = snakeBody.getFirst();
        return (head.x < 0 || head.x > width || head.y < 0 || head.y > height);
    }

    public void setDirection(Point newDir) {
        this.direction = newDir;
    }

    public LinkedList<Point> getSnakeBody() {
        return snakeBody;
    }
}

