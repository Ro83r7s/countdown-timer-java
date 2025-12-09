import java.util.Scanner;
import java.util.Timer;
import java.util.TimerTask;

public class Main {
    public static void main(String[] args) {

        // Java COUNTDOWN TIMER PROGRAM

        //Importing timer
        //Importing scanner

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter # of seconds to countdown from: ");
        int response = scanner.nextInt();


        Timer timer = new Timer();
        //will use anonymous class
        TimerTask task = new TimerTask(){

            int count = response; //count will start with 5 and will decrement by 1

            @Override
            public void run(){

                System.out.println(count);
                count--;
                if(count < 0){
                    System.out.println("HAPPY NEW YEAR!");
                    timer.cancel();
                }
            }


        };
        timer.scheduleAtFixedRate(task, 0, 1000); //(task, delay, period)

    }
}
