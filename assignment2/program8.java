package assignment2;

public class program8 {

	public static void main(String[] args) {
	
		interface CreditCardInterface {
		    void viewCreditAmount();
		    void useCard(double amount);
		    void payCredit(double amount);
		    void increaseLimit(double amount);
		}


		class SilverCardCustomer implements CreditCardInterface {
		    protected String name;
		    protected String cardNumber;
		    protected double creditAmount;
		    protected double creditLimit;

		    public SilverCardCustomer(String name, String cardNumber) {
		        this.name = name;
		        this.cardNumber = cardNumber;
		        this.creditAmount = 0;
		        this.creditLimit = 50000;
		    }

		    @Override
		    public void viewCreditAmount() {
		        System.out.println(name + "'s Credit Details:");
		        System.out.println("Card Number: " + cardNumber);
		        System.out.println("Current Credit Amount: " + creditAmount);
		        System.out.println("Credit Limit: " + creditLimit);
		    }

		    @Override
		    public void useCard(double amount) {
		        if (creditAmount + amount <= creditLimit) {
		            creditAmount += amount;
		            System.out.println("Transaction successful for " + name + ". New credit amount: " + creditAmount);
		        } else {
		            System.out.println("Transaction failed for " + name + ". Exceeds credit limit.");
		        }
		    }

		    @Override
		    public void payCredit(double amount) {
		        if (creditAmount - amount >= 0) {
		            creditAmount -= amount;
		            System.out.println("Payment successful for " + name + ". New credit amount: " + creditAmount);
		        } else {
		            System.out.println("Payment failed for " + name + ". Cannot pay more than owed.");
		        }
		    }

		    @Override
		    public void increaseLimit(double amount) {
		        System.out.println("Silver card customers cannot increase their credit limit.");
		    }
		}

		
		class GoldCardCustomer extends SilverCardCustomer {
		    private int limitIncreaseCount;

		    public GoldCardCustomer(String name, String cardNumber) {
		        super(name, cardNumber);
		        this.creditLimit = 100000; 
		        this.limitIncreaseCount = 0;
		    }

		    @Override
		    public void increaseLimit(double amount) {
		        if (limitIncreaseCount < 3) {
		            if (amount <= 5000 && amount > 0) {
		                creditLimit += amount;
		                limitIncreaseCount++;
		                System.out.println("Credit limit increased for " + name + " by " + amount + ". New limit: " + creditLimit);
		            } else {
		                System.out.println("Failed to increase limit for " + name + ". Amount must be positive and not more than 5000.");
		            }
		        } else {
		            System.out.println("Failed to increase limit for " + name + ". Maximum limit increases reached (3 times).");
		        }
		    }
		}

		
		    
		        SilverCardCustomer silverCustomer = new SilverCardCustomer("Alice", "1234567890123456");
		        silverCustomer.viewCreditAmount();
		        silverCustomer.useCard(20000);
		        silverCustomer.viewCreditAmount();
		        silverCustomer.payCredit(5000);
		        silverCustomer.viewCreditAmount();
		        silverCustomer.increaseLimit(1000); 

		        System.out.println("\n-----------------------------------\n");

		        GoldCardCustomer goldCustomer 
		        goldCustomer.viewCreditAmount();
		        goldCustomer.useCard(70000);
		        goldCustomer.viewCreditAmount();
		        goldCustomer.payCredit(10000);
		        goldCustomer.viewCreditAmount();
		        goldCustomer.increaseLimit(4000); 
		        goldCustomer.increaseLimit(3000); 
		        goldCustomer.increaseLimit(6000);
		        goldCustomer.increaseLimit(2000); 
		        goldCustomer.increaseLimit(1000); 
		        goldCustomer.viewCreditAmount();
		    }
		

	}


