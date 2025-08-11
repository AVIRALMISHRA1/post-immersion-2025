public class Q3 {
    public static void main(String[] args) {
        int n = 2;
        switch (n) {
            case 1:
                System.out.println("One");
                break;
            case 2:
                n = n + 1;
                System.out.println("Two");
            case 3:
                if (n == 3) break; 
                System.out.println("Three");
                break;
            default:
                System.out.println("Other");
        }
    }
}

