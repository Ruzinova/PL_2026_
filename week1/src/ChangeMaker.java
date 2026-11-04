// Task 6 (stretch). Read an amount in denars (a whole number).
// Print how many pieces of 500, 100, 50, 10, 5 and 1 are needed,
// always using the largest possible piece first.
//
// Expected console session:
//   Amount: 1786
//   500 x 3
//   100 x 2
//   50 x 1
//   10 x 3
//   5 x 1
//   1 x 1
void main() {
    int amount = Integer.parseInt(IO.readln("Amount: "));
    IO.println("500 x " + amount / 500);
    amount %= 500;
    IO.println("100 x " + amount / 100);
    amount %= 100;
    IO.println("50 x " + amount / 50);
    amount %= 50;
    IO.println("10 x " + amount / 10);
    amount %= 10;
    IO.println("5 x " + amount / 5);
    amount %= 5;
    IO.println("1 x " + amount);
}