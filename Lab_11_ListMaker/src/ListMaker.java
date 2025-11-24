import java.util.Scanner;
import java.util.ArrayList;

public class ListMaker {
    private static ArrayList<String> myArrList = new ArrayList<>();
    private static  Scanner in = new Scanner(System.in);
    private static String varInput = "";
    private static boolean Q = false;
    public static void main(String[] args) {
        do {
            varInput = SafeInput.getRegExString(in, "What menu option would you like. " +
                            "\nA – Add an item to the list" +
                            "\nD – Delete an item from the list" +
                            "\nI – Insert an item into the list" +
                            "\nP – Print the list" +
                            "\nQ – Quit the program\n",
                    "[AaDdIiPpQq]");
            if (varInput.equalsIgnoreCase("A")) {
                add(in, "What item would you like to add: ", varInput);
                numberedList();
            }
            else if (varInput.equalsIgnoreCase("D")) {
                delete(in);
                numberedList();
            }
            else if (varInput.equalsIgnoreCase("I")) {
                insert(in, "What item would you like to insert into the array: ", varInput);
                numberedList();
            }
            else if (varInput.equalsIgnoreCase("P")) {
                print(in, " ", varInput);
            }
            else if (varInput.equalsIgnoreCase("Q")) {
                quit(in, " ",varInput);
            }
        }while (!Q);
    }


    public static void add(Scanner in, String prompt, String regEx) {
        String add = " ";

        System.out.println(prompt);
        add = in.nextLine();

        myArrList.add(add);
        System.out.println(myArrList);
        Q = false;

    }

    public static void delete(Scanner in){
        String delete = " ";
        int d = 0;
        int d2 = 0;

        d = SafeInput.getRangedInt(in,"What position would you like to delete",1,myArrList.size());
        d2 = d - 1;

        myArrList.remove(d2);
        System.out.println(myArrList);

        Q = false;

    }

    public static void insert(Scanner in, String prompt, String regEx){
        int position = 0;
        int position2 = 0;

        System.out.println(prompt);
        String insert = in.nextLine();

        position = SafeInput.getRangedInt(in,"What position would you like to use",1,myArrList.size());
        position2 = position - 1;

        myArrList.add(position2, insert);
        System.out.println(myArrList);
        Q = false;
    }

    public static void print(Scanner in, String prompt, String regEx){
        String print = " ";

        System.out.println(myArrList);
        Q = false;
    }

    public static void quit(Scanner in, String prompt, String regEx){
        Q = true;
        boolean yesNo;

        if (Q = true) {
            yesNo = SafeInput.getYNConfirm(in, "Would you like to quit the List Maker (Y or N)");
            Q = yesNo;
        }

    }

    public static void numberedList(){
        ArrayList<Integer> counts = new ArrayList<>();

        for (int i = 1; i < myArrList.size() + 1; i++){
            counts.add(i);
        }
        System.out.println(counts);
    }
}
