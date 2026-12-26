class YearlySavings {

    public static void main(String input[]) {

        String accountHolder  = input[0];
        int bankDeposit       = Integer.parseInt(input[1]);
        int mutualFunds       = Integer.parseInt(input[2]);
        int goldSavings       = Integer.parseInt(input[3]);
        int emergencyFund     = Integer.parseInt(input[4]);
        int fixedDeposit      = Integer.parseInt(input[5]);
        int pfContribution    = Integer.parseInt(input[6]);
        int annualIncome      = Integer.parseInt(input[7]);

        int totalSavings = bankDeposit + mutualFunds + goldSavings + emergencyFund + fixedDeposit + pfContribution;

        double savingsPercentage = ((double) totalSavings / annualIncome) * 100;

        System.out.println("Account Holder         : " + accountHolder);
        System.out.println("Bank Deposit           : " + bankDeposit);
        System.out.println("Mutual Funds           : " + mutualFunds);
        System.out.println("Gold Savings           : " + goldSavings);
        System.out.println("Emergency Fund         : " + emergencyFund);
        System.out.println("Fixed Deposit          : " + fixedDeposit);
        System.out.println("PF Contribution        : " + pfContribution);
        System.out.println("Annual Income          : " + annualIncome);
        System.out.println("Total Yearly Savings   : " + totalSavings);
        System.out.println("Savings Percentage     : " + savingsPercentage + " %");
    }
}
