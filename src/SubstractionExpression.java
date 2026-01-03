public class SubstractionExpression implements Expression {

    private Expression left;
    private Expression right;

    public SubstractionExpression(Expression left, Expression right) {
        this.left = left;
        this.right = right;
    }

    @Override
    public int interpret() {
        return this.left.interpret() - this.right.interpret();
    }

}
