void main(){
    IO.println("Enter number 1:");
    int num1 = Integer.parseInt(IO.readln());

    IO.println("Enter number 2:");
    int num2 = Integer.parseInt(IO.readln());

    IO.println("Enter number 3:");
    int num3 = Integer.parseInt(IO.readln());

    IO.println("Enter number 4:");
    int num4 = Integer.parseInt(IO.readln());

    IO.println("Enter number 5:");
    int num5 = Integer.parseInt(IO.readln());

    int total = num1 + num2 + num3 + num4 + num5;
    float average = total / 5;
    
    IO.println("Your Answer Is:" + total + " And Average Is:" + average + "naja");
}