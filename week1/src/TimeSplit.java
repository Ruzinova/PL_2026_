// Task 4. Read a number of seconds and split it into hours, minutes and seconds.
//
// Expected console session:
//   Total seconds: 7384
//   2 h 3 min 4 s
//
// Hint: you only need the operators / and % on whole numbers.
void main() {
    int time = Integer.parseInt(IO.readln("Input amount of seconds: "));
    int hours = time / 3600;
    int minutes = time % 3600 / 60;
    int seconds = time % 60;

    IO.println(hours + " h " + minutes + " min " + seconds + " s");
}
