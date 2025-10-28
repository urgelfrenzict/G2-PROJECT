package LAB_ACT;
import java.util.*;
import java.math.*;

public class PROJECT {
	
	public static final String Whitetxt = "\033[37m";
	public static final String Reset = "\033[0m";
	public static final String BlackBG = "\033[40m";
	public static final String Yellowtxt = "\033[33m";
	public static final String Cyantxt= "\u001B[36m";
    static Scanner sc = new Scanner(System.in);
    static int option;
    static double num1;
    static double num2;
    static double radius;
    static double side;
    static double Cm;
    static double result;
    static double result2;
    static boolean exit = false;
	public static int i;

    public static void main(String[] args) throws InterruptedException {
    	loading();
    	Clearscreen();
        StartScreen();
        StartScreen();
        Invalid();
    }

    private static void Invalid() {
		// TODO Auto-generated method stub
		
	}

	public static void Clearscreen() {
        for (int i = 0; i <= 35; i++) {
            System.out.print("\r\n");
        }
    }

    public static void StartScreen() throws InterruptedException {
        System.out.println(Yellowtxt + BlackBG);
        System.out.println("\t\t\t\t\t\t"+"                                                                                                                                                                                     \r\n"
+"\t\t\t\t"+"◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆ _____ _____ _____ ____ _◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆                                                  \r\n"
+"\t\t\t\t"+"◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆|     |   __|   | |  |  |◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆                                                  \r\n"             
+"\t\t\t\t"+"◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆| | | |   __| | | |  |  |◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆                                                  \r\n"
+"\t\t\t\t"+"◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆|_|_|_|_____|_|___|_____|◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆                                                 \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                              \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                           \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                           \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                             \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                                   \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                                 \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                              \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                                \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                               \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                                \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                                    \r\n"
+"\t\t\t\t"+ "                                                             [1] Start                                                                                                                                         \r\n"
+"\t\t\t\t"+ "                                                             [2] About Us                                                                                                                                       \r\n"
+"\t\t\t\t"+ "                                                             [3] Exit                                                                                                                                      \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                           \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                           \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                           \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆                                                    \r\n"
+"\t\t\t\t"+ "◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆                                                   \r\n"
+"\t\t\t\t"+ "◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆                                                 ");
        
        try {
            option = (int) getUserInput1();
            switch (option) {
                case 1:
                    Start();
                    break;
                case 2:
                    Aboutus();
                    break;
                case 3:
                    Exit();
                    break;
                default:
                	System.out.println("\t\t\t\t\t\t"+"                                                                                                                                                                       \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                          \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                               \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                               \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                            \r\n"
        	    			+"\t\t\t\t\t\t"+ "                              ██╗███╗░░██╗██╗░░░██╗░█████╗░██╗░░░░░██╗██████╗░██╗                                                                                                                        \r\n"
        	    			+"\t\t\t\t\t\t"+ "                              ██║████╗░██║██║░░░██║██╔══██╗██║░░░░░██║██╔══██╗██║                                                                                                                                                      \r\n"
        	    			+"\t\t\t\t\t\t"+ "                              ██║██╔██╗██║╚██╗░██╔╝███████║██║░░░░░██║██║░░██║██║                                                                                                                        \r\n"
        	    			+"\t\t\t\t\t\t"+ "                              ██║██║╚████║░╚████╔╝░██╔══██║██║░░░░░██║██║░░██║╚═╝                                                                                                                        \r\n"
        	    			+"\t\t\t\t\t\t"+ "                              ██║██║░╚███║░░╚██╔╝░░██║░░██║███████╗██║██████╔╝██╗                                                                                                                        \r\n"
        	    			+"\t\t\t\t\t\t"+ "                              ╚═╝╚═╝░░╚══╝░░░╚═╝░░░╚═╝░░╚═╝╚══════╝╚═╝╚═════╝░╚═╝                                                                                                                                                                         \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                               \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                             \r\n"
        	    	      	+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                       \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                        \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                         \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                     \r\n"
        	    		    +"\t\t\t\t\t\t"+ "                                                                                                                                                                                                             \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                       \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                       \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                       \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                     \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                               \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                   \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                       \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                  \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                           \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                 \r\n");
                    Thread.sleep(1000);
                	break;
                	                
                	            }
                	        } catch (InputMismatchException e) {
                	            Clearscreen();
                	            sc.nextLine();
                	            
                	        }
                	    }
            


    public static void Start() throws InterruptedException {
        Clearscreen();
        System.out.println(Yellowtxt + BlackBG);
        System.out.println("\t\t\t\t\t\t"+"                                                                                                                                                                                     \r\n"
+"\t\t\t\t"+"◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆ _____ _____ _____ ____ _◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆                                                  \r\n"
+"\t\t\t\t"+"◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆|     |   __|   | |  |  |◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆                                                  \r\n"             
+"\t\t\t\t"+"◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆| | | |   __| | | |  |  |◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆                                                  \r\n"
+"\t\t\t\t"+"◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆|_|_|_|_____|_|___|_____|◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆                                                 \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                              \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                           \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                           \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                             \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                                   \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                                 \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                              \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                                \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                               \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                                \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                                    \r\n"
+"\t\t\t\t"+ "                                                       [1] Calculator                                                                                                                        \r\n"                                                                                                                                        
+"\t\t\t\t"+ "                                                       [2] Area and Circumference                                                                                                                       \r\n"                                                                                                                                      
+"\t\t\t\t"+ "                                                       [3] Area and Perimeter                                                                                                               \r\n"                                                                                                                                     
+"\t\t\t\t"+ "                                                       [4] Conversion                                                                                                                              \r\n"                                                                                                                               
+"\t\t\t\t"+ "                                                       [5] Back/Return                                                                                                                              \r\n"                                                                                        
+"\t\t\t\t"+ "                                                       [6] Exit                                                                                                                                 \r\n"                                                                                                                              
+"\t\t\t\t"+ "                                                                                                                                                                                           \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                           \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                           \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆                                                    \r\n"
+"\t\t\t\t"+ "◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆                                                   \r\n"
+"\t\t\t\t"+ "◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆                                                 ");
        
        try {
            option = (int) getUserInput1();
            switch (option) {
                case 1:
                    Clearscreen();
                    Calculator1();
                    break;
                case 2:
                    Clearscreen();
                    AreaAndCircumference();
                    break;
                case 3:
                    Clearscreen();
                    AreaAndPerimeter();
                    break;
                case 4:
                    Clearscreen();
                    Conversion();
                    break;
                case 5:
                    Clearscreen();
                    StartScreen();
                    break;
                case 6:
                    Clearscreen();
                    Exit();
                    break;
                default:
                	System.out.println("\t\t\t\t\t\t"+"                                                                                                                                                                       \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                          \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                               \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                               \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                            \r\n"
        	    			+"\t\t\t\t\t\t"+ "                              ██╗███╗░░██╗██╗░░░██╗░█████╗░██╗░░░░░██╗██████╗░██╗                                                                                                                        \r\n"
        	    			+"\t\t\t\t\t\t"+ "                              ██║████╗░██║██║░░░██║██╔══██╗██║░░░░░██║██╔══██╗██║                                                                                                                                                      \r\n"
        	    			+"\t\t\t\t\t\t"+ "                              ██║██╔██╗██║╚██╗░██╔╝███████║██║░░░░░██║██║░░██║██║                                                                                                                        \r\n"
        	    			+"\t\t\t\t\t\t"+ "                              ██║██║╚████║░╚████╔╝░██╔══██║██║░░░░░██║██║░░██║╚═╝                                                                                                                        \r\n"
        	    			+"\t\t\t\t\t\t"+ "                              ██║██║░╚███║░░╚██╔╝░░██║░░██║███████╗██║██████╔╝██╗                                                                                                                        \r\n"
        	    			+"\t\t\t\t\t\t"+ "                              ╚═╝╚═╝░░╚══╝░░░╚═╝░░░╚═╝░░╚═╝╚══════╝╚═╝╚═════╝░╚═╝                                                                                                                                                                         \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                               \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                             \r\n"
        	    	      	+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                       \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                        \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                         \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                     \r\n"
        	    		    +"\t\t\t\t\t\t"+ "                                                                                                                                                                                                             \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                       \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                       \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                       \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                     \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                               \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                   \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                       \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                  \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                           \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                 \r\n");
                    Thread.sleep(1000);
                    Start();
                    break;
            }
        } catch (InputMismatchException e) {
            Clearscreen();
            sc.nextLine();
            Start();
        }
    }

    public static void Calculator1() throws InterruptedException {
        Calculator();
    }

    public static void Exit() throws InterruptedException {
    	 Clearscreen();
    		System.out.println();
    		System.out.println(BlackBG+Whitetxt);
    		System.out.println("\t\t\t\t\t\t"+"                                                                                                                                                                                                                                                                                                                                \r\n"
    				+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                       \r\n"
    				+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                       \r\n"
    				+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                       \r\n"
    				+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                       \r\n"
    				+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                       \r\n"
    				+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                          \r\n"
    	            +"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                          \r\n"
    	            +"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                          \r\n"
    	            +"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                           \r\n"
    	            +"\t\t\t\t\t\t"+ "                                   ████████╗██╗░░██╗░█████╗░███╗░░██╗██╗░░██╗  ██╗░░░██╗░█████╗░██╗░░░██╗   ██                                                                                                                                                                                                       \r\n"
    	            +"\t\t\t\t\t\t"+ "                                   ╚══██╔══╝██║░░██║██╔══██╗████╗░██║██║░██╔╝  ╚██╗░██╔╝██╔══██╗██║░░░██║   ██                                                                                                                                                                                                       \r\n"
    	            +"\t\t\t\t\t\t"+ "                                   ░ ░██║░░░███████║███████║██╔██╗██║█████═╝░  ░╚████╔╝░██║░░██║██║░░░██║   ██                                                                                                                                                                                                       \r\n"
    	            +"\t\t\t\t\t\t"+ "                                   ░░░██║░░░██╔══██║██╔══██║██║╚████║██╔═██╗░  ░░╚██╔╝░░██║░░██║██║░░░██║   ██                                                                                                                                                                                                       \r\n"
    	            +"\t\t\t\t\t\t"+ "                                   ░░░██║░░░██║░░██║██║░░██║██║░╚███║██║░╚██╗  ░░░██║░░░╚█████╔╝╚██████╔╝                                                                                                                                                                                                              \r\n"
    	            +"\t\t\t\t\t\t"+ "                                   ░░░╚═╝░░░╚═╝░░╚═╝╚═╝░░╚═╝╚═╝░░╚══╝╚═╝░░╚═╝  ░░░╚═╝░░░░╚════╝░░╚═════╝░   ██                                                                                                                                                                                                                                      \r\n"
    	            +"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                        \r\n"  
    	            +"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                          \r\n"
    				+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                          \r\n"
    				+"\t\t\t\t\t\t"+ "░                                                                                                                                                                                                                                                               \r\n"
    				+"\t\t\t\t\t\t"+ "░                             ░                                                                                                                                                                                                                                      \r\n"
    				+"\t\t\t\t\t\t"+ "░░                                                                                                                                                                                                                                                                                                                                            \r\n"
    				+"\t\t\t\t\t\t"+ "░                                                                                                                                                                                                                                                                    \r\n"
    				+"\t\t\t\t\t\t"+ "░░░                                                                                                                                                                                                                                                              \r\n"
    				+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                                      \r\n"  
    				+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                        \r\n"  
    				+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                      \r\n"    
    				+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                       \r\n" 
    				+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                                                                                                                                                           \r\n"
    				+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                       \r\n"
    				+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                       \r\n"
    				+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                       \r\n"
    				+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                       \r\n"
    	            +"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                       \r\n"
    	            +"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                       \r\n"
    	            +"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                       \r\n"
    	            +"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                       \r\n"
    	            +"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                       \r\n"
    	            +"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                       \r\n"
    	            +"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                       \r\n"
    				+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                       \r\n"
    				+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                             ");
    				
    		Thread.sleep(3000);

    	System.out.println(Reset);
    	Thread.sleep(5000);
    }

    public static void Conversion() throws InterruptedException {
        Clearscreen();
        System.out.println(Yellowtxt + BlackBG);
        System.out.println("\n\t\t\t\t\t=== UNIT CONVERSION ===\n");
        System.out.println("\t\t\t\t\t[1] Centimeters to Meters");
        System.out.println("\t\t\t\t\t[2] Meters to Centimeters");
        System.out.println("\t\t\t\t\t[3] Celsius to Fahrenheit");
        System.out.println("\t\t\t\t\t[4] Fahrenheit to Celsius");
        System.out.println("\t\t\t\t\t[5] Return/Back");
        System.out.print("\n\t\t\t\t\tSelect option: ");
        
        try {
            option = (int) getUserInput1();
            
            switch (option) {
                case 1:
                    System.out.print("\n\t\t\t\t\tEnter centimeters: ");
                    Cm = getUserInput();
                    result = Cm / 100;
                    System.out.println("\t\t\t\t\t" + Cm + " cm = " + result + " meters");
                    break;
                case 2:
                    System.out.print("\n\t\t\t\t\tEnter meters: ");
                    double meters = getUserInput();
                    result = meters * 100;
                    System.out.println("\t\t\t\t\t" + meters + " m = " + result + " centimeters");
                    break;
                case 3:
                    System.out.print("\n\t\t\t\t\tEnter Celsius: ");
                    double celsius = getUserInput();
                    result = (celsius * 9.0/5.0) + 32;
                    System.out.println("\t\t\t\t\t" + celsius + "°C = " + String.format("%.2f", result) + "°F");
                    break;
                case 4:
                    System.out.print("\n\t\t\t\t\tEnter Fahrenheit: ");
                    double fahrenheit = getUserInput();
                    result = (fahrenheit - 32) * 5.0/9.0;
                    System.out.println("\t\t\t\t\t" + fahrenheit + "°F = " + String.format("%.2f", result) + "°C");
                    break;
                case 5:
                    Start();
                    return;
                default:
                    System.out.println("\t\t\t\t\tInvalid option!");
                    Thread.sleep(1000);
                    Conversion();
                    return;
            }
            
            System.out.println("\n\t\t\t\t\t[1] Return/Back\t\t[2] Exit");
            option = (int) getUserInput1();
            if (option == 1) {
                Start();
            } else if (option == 2) {
                Exit();
            }
        } catch (Exception e) {
            System.out.println("\t\t\t\t\tError occurred. Returning...");
            Thread.sleep(1000);
            Start();
        }
    }

    public static void AreaAndPerimeter() throws InterruptedException {
        Clearscreen();
        System.out.println(Yellowtxt + BlackBG);
        System.out.println("\n\t\t\t\t\t=== AREA AND PERIMETER OF SQUARE ===\n");
        
        System.out.print("\t\t\t\t\tEnter side length: ");
        side = getUserInput();
        
        double area = side * side;
        double perimeter = 4 * side;
        
        System.out.println("\n\t\t\t\t\tSide: " + side);
        System.out.println("\t\t\t\t\tArea: " + String.format("%.2f", area));
        System.out.println("\t\t\t\t\tPerimeter: " + String.format("%.2f", perimeter));
        System.out.println("\n\t\t\t\t\t[1] Return/Back\t\t[2] Exit");
        
        option = (int) getUserInput1();
        if (option == 1) {
            Start();
        } else if (option == 2) {
            Exit();
        }
    }

    public static void AreaAndCircumference() throws InterruptedException {
        Clearscreen();
        System.out.println(Yellowtxt + BlackBG);
        System.out.println("\n\t\t\t\t\t=== AREA AND CIRCUMFERENCE OF CIRCLE ===\n");
        
        System.out.print("\t\t\t\t\tEnter radius: ");
        radius = getUserInput();
        
        double area = Math.PI * radius * radius;
        double circumference = 2 * Math.PI * radius;
        
        System.out.println("\n\t\t\t\t\tRadius: " + radius);
        System.out.println("\t\t\t\t\tArea: " + String.format("%.2f", area));
        System.out.println("\t\t\t\t\tCircumference: " + String.format("%.2f", circumference));
        System.out.println("\n\t\t\t\t\t[1] Return/Back\t\t[2] Exit");
        
        option = (int) getUserInput1();
        if (option == 1) {
            Start();
        } else if (option == 2) {
            Exit();
        }
    }

    public static void Aboutus() throws InterruptedException {
        Clearscreen();
        System.out.println(Yellowtxt + BlackBG);
        System.out.println(
"\t\t\t\t\t\t"+"                                                                                                                                                                                     \r\n"
+"\t\t\t\t"+"◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆                                                  \r\n"
+"\t\t\t\t"+"◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆                                                  \r\n"             
+"\t\t\t\t"+"◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆                                                  \r\n"
+"\t\t\t\t"+"◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆                                                 \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                              \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                           \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                           \r\n"
+"\t\t\t\t"+ "                                           ███╗   ███╗███████╗███╗   ███╗██████╗ ███████╗██████╗                                                                                              \r\n"
+"\t\t\t\t"+ "                                           ████╗ ████║██╔════╝████╗ ████║██╔══██╗██╔════╝██╔══██╗                                                                                                   \r\n"
+"\t\t\t\t"+ "                                           ██╔████╔██║█████╗  ██╔████╔██║██████╔╝█████╗  ██████╔╝                                                                                               \r\n"
+"\t\t\t\t"+ "                                           ██║╚██╔╝██║██╔══╝  ██║╚██╔╝██║██╔══██╗██╔══╝  ██╔══██╗                                                                                              \r\n"
+"\t\t\t\t"+ "                                           ██║ ╚═╝ ██║███████╗██║ ╚═╝ ██║██████╔╝███████╗██║  ██║                                                                                               \r\n"
+"\t\t\t\t"+ "                                           ╚═╝     ╚═╝╚══════╝╚═╝     ╚═╝╚═════╝ ╚══════╝╚═╝  ╚═╝                                                                                                 \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                                              \r\n"
+"\t\t\t\t"+ "                                                             -Merencilla                                                                                                                                         \r\n"
+"\t\t\t\t"+ "                                                             -Urgel                                                                                                                                        \r\n"
+"\t\t\t\t"+ "                                                             -Buya                                                                                                                                         \r\n"
+"\t\t\t\t"+ "                                                             -Francisco                                                                                                                                                \r\n"
+"\t\t\t\t"+ "                                                             -Venezuela                                                                                                                                             \r\n"
+"\t\t\t\t"+ "                                                             -Pecundo                                                                                                                                                                    \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                              \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                                \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                               \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                                \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                                    \r\n"
+"\t\t\t\t"+ "                                                             [1] Return/Back                                                                                                                                        \r\n"
+"\t\t\t\t"+ "                                                             [2] Exit                                                                                                                                              \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                                             \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                           \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                           \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                           \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆                                                    \r\n"
+"\t\t\t\t"+ "◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆                                                   \r\n"
+"\t\t\t\t"+ "◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆                                                 ");

        try {
            option = (int) getUserInput1();
            switch (option) {
                case 1:
                    Clearscreen();
                    StartScreen();
                    break;
                case 2:
                    Exit();
                    break;
                default:
            System.out.println("\t\t\t\t\t\t"+"                                                                                                                                                                       \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                          \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                               \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                               \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                            \r\n"
        	    			+"\t\t\t\t\t\t"+ "                              ██╗███╗░░██╗██╗░░░██╗░█████╗░██╗░░░░░██╗██████╗░██╗                                                                                                                        \r\n"
        	    			+"\t\t\t\t\t\t"+ "                              ██║████╗░██║██║░░░██║██╔══██╗██║░░░░░██║██╔══██╗██║                                                                                                                                                      \r\n"
        	    			+"\t\t\t\t\t\t"+ "                              ██║██╔██╗██║╚██╗░██╔╝███████║██║░░░░░██║██║░░██║██║                                                                                                                        \r\n"
        	    			+"\t\t\t\t\t\t"+ "                              ██║██║╚████║░╚████╔╝░██╔══██║██║░░░░░██║██║░░██║╚═╝                                                                                                                        \r\n"
        	    			+"\t\t\t\t\t\t"+ "                              ██║██║░╚███║░░╚██╔╝░░██║░░██║███████╗██║██████╔╝██╗                                                                                                                        \r\n"
        	    			+"\t\t\t\t\t\t"+ "                              ╚═╝╚═╝░░╚══╝░░░╚═╝░░░╚═╝░░╚═╝╚══════╝╚═╝╚═════╝░╚═╝                                                                                                                                                                         \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                               \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                             \r\n"
        	    	      	+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                       \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                        \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                         \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                     \r\n"
        	    		    +"\t\t\t\t\t\t"+ "                                                                                                                                                                                                             \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                       \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                       \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                       \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                     \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                               \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                   \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                       \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                  \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                           \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                 \r\n");
                    Thread.sleep(1000);
                    Start();
                    break;
            }
        } catch (InputMismatchException e) {
            Clearscreen();
            sc.nextLine();
            Aboutus();
        }
    }

    public static void Calculator() throws InterruptedException {
        Clearscreen();
        System.out.println(Yellowtxt + BlackBG);
        System.out.println(
"\t\t\t\t\t\t"+"                                                                                                                                                                                     \r\n"
+"\t\t\t\t"+"◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆                                                  \r\n"
+"\t\t\t\t"+"◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆                                                  \r\n"             
+"\t\t\t\t"+"◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆                                                  \r\n"
+"\t\t\t\t"+"◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆                                                 \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                              \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                           \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                           \r\n"
+"\t\t\t\t"+ "                                ██████╗ █████╗ ██╗      ██████╗██╗   ██╗██╗      █████╗ ████████╗ ██████╗ ██████╗ \r\n"
+"\t\t\t\t"+ "                               ██╔════╝██╔══██╗██║     ██╔════╝██║   ██║██║     ██╔══██╗╚══██╔══╝██╔═══██╗██╔══██╗\r\n"
+"\t\t\t\t"+ "                               ██║     ███████║██║     ██║     ██║   ██║██║     ███████║   ██║   ██║   ██║██████╔╝\r\n"
+"\t\t\t\t"+ "                               ██║     ██╔══██║██║     ██║     ██║   ██║██║     ██╔══██║   ██║   ██║   ██║██╔══██╗\r\n"
+"\t\t\t\t"+ "                               ╚██████╗██║  ██║███████╗╚██████╗╚██████╔╝███████╗██║  ██║   ██║   ╚██████╔╝██║  ██║\r\n"
+"\t\t\t\t"+ "                               ╚═════╝╚═╝  ╚═╝╚══════╝ ╚═════╝ ╚═════╝ ╚══════╝╚═╝  ╚═╝   ╚═╝    ╚═════╝ ╚═╝  ╚═╝\r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                                                                                     \r\n"			                                                                                                                     
+"\t\t\t\t"+ "                                                                                                                                                                                                   \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                                 \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                                 \r\n"
+"\t\t\t\t"+ "                                                         [1] Addition                                                                                                                                                    \r\n"
+"\t\t\t\t"+ "                                                         [2] Subtraction                                                                                                                                  \r\n"
+"\t\t\t\t"+ "                                                         [3] Multiplication                                                                                                                                                                       \r\n"
+"\t\t\t\t"+ "                                                         [4] Division                                                                                                                                      \r\n"
+"\t\t\t\t"+ "                                                         [5] Back/Return                                                                                                                                        \r\n"
+"\t\t\t\t"+ "                                                         [6] Exit                                                                                                                                          \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                                 \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                                \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                                    \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                                        \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                                              \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                                             \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                           \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                           \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                           \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
+"\t\t\t\t"+ "◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆                                                    \r\n"
+"\t\t\t\t"+ "◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆                                                   \r\n"
+"\t\t\t\t"+ "◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆◆                                                 ");
        
        try {
            option = (int) getUserInput1();
            switch (option) {
                case 1:
                    Clearscreen();
                    addition();
                    break;
                case 2:
                    Clearscreen();
                    subtraction();
                    break;
                case 3:
                    Clearscreen();
                    //multiplication();
                    break;
                case 4:
                    Clearscreen();
                    //division();
                    break;
                case 5:
                    Clearscreen();
                    Start();
                    break;
                case 6:
                    Clearscreen();
                    Exit();
                    break;
                default:
                	System.out.println("\t\t\t\t\t\t"+"                                                                                                                                                                       \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                          \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                               \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                               \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                            \r\n"
        	    			+"\t\t\t\t\t\t"+ "                              ██╗███╗░░██╗██╗░░░██╗░█████╗░██╗░░░░░██╗██████╗░██╗                                                                                                                        \r\n"
        	    			+"\t\t\t\t\t\t"+ "                              ██║████╗░██║██║░░░██║██╔══██╗██║░░░░░██║██╔══██╗██║                                                                                                                                                      \r\n"
        	    			+"\t\t\t\t\t\t"+ "                              ██║██╔██╗██║╚██╗░██╔╝███████║██║░░░░░██║██║░░██║██║                                                                                                                        \r\n"
        	    			+"\t\t\t\t\t\t"+ "                              ██║██║╚████║░╚████╔╝░██╔══██║██║░░░░░██║██║░░██║╚═╝                                                                                                                        \r\n"
        	    			+"\t\t\t\t\t\t"+ "                              ██║██║░╚███║░░╚██╔╝░░██║░░██║███████╗██║██████╔╝██╗                                                                                                                        \r\n"
        	    			+"\t\t\t\t\t\t"+ "                              ╚═╝╚═╝░░╚══╝░░░╚═╝░░░╚═╝░░╚═╝╚══════╝╚═╝╚═════╝░╚═╝                                                                                                                                                                         \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                               \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                             \r\n"
        	    	      	+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                       \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                        \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                         \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                     \r\n"
        	    		    +"\t\t\t\t\t\t"+ "                                                                                                                                                                                                             \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                       \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                       \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                       \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                     \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                               \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                   \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                       \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                            \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                  \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                           \r\n"
        	    			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                 \r\n");
                    Thread.sleep(1000);
                    break;
            }
        } catch (InputMismatchException e) {
            Clearscreen();
            sc.nextLine();
            Calculator();
        }
    }

    public static void addition() throws InterruptedException {
        Clearscreen();
        System.out.println(Yellowtxt + BlackBG);
        System.out.println("\n\t\t\t\t\t=== ADDITION ===\n");
        
        System.out.print("\t\t\t\t\tEnter first number: ");
        num1 = getUserInput();
        
        System.out.print("\t\t\t\t\tEnter second number: ");
        num2 = getUserInput();
        
        result = num1 + num2;
        
        System.out.println("\n\t\t\t\t\tResult: " + num1 + " + " + num2 + " = " + result);
        System.out.println("\n\t\t\t\t\t[1] Return/Back\t\t[2] Exit");
        
        option = (int) getUserInput1();
        if (option == 1) {
            Calculator();
        } else if (option == 2) {
            Exit();
        } else {
            addition();
        }
    }

    public static void subtraction() throws InterruptedException {
        Clearscreen();
        System.out.println(Yellowtxt + BlackBG);
        System.out.println("\n\t\t\t\t\t=== SUBTRACTION ===\n");
        
        System.out.print("\t\t\t\t\tEnter first number: ");
        num1 = getUserInput();
        
        System.out.print("\t\t\t\t\tEnter second number: ");
        num2 = getUserInput();
        
    }



    public static void loading() throws InterruptedException {
    	String[] loading = {"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%##################%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%#####***##########%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%####*###############%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%###*##########%######%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%########%######%#######%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%######%@#####%@#######%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%#####################%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%###################%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%##################%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%###############%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			,
    			"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%#***#%%%%%###%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%#********##*******#%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%#*********#**********%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%**********##*********#%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%#*****######*******###%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%##################%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%#####***##########%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%####*###############%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%###*##########%######%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%########%######%#######%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%######%@#####%@#######%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%#####################%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%###################%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%##################%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%###############%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			,
    			"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%#***#%%%%%###%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%#********##*******#%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%#*********#**********%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%**********##*********#%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%#*****######*******#####%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%##################******#%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%#####***##########********#%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%####*###############********%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%###*##########%######******#%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%#########%######%#######*****#%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%######%@#####%@############%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%#####################******%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%###################*******#%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%##################********#%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%###############*******#%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%#*****#%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%#%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			,
    			"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%#***#%%%%%###%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%#********##*******#%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%#*********#**********%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%**********##*********#%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%#*****######*******#####%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%##################******#%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%#####***##########********#%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%####*###############********%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%###*##########%######******#%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%#########%######%#######*****#%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%######%@#####%@############%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%#####################******%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%###################*******#%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%##################********#%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%##**###############*******#%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%*********###*******#*****#%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%**********##*********#%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%*********#**********#%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%#******#%#*******#%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%#%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			,
    			"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%#***#%%%%%###%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%#********##*******#%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%#*********#**********%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%**********##*********#%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%#*****######*******#####%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%##################******#%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%#####***##########********#%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%####*###############********%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%###*##########%######******#%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%#########%######%#######*****#%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%#*****######%@#####%@############%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%#*******#####################******%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%#********###################*******#%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%********##################********#%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%#*****##**###############*******#%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%#%#*********###*******#*****#%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%**********##*********#%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%*********#**********#%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%#******#%#*******#%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%#%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			,
    			"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%#***#%%%%%###%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%#********##*******#%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%#*********#**********%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%**********##*********#%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%#*****##*****######*******#####%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%#********##################******#%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%********#####***##########********#%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%*******####*###############********%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%#******###*##########%######******#%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%#########%######%#######*****#%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%#*****######%@#####%@############%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%#*******#####################******%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%#********###################*******#%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%********##################********#%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%#*****##**###############*******#%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%#%#*********###*******#*****#%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%**********##*********#%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%*********#**********#%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%#******#%#*******#%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%#%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"
    			+"\t\t\t\t\t\t"+ "@@@@@@%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%@@@@@@                                                                                                                                                                           \r\n"};
    	for (int i = 0; i<loading.length;i++) {
    		Clearscreen();
    		System.out.println(BlackBG+Whitetxt);
    		System.out.println("\t\t\t\t\t\t"+"██╗      ██████╗  █████╗ ██████╗ ██╗███╗   ██╗ ██████╗                                                                                                                                                                                     \r\n"
    				+"\t\t\t\t\t\t"+ "██║     ██╔═══██╗██╔══██╗██╔══██╗██║████╗  ██║██╔════╝                                                                                                                                                                                     \r\n"
    				+"\t\t\t\t\t\t"+ "██║     ██║   ██║███████║██║  ██║██║██╔██╗ ██║██║  ███╗                                                                                                                                                                                    \r\n"
    				+"\t\t\t\t\t\t"+ "██║     ██║   ██║██╔══██║██║  ██║██║██║╚██╗██║██║   ██║                                                                                                                                                                                    \r\n"
    				+"\t\t\t\t\t\t"+ "███████╗╚██████╔╝██║  ██║██████╔╝██║██║ ╚████║╚██████╔╝██╗██╗██╗                                                                                                                                                                           \r\n"
    				+"\t\t\t\t\t\t"+ "╚══════╝ ╚═════╝ ╚═╝  ╚═╝╚═════╝ ╚═╝╚═╝  ╚═══╝ ╚═════╝ ╚═╝╚═╝╚═╝                                                                                                                                                                           \r\n"
    				+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                           ");
    		System.out.println(BlackBG+Yellowtxt);
    		System.out.println(loading[i]);
    		System.out.println(Reset);
    		Thread.sleep(800);	
	}
    Clearscreen();
	System.out.println();
	System.out.println(BlackBG+Whitetxt);
	System.out.println("\t\t\t\t\t\t"+"                                                                                                                                                                                                                                                                                                                                \r\n"
			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                       \r\n"
			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                       \r\n"
			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                       \r\n"
			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                       \r\n"
			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                       \r\n"
			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                       \r\n"
			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                       \r\n"
            +"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                       \r\n"
            +"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                       \r\n"
            +"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                       \r\n"
			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                       \r\n"
			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                       \r\n"
			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                       \r\n"
			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                       \r\n"
			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                          \r\n"
            +"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                          \r\n"
            +"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                          \r\n"
            +"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                          \r\n"
            +"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                        \r\n"  
            +"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                          \r\n"
			+"\t\t\t\t\t\t"+ "                                ░██╗░░░░░░░██╗███████╗██╗░░░░░░█████╗░░█████╗░███╗░░░███╗███████╗                                                                                                                                                                                      \r\n"
			+"\t\t\t\t\t\t"+ "░                                ██║░░██╗░░██║██╔════╝██║░░░░░██╔══██╗██╔══██╗████╗░████║██╔════╝                                                                                                                                                                                      \r\n"
			+"\t\t\t\t\t\t"+ "░                                ╚██╗████╗██╔╝█████╗░░██║░░░░░██║░░╚═╝██║░░██║██╔████╔██║█████╗░░                                                                                                                                                                                      \r\n"
			+"\t\t\t\t\t\t"+ "░░                                ████╔═████║░██╔══╝░░██║░░░░░██║░░██╗██║░░██║██║╚██╔╝██║██╔══╝░░                                                                                                                                                                                                                                                                                                                          \r\n"
			+"\t\t\t\t\t\t"+ "░                                ░╚██╔╝░╚██╔╝░███████╗███████╗╚█████╔╝╚█████╔╝██║░╚═╝░██║███████╗                                                                                                                                                                                      \r\n"
			+"\t\t\t\t\t\t"+ "░░░                                ╚═╝░░░╚═╝░░╚══════╝╚══════╝░╚════╝░░╚════╝░╚═╝░░░░░╚═╝╚══════                                                                                                                                                                                       \r\n"
			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                        \r\n"  
			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                        \r\n"  
			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                      \r\n"    
			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                       \r\n" 
			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                                                                                                                                                           \r\n"
			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                       \r\n"
			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                       \r\n"
			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                       \r\n"
			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                       \r\n"
            +"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                       \r\n"
            +"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                       \r\n"
            +"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                       \r\n"
            +"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                       \r\n"
            +"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                       \r\n"
            +"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                       \r\n"
            +"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                       \r\n"
			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                       \r\n"
			+"\t\t\t\t\t\t"+ "                                                                                                                                                                                                                                                                                             ");
			
	Thread.sleep(3000);

}
    


        public static double getUserInput1() throws InterruptedException {
            int value = 0;
            boolean validInput = false;
            
            while (!validInput) {
            	
            	String input = sc.nextLine();  // Read the entire line as a string
                
                if (input.isEmpty()) {  // Check if the input is empty
                    break; // Skip the rest of the loop and prompt again
                }
                
                try {
                    value = Integer.parseInt(input);  // Try to parse the input as a number
                    validInput = true;  // If successful, mark it as valid input
                } catch (NumberFormatException e) {
                }
            }
            
            return value;
        }
        public static double getUserInput() throws InterruptedException {
            double value = 0;
            boolean validInput = false;
            
            while (!validInput) {
                String input = sc.nextLine();  // Read the entire line as a string
                
                if (input.isEmpty()) {  // Check if the input is empty
             	   
                    break; // Skip the rest of the loop and prompt again
                }
                
                try {
                    value = Double.parseDouble(input);  // Try to parse the input as a number
                    validInput = true;  // If successful, mark it as valid input
                } catch (NumberFormatException e) {
                }
            }
            return value;
        
    }
    }
    

