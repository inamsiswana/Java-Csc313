public class InchesToFeet {
    public static void main(String[]args){

        int inches = 86;

        int feet = inches / 12;

        int remainderFeet = inches % 12;

        System.out.print(feet + " feet " + remainderFeet + " inches");

    }
}
