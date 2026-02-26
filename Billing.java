import java.util.Scanner;

// Class to represent a Call
class Call {
    int duration;          // in minutes
    int hour;              // hour of call (0–23)
    boolean otherNetwork;  // true if call is to another network

    Call(int duration, int hour, boolean otherNetwork) {
        this.duration = duration;
        this.hour = hour;
        this.otherNetwork = otherNetwork;
    }
}

// Class to handle billing
class BillingSystem {

    double calculateCharge(Call call) {
        double rate;
        double total;

        // Rule 3: Other networks
        if (call.otherNetwork) {
            rate = 5.0;
        }
        // Rule 1: 6am – 6pm
        else if (call.hour >= 6 && call.hour < 18) {
            rate = 4.0;
        }
        // Rule 2: 6pm – 6am
        else {
            rate = 3.0;
        }

        total = rate * call.duration;

        // Rule 4: VAT if duration > 2 minutes
        if (call.duration > 2) {
            total += total * 0.16;
        }

        return total;
    }
}

// Main class
public class Billing {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter call duration (minutes): ");
        int duration = input.nextInt();

        System.out.print("Enter call hour (0–23): ");
        int hour = input.nextInt();

        System.out.print("Is it another network? (true/false): ");
        boolean otherNetwork = input.nextBoolean();

        Call call = new Call(duration, hour, otherNetwork);
        BillingSystem billing = new BillingSystem();

        double charge = billing.calculateCharge(call);

        System.out.println("Total call charge: Ksh " + charge);

        input.close();
    }
}
