package com.wipro.bank.acc;
import java.lang.Math;
public class RDAccount extends Account{
	public RDAccount(int tenure,float principal) {
		super();
		this.tenure=tenure;
		this.principal=principal;
	}
	public float calculateAmountDeposited() {
		return principal*tenure*12;
	}
	public float calculateInterest() {
		float p=principal;
		float r=rateOfInterest/100;
		float n=4;
		float t=tenure;
		float maturityAmount=(float)(p * (Math.pow(1+r/n , n*t)-1));
		 float totalDeposited = calculateAmountDeposited();

		    return totalDeposited-maturityAmount;
	}
}
