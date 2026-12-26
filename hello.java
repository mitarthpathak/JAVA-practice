//class hello{
//        public static void main(String arr[]){
  //          String day = "sunday";
    //        String result = "";
//
  //          result = switch(day){
      //          case "saturday" -> "6am";
    //            case "monday" -> "7am";
        //        default -> "9am";
          //  };
//
  //          System.out.println(result);
    //    }
//}
// ENHANCED VERSION OF FOR LOOP
//class hello{
  //  public static void main(String arr[]){
    //    int table[] = {2, 4, 6, 8, 10, 12, 14, 16, 18, 20};
      //  for (int y : table){
        //    System.out.print(y + "\n");
//        }
  //  }
//} 

// ENCAPSULATION
// class mitarth{
//     private String name = "mitarth";
//     private String pass = "gotohell";
//     //only and only if methods are used then the value of the variable will be shown 
//     public String getname(){
//         return name;
//     }
//     public String pass(){
//         return pass;
//     }

// }
// class demo{
//     public static void main(String arr[]){
//             System.out.println("this is in main");
//             mitarth data = new mitarth();
//             System.out.println(data.getname());
//             System.out.println(data.pass());
//         }
// }






//RECURSION- 
class Demo{
        public static int counter(int n){
              if (n > 5){
                  return 1;
              }

              return counter(n +1);
        }
        public static int factorial(int n){//5
              if (n<=1){
                return n;
              }
              return (n*factorial(n-1));
        }
        public static void main(String arr[]){
              int fact = factorial(5);
              System.out.println(fact);
        }
}
