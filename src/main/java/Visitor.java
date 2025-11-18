public interface Visitor {

    float visit(AddExpr expr);
    float visit(MultiplyExpr expr);
    float visit(PowerExpr expr);

}
