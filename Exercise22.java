public class Exercise22 {
    public static void main(String[] args){
        int x=1;
        int z= x - x-- - x++ + --x -x + x-- + x;
        System.out.println("The new x is " + x);
        System.out.println("z is " + z);
    }
}
