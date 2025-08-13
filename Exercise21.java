public class Exercise21 {
    public static void main(String[] args){
        int x=1;
        int y= x + ++x - x-- - x++ + x - x--;
        System.out.println("x is " + x);
        System.out.println("y is " + y);
    }
}
