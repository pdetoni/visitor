import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ExpressionTest {

    @Test
    void mustReturnCorrectAddResult() {
        Expression expr = new AddExpr(7.5F, 2.5F);

        ExpressionVisitor visitor = new ExpressionVisitor();
        assertEquals(10F, expr.accept(visitor));
    }

    @Test
    void mustReturnCorrectMultResult() {
        Expression expr = new MultiplyExpr(7.5F, 2.5F);

        ExpressionVisitor visitor = new ExpressionVisitor();
        assertEquals(18.75F, expr.accept(visitor));
    }

    @Test
    void mustReturnCorrectPowerResult() {
        Expression expr = new PowerExpr(10F, 3F);

        ExpressionVisitor visitor = new ExpressionVisitor();
        assertEquals(1000F, expr.accept(visitor));
    }

}