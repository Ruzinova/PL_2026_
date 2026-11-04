// Task 3. Read a temperature in Celsius and print it in Fahrenheit.
//
// Formula: fahrenheit = celsius * 9 / 5 + 32
//
// Expected console session:
//   Temperature in Celsius: 25
//   25.0 C is 77.0 F
//
// When it works, try 36.6 as well. Look closely at the result and explain it
// with what you saw in the lecture (DoubleTrap).
void main() {
    double tempInC = Double.parseDouble(IO.readln("Temperature in Celsius: "));
    double tempInF = tempInC * 9 / 5 + 32;
    IO.println(tempInC + " C is " + tempInF + " F");
}
