public class NumericExpression implements Expression {
    private int number;
    public NumericExpression(int number) {
        this.number = number;
    }
    @Override
    public int interpret(Context context) {
        return this.number;
    }
}
