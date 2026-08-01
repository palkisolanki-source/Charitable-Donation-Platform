import java.util.*;

class Campaign {
    String title;
    double goal;
    String category;

    Campaign(String title, double goal, String category) {
        this.title = title;
        this.goal = goal;
        this.category = category;
    }

    public String toString() {
        return title + " | Goal: " + goal + " | Category: " + category;
    }
}

class Donation {
    static int count = 100;
    String donationID;
    String donorName;
    double amount;
    String campaignTitle;

    Donation(String donorName, double amount, String campaignTitle) {
        this.donorName = donorName;
        this.amount = amount;
        this.campaignTitle = campaignTitle;
        this.donationID = "D" + (++count);
    }

    public String toString() {
        return donationID + " | " + donorName + " donated " + amount + " to " + campaignTitle;
    }
}

public class charitable {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Campaign> campaignList = new ArrayList<>();
        ArrayList<Donation> donationList = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n========= CHARITABLE DONATION PLATFORM =========");
            System.out.println("1. Donor");
            System.out.println("2. NGO");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1: // Donor
                    System.out.println("\n----- DONOR MODULE -----");
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    if (campaignList.isEmpty()) {
                        System.out.println("No campaigns available");
                    } else {
                        System.out.println("\nAvailable Campaigns:");
                        for (int i = 0; i < campaignList.size(); i++) {
                            System.out.println((i + 1) + ". " + campaignList.get(i));
                        }

                        System.out.print("Select Campaign Number: ");
                        int c = sc.nextInt();
                        sc.nextLine();

                        if (c > 0 && c <= campaignList.size()) {
                            Campaign selected = campaignList.get(c - 1);

                            System.out.print("Enter Donation Amount: ");
                            double amount = sc.nextDouble();
                            sc.nextLine();

                            System.out.print("Do you want to donate? (Y/N): ");
                            char opt = sc.next().charAt(0);

                            if (opt == 'Y' || opt == 'y') {
                                Donation d = new Donation(name, amount, selected.title);
                                donationList.add(d);

                                System.out.println("\n✓ Donation Successful!");
                                System.out.println("Donation ID: " + d.donationID);
                                System.out.println("Thank You for your contribution!");
                            } else {
                                System.out.println("Donation Cancelled");
                            }
                        } else {
                            System.out.println("Invalid Campaign Selection");
                        }
                    }
                    break;

                case 2: // NGO
                    System.out.println("\n----- NGO MODULE -----");
                    System.out.print("Enter NGO Name: ");
                    String ngoName = sc.nextLine();

                    System.out.print("Enter Campaign Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Goal Amount: ");
                    double goal = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Enter Category: ");
                    String category = sc.nextLine();

                    Campaign newCamp = new Campaign(title, goal, category);
                    campaignList.add(newCamp);

                    System.out.println("\nCampaign Created Successfully!");

                    if (!donationList.isEmpty()) {
                        System.out.println("\nDonations Received:");
                        for (Donation d : donationList) {
                            System.out.println(d);
                        }
                    } else {
                        System.out.println("No donations yet");
                    }
                    break;

                case 3:
                    System.out.println("\nThank You for using Charitable Donation Platform");
                    break;

                default:
                    System.out.println("Invalid Choice! Please try again");
            }

        } while (choice != 3);

        sc.close();
    }
}