public class ExpressionVisitor implements Visitor {
    public float result(Expression expr) {
        return expr.accept(this);
    }

    @Override
    public float visit(AddExpr expr) {
        return expr.getValue1() + expr.getValue2();
    }

    @Override
    public float visit(MultiplyExpr expr) {
        return expr.getValue1() * expr.getValue2();
    }

    @Override
    public float visit(PowerExpr expr) {
        return (float) Math.pow(expr.getValue1(), expr.getValue2());
    }

}
