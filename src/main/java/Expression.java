public interface Expression {
    float accept(Visitor visitor);
}
