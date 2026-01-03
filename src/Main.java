//TIP Example (x+3)-2 | (x+y)-2
void main() {
    Context context=new Context();
    context.setMap("x",5);
    context.setMap("y",30);
    VariableExpression x = new VariableExpression("x");
    VariableExpression y = new VariableExpression("y");
    NumericExpression two = new NumericExpression(2);

    AdditionExpression add = new AdditionExpression(x, y);
    SubstractionExpression minus = new SubstractionExpression(add, two);

    System.out.println(minus.interpret(context)); // we must pass the context that saves the data of x and the data of any other vars saved in the map of this context
}
