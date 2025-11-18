public class MultiplyExpr implements Expression {
    private float value1;
    private float value2;

    public MultiplyExpr(float value1, float value2) {
        this.value1 = value1;
        this.value2 = value2;
    }

    public float getValue1() {
        return value1;
    }

    public float getValue2() {
        return value2;
    }

    public float accept(Visitor visitor) {
        return visitor.visit(this);
    }
}
