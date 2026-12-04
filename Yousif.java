public class Yousif{
   //instance variables
   private int age;
   private double height;
   private String location;
   private String favoritePhrase;
   private boolean sayingPhraseCurrently;
   private Parent parent;
   
   //constructors
   public Yousif() {
      age = 16;
      height = .59;
      location = "Seattle";
      favoritePhrase = "Veda Veda Veda";
      
      sayingPhraseCurrently = false;
      parent = null;
   }
   
   public Yousif(int age, double height, String location, String favoritePhrase,   boolean sayingPhraseCurrently, Parent parent) {
      this.age = age;
      this.height = height;
      this.location = location;
      this.favoritePhrase = favoritePhrase;
      this.sayingPhraseCurrently = sayingPhraseCurrently;
      this.parent = parent;
   }
   //this constructor is og Yousif
   public Yousif(int age, String location, Parent parent) {
      this.age = age;
      height = .59;
      this.location = location;
      favoritePhrase = "Veda Veda Veda";
      sayingPhraseCurrently = false;
      this.parent = parent;
   }
   
   //methods
   public void sing() {
      //Yousif will sing his favorite phrase
      System.out.println("Yousif says " + favoritePhrase);
      sayingPhraseCurrently = true;
   }
   
   public void stopSing() {
      //Yousif will stop singing his favorite phrase
      sayingPhraseCurrently = false;
   }
   
   public void laugh() {
      //Yousif will laugh
      System.out.println("Yousif says hoohohohohhoho");
   }
   
   public void move(String location) {
      //Yousif will update location to newLoc
      this.location =  location;
   }
   
   public int birthday() {
      //Age will increase by 1
      age = getAge() + 1;
      return age;
   }
   //getter or accessor
   public int getAge() {
      return age;
   }
   
   public String getLoc() {
      return location;
   }
   
   public String toString() {
      String returnString;
      returnString = "Age: " + age;
      returnString += "\nHeight: " + height;
      returnString += "\nLocation: " + location;
      returnString += "\nFavorite phrase: " + favoritePhrase;
      return returnString;
   }
}