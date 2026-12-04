public class Parent {
   private String parentName;
   private int parentAge;
   
  
   
   public Parent(String parentName, int parentAge) {
      this.parentName = parentName;
      this.parentAge = parentAge;
   }
   
   public String toString() {
      String returnString;
      returnString = "Parent's name: " + parentName;
      returnString += "\nParent's age: " + parentAge;
      return returnString;
   }
}