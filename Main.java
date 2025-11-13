public class Main {
    public static boolean dateIsBefore(int m1, int d1, int m2, int d2) {
        if (m1 < m2) {
            return true;
        }

        if (m1 == m2) {
            return d1 < d2;
        }


        return false;
    }

    public static void main(String[] args) {
        System.out.println("--- Testing dateIsBefore Method ---");

   
        boolean result1 = dateIsBefore(6, 3, 9, 20);
        System.out.println("dateIsBefore(6, 3, 9, 20): " + result1 + " (Expected: true)");


        boolean result2 = dateIsBefore(10, 1, 2, 25);
        System.out.println("dateIsBefore(10, 1, 2, 25): " + result2 + " (Expected: false)");

     
        boolean result3 = dateIsBefore(8, 15, 8, 15);
        System.out.println("dateIsBefore(8, 15, 8, 15): " + result3 + " (Expected: false)");
        
      
        boolean result4 = dateIsBefore(8, 15, 8, 16);
        System.out.println("dateIsBefore(8, 15, 8, 16): " + result4 + " (Expected: true)");
        
        System.out.println("-----------------------------------");
    }
}