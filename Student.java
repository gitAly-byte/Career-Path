package Methods;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Student extends Strand_Career{
    public Scanner sc = new Scanner(System.in);
    private ArrayList<User_Students> user = new ArrayList<>();
    public void studentChoice(){
        System.out.println(" = ".repeat(8) + " WELCOME TO CAREER PATH! " + " = ".repeat(8));
        System.out.print("\tEnter your name: ");
        String name = sc.nextLine();
        System.out.println(" - ".repeat(22));
        studentStrand();
        for (Map.Entry<Integer, String> availStrand : Xstrand.entrySet()){
            Integer num = availStrand.getKey();
            String strand = availStrand.getValue();
            System.out.println("no. " + num + " " + strand);
        }
        System.out.print("\tEnter your Strand: ");
        String strand = sc.nextLine();
        if (Xstrand.containsValue(strand)){
            User_Students u = new User_Students(name, strand);
            user.add(u);
            if (strand.equals("MAWD")){
                MAWD();
            } else if (strand.equals("STEM")) {
                STEM();
            } else if (strand.equals("HUMSS")) {
                HUMSS();
            } else if (strand.equals("ABM")) {
                ABM();
            }
        }

        }
    }

