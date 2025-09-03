package snakegame;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.LinkedList;

import static org.junit.jupiter.api.Assertions.*;

public class SnakeEngineTest {

    private SnakeEngine engine;

    @BeforeEach
    public void setUp() {
        engine = new SnakeEngine(400, 400);
    }

    @Test
    public void testInitialPosition() {
        LinkedList<SnakeEngine.Point> body = engine.getSnakeBody();
        assertEquals(1, body.size());
        SnakeEngine.Point head = body.getFirst();
        assertEquals(200, head.x);
        assertEquals(200, head.y);
    }

    @Test
    public void testMove() {
        engine.move();
        LinkedList<SnakeEngine.Point> body = engine.getSnakeBody();
        SnakeEngine.Point head = body.getFirst();
        assertEquals(220, head.x);
        assertEquals(200, head.y);
        assertEquals(1, body.size());
    }

    @Test
    public void testGrow() {
        engine.grow();
        assertEquals(2, engine.getSnakeBody().size());
    }

    @Test
    public void testOutOfBounds() {
        engine.setDirection(engine.new Point(1000, 0)); 
        engine.move();
        assertTrue(engine.outOfBounds());
    }
}
