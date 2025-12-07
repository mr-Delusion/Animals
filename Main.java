import java.util.ArrayList;

public class Main {
   public Main() {
   }

   public static void main(String[] var0) {
      ArrayList var1 = new ArrayList();
      var1.add("Lion");
      var1.add("Tiger");
      var1.add("Cheetah");
      System.out.println("----Printing Current Array ------");
      System.out.println(var1);
      var1.clear();
      System.out.println("----printing cleared Array----");
      System.out.println(var1);
      if (var1.isEmpty()) {
         System.out.println("Array is empty");
      } else {
         System.out.println("Array is NOT empty");
      }

      var1.add("Lion");
      var1.add("Tiger");
      var1.add("Cheetah");
   }
}