package com.exception;

//Step 1: Create the custom exception class

@SuppressWarnings("serial")
class InsufficientSharesException extends Exception {
	public InsufficientSharesException(String message) {
		super(message);
	}
}

//Step 2: Create a class for the stock portfolio
public class Stock_market_demo_exception99 {
	private String stockName;
	private int sharesOwned;

	public Stock_market_demo_exception99(String stockName, int sharesOwned) {
		this.stockName = stockName;
		this.sharesOwned = sharesOwned;
	}

	//Method to sell shares
	public void sellShares(int sharesToSell) throws InsufficientSharesException {
		if (sharesToSell > sharesOwned) {
			throw new InsufficientSharesException("You don't have enough shares to sell. Shares owned: " + sharesOwned);
		} else {
			sharesOwned -= sharesToSell;
			System.out.println("Successfully sold " + sharesToSell + " shares of " + stockName);
			System.out.println("Remaining shares: " + sharesOwned);
		}
	}

	public static void main(String[] args) {
		Stock_market_demo_exception99 portfolio = new Stock_market_demo_exception99("ola electric", 50);

		try {
			portfolio.sellShares(20);  // Selling 20 shares, no exception
			
			portfolio.sellShares(30);
			//help  // Trying to sell 40 shares, exception will be thrown
			portfolio.sellShares(10);
		} catch (InsufficientSharesException e) {
			System.out.println("Caught an exception: " + e.getMessage());
		}
	}
}