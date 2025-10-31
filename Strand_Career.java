package Methods;

import java.util.HashMap;
import java.util.Scanner;

public class Strand_Career {
    private Scanner sc = new Scanner(System.in);
    HashMap<Integer, String> Xstrand = new HashMap<>();
    void studentStrand(){
        Xstrand.put(1, "MAWD");
        Xstrand.put(2, "STEM");
        Xstrand.put(3, "HUMSS");
        Xstrand.put(4, "ABM");
    }

    public void MAWD(){
        while(true) {
            System.out.println(" = ".repeat(8) + " CAREER TO PURSUE MAWD" + " = ".repeat(8));
            System.out.println("[1] - FullStack Developer\n[2] - Data Analytics\n[3] - Network Engineer\n[4] - Cloud Engineer");
            System.out.print("\tView Description: ");
            int des = sc.nextInt();
            if (des == 1) {
                System.out.println("A Full-Stack Developer builds and maintains both the front end and back end of websites or applications.\nThey handle everything from user interface design to server, database, and API development.");
            } else if (des == 2) {
                System.out.println("A Data Analyst collects, processes, and interprets data to help organizations make informed decisions.\nThey use tools and statistical methods to uncover trends and insights from large data sets.");
            } else if (des == 3) {
                System.out.println("A Network Engineer designs, implements, and maintains computer networks that support data communication.\nThey ensure reliable connectivity, troubleshoot network issues, and optimize performance for organizations.");
            } else if (des == 4) {
                System.out.println("A Cloud Engineer designs, builds, and manages cloud-based systems and infrastructure.\nThey ensure scalability, security, and reliability of cloud services for organizations.");
            }else {
                System.out.println("Invalid input.");
            }
        }
    }

    public void STEM() {
        while(true) {
            System.out.println(" = ".repeat(8) + " CAREER TO PURSUE STEM " + " = ".repeat(8));
            System.out.println("[1] - Software Engineer\n[2] - Data Scientist\n[3] - Mechanical Engineer\n[4] - Civil Engineer");
            System.out.print("\tView Description: ");
            int des = sc.nextInt();
            System.out.println(" - ".repeat(22));
            if (des == 1) {
                System.out.println("A Software Engineer designs, develops, and tests computer programs and applications.\nThey use programming languages and problem-solving skills to build efficient and reliable software.");
            } else if (des == 2) {
                System.out.println("A Data Scientist analyzes complex data to find patterns and insights that help guide business decisions.\nThey use programming, statistics, and machine learning to interpret and visualize data.");
            } else if (des == 3) {
                System.out.println("A Mechanical Engineer designs, builds, and tests machines and mechanical systems.\nThey apply physics and engineering principles to develop solutions for real-world problems.");
            } else if (des == 4) {
                System.out.println("A Civil Engineer plans, designs, and oversees the construction of infrastructure projects like roads, bridges, and buildings.\nThey ensure structures are safe, sustainable, and built to last.");
            } else {
                System.out.println("Invalid input.");
            }
        }
    }
    public void HUMSS() {
        while(true) {
            System.out.println(" = ".repeat(8) + " CAREER TO PURSUE HUMSS " + " = ".repeat(8));
            System.out.println("[1] - Teacher\n[2] - Journalist\n[3] - Psychologist\n[4] - Lawyer");
            System.out.print("\tView Description: ");
            int des = sc.nextInt();
            System.out.println(" - ".repeat(22));
            if (des == 1) {
                System.out.println("A Teacher educates students by creating lessons and guiding them to understand new concepts.\nThey help shape knowledge, skills, and values for personal and academic growth.");
            } else if (des == 2) {
                System.out.println("A Journalist researches, writes, and reports news stories for print, broadcast, or online media.\nThey inform the public by delivering accurate and timely information.");
            } else if (des == 3) {
                System.out.println("A Psychologist studies human behavior and mental processes to help people improve their well-being.\nThey provide counseling, conduct research, and offer strategies for personal development.");
            } else if (des == 4) {
                System.out.println("A Lawyer represents clients in legal matters, provides legal advice, and interprets laws.\nThey work to ensure justice, fairness, and protection of rights in society.");
            } else {
                System.out.println("Invalid input.");
            }
        }
    }
    public void ABM() {
        while(true) {
            System.out.println(" = ".repeat(8) + " CAREER TO PURSUE ABM " + " = ".repeat(8));
            System.out.println("[1] - Accountant\n[2] - Entrepreneur\n[3] - Marketing Manager\n[4] - Financial Analyst");
            System.out.print("View Description: ");
            int des = sc.nextInt();
            System.out.println(" - ".repeat(22));
            if (des == 1) {
                System.out.println("An Accountant manages and analyzes financial records to ensure accuracy and compliance.\nThey help organizations track expenses, prepare reports, and make sound financial decisions.");
            } else if (des == 2) {
                System.out.println("An Entrepreneur starts and manages their own business.\nThey identify opportunities, take risks, and create innovative products or services for profit and growth.");
            } else if (des == 3) {
                System.out.println("A Marketing Manager develops strategies to promote products and attract customers.\nThey analyze market trends and coordinate campaigns to boost sales and brand awareness.");
            } else if (des == 4) {
                System.out.println("A Financial Analyst studies financial data to guide investment and business decisions.\nThey assess risks, forecast trends, and help organizations plan for long-term success.");
            } else {
                System.out.println("Invalid input.");
            }
        }
    }


}
