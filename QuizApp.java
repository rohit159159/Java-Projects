import java.util.*;

public class QuizApp{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String [] questions = {
               "Which keyword is ued to inherit a class in java? ",
               "Which data type stores true/false? ",
                "JVM stands for?",
                "Which operator is used for object creation?",
                "Which method is the entry point of Java?",
                "Which collection allows duplicate elements?"
        };
        String [] [] options ={
                {"1. extends", "2. implement", "3. super", "4. import"},
                {"1. int", "2. boolean", "3. string", "4. char"},
                {"1. Java Virtual Machine", "2. Java Version Manager", "3. Just Virtual Memory", "4. Java Virtual Memory"},
                {"1. new", "2. create", "3. alloc", "4. make"},
                {"1. start()", "2. main()", "3. run()", "4. execute()"},
                {"1. HashSet", "2. TreeSet", "3. ArrayList", "4. LinkedList"}

        };
        int [] answers = {1,2,1,1,2,3};

        boolean playAgain = true;
        while(playAgain){

            int score=0;
            System.out.println("\n \uD83C\uDFAF WELCOME TO THE JAVA QUIZ");
            System.out.println("----------------------------------------------");

            List <Integer> indexList=new ArrayList<>();
            for (int i = 0; i < questions.length; i++) {
                indexList.add(i);

                Collections.shuffle(indexList);
                for (int idx: indexList){
                    System.out.println("\n" + questions[idx]);
                    for (String opt: options[idx]){
                        System.out.println(opt);
                    }
                }
            }
        }
    }
}