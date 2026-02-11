class IfExample {
     public static void main(String[] args) {
         int age = 18;

         if (age >=18) {
            System.out.println("you are an adult");

         }
     }
} 

class IfElseExample {
    public static void main(String[] args) {
        int number = 7;

        if (number % 2 == 0) {
            System.out.println(number + "is even");
            }else{
               System.out.println(number + "is odd");
            }
    }
}

//example 3
class GradeExample {
    public static void main(String[] args) {
        int marks = 85;

        if (marks >= 90) {
            System.out.println("Grade:A");
        }else if (marks >= 80) {
            System.out.println("Grade:B");
        }else if (marks >= 70) {
            System.out.println("Grade:C");
        }else if (marks >= 60) {
            System.out.println("Grade:D");
        }else{
            System.out.println("Grade:F");
        
        }
    }

}

class LogicalOperatersExample {
    public static void main(String[] args) {
        int age = 25;
        boolean hasTicket = true;

        if (age >=18 && hasTicket) {
            System.out.println("you tecan enter the movie");
        }
  
    boolean isWeekend = true;
    boolean isHoliday = false;

    if (isWeekend || isHoliday) {
        System.out.println("you can relax!");
    }
    boolean isRaining = false;

    if (!isRaining) {
        System.out.println("you don't need an umbrella");

    }
    }
}