class TripExpenses {

    public static void main(String input[]) {

        String travelerName = input[0];
        int fuelCost        = Integer.parseInt(input[1]);
        int hotelStay       = Integer.parseInt(input[2]);
        int foodMeals       = Integer.parseInt(input[3]);
        int tollCharges     = Integer.parseInt(input[4]);
        int entryTickets    = Integer.parseInt(input[5]);
        int localShopping   = Integer.parseInt(input[6]);
        int tripBudget      = Integer.parseInt(input[7]);

        int totalTripCost = fuelCost + hotelStay + foodMeals + tollCharges + entryTickets + localShopping;

        double percentageSpent = ((double) totalTripCost / tripBudget) * 100;

        System.out.println("Traveler Name          : " + travelerName);
        System.out.println("Fuel Cost              : " + fuelCost);
        System.out.println("Hotel Stay             : " + hotelStay);
        System.out.println("Food & Meals           : " + foodMeals);
        System.out.println("Toll Charges           : " + tollCharges);
        System.out.println("Entry Tickets          : " + entryTickets);
        System.out.println("Local Shopping         : " + localShopping);
        System.out.println("Total Trip Budget      : " + tripBudget);
        System.out.println("Total Trip Cost        : " + totalTripCost);
        System.out.println("Percentage Spent       : " + percentageSpent + " %");
    }
}
