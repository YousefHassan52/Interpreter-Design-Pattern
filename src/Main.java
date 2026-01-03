//TIP Example (5+3)-2
void main() {
    NumericExpression five = new NumericExpression(5);
    NumericExpression three = new NumericExpression(3);
    NumericExpression two = new NumericExpression(2);

    AdditionExpression add = new AdditionExpression(five, three);
    SubstractionExpression minus = new SubstractionExpression(add, two);

    System.out.println(minus.interpret());
}
