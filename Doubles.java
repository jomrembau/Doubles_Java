public class Doubles {
    public static void main(String[] args) {

        int dice1 = -1;
        int dice2 = -2;

        while (dice1 != dice2) {
            dice1 = randomNumber();
            dice2 = randomNumber();
            System.out.println(dice1 +" and " + dice2);
        }
        
    }
    public static int randomNumber () {
        double value = (Math.random() * 6) + 1;
        return (int)value;
    }
}
