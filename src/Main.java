import java.text.ParseException;

import java.util.Scanner;


public class Main {
    public static void main(String[] args) throws ParseException {
        Scanner scanner =new Scanner(System.in);
        LinkedStack  lls=new LinkedStack ();
        while (true) {
            System.out.println("The Menu Of Employee Request : ");
            System.out.println("1: add applection");
            System.out.println("2: remove applection");
            System.out.println("3: Dysplay total of applecation ");
            System.out.println("4: Show The Max And Min Salary");
            System.out.println("5: Serch The aplcation By Employee Name");
            System.out.println("6: Dispaly all applecation ");
            System.out.println("7: Exit");
            System.out.println("---Shose The Opation : ");
            int chose=scanner.nextInt();
            switch (chose){
                case 1:
                    lls.addAplication();
                    break;

                case 2:
                    System.out.println( " the Requste was deleted :   \n" +   lls.pop());
                    break;
                case 3:
                    System.out.println( "the Size : "+lls.getSize());
                    break;

                case 4:
                    lls.maxminSalary();
                    break;

                case 5:
                    System.out.println("Enter The  name of Employee To Search :");
                    String nameEmployee=scanner.next();
                    lls.FindByName(nameEmployee);
                    break;

                case 6:
                    System.out.println(lls);
                    break;

                case 7:
                    return;

            }
        }
    }
}


