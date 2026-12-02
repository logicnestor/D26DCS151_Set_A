package club.app;

import club.model.*;

public class Main {

    public static void main(String[] args) {

        Membership[] members = new Membership[4];

        members[0] = new BasicMembership("Asha", 3);
        members[1] = new BasicMembership("Ravi");
        members[2] = new PremiumMembership("Meera", 6);
        members[3] = new PremiumMembership("Karan", 12);

        for (Membership member : members) {
            System.out.println("Created: " + member.receipt());
        }

        try {
            BasicMembership tina = new BasicMembership("Tina", 0);
        }
        catch (InvalidDurationException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        Main desk = new Main();

        desk.handleFreeze(members, "Meera", 20);
        desk.handleFreeze(members, "Meera", 15);
        desk.handleFreeze(members, "Karan", 30);
        desk.handleFreeze(members, "Asha", 10);

        double total = 0;

        for (Membership member : members) {
            total += member.totalFee();
        }

        System.out.println("Memberships created: "
                + Membership.getCreated());

        System.out.printf(
            java.util.Locale.US,
            "Total fees: Rs. %.2f%n",
            total
        );
    }

    public void handleFreeze(
            Membership[] members, String name, int days) {

        for (Membership member : members) {

            if (member.getName().equals(name)) {

                // Check whether membership supports freezing
                if (member instanceof Freezable) {

                    Freezable f = (Freezable) member;

                    try {
                        f.freeze(days);

                        System.out.println(
                            name + ": frozen "
                            + f.getFrozenDays() + " day(s)"
                        );
                    }
                    catch (FreezeLimitException e) {

                        System.out.println(
                            name + ": " + e.getMessage()
                        );
                    }

                } else {

                    System.out.println(
                        name + ": freezing not available for "
                        + member.type()
                    );
                }

                break;
            }
        }
    }
}
