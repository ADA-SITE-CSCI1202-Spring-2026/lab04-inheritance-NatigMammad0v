package week06;

public class MathDemo {
    public int min(int a, int b) {
        if (a < b) {
            return a;
        } else {
            return b;
        }
    }
    
    public int max(int a, int b) {
        if (a > b) {
            return a;
        } else {
            return b;
        }
    }
    
    public int sum(int[] args) {
        int total = 0;
        
        for (int i = 0; i < args.length; i++) {
            total += args[i];
        }
        
        return total;
    }
    
    public static void main(String[] args) {
        MathDemo demo = new MathDemo();
        
        int[] numbers = {1, 2, 3, 4};
        
        System.out.println(demo.min(5, 3));
        System.out.println(demo.max(5, 3));
        System.out.println(demo.sum(numbers));
    }
}
