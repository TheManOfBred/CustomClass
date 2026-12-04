public class YousifTester {
   public static void main(String[] args) {
      
      Parent mom = new Parent("Placeholder", 45);
      Yousif yousif1 = new Yousif();
      Yousif yousif2 = new Yousif(5, 48.0, "Chicago", "Doggy", false, mom);
      Yousif yousif3 = new Yousif(2, "Chicago", mom);
      
      
      System.out.println(yousif1);
      System.out.println(yousif2);
      System.out.println(yousif3);
      System.out.println(mom);
      
      
      
   }
}