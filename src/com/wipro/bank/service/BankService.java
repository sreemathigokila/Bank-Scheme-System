package com.wipro.bank.service;

import com.wipro.bank.exception.BankValidationException;
import com.wipro.bank.acc.RDAccount;
public class BankService {
	public boolean validateData(float principal,int tenure,int age,String gender) {
		try {
			if(principal >=500 && (tenure ==5 || tenure ==10) && (gender.equals("Male")||gender.equals("Female"))&& (age>=1 && age<=100) ){
				return true;
			}else {
			  throw new BankValidationException();	
			}
		}catch(BankValidationException e) {
			System.out.println(e);
			e.printStackTrace();
		}
		return false;
	}
	public void calculate(float principal,int tenure,int age,String gender) {
		if(validateData(principal,tenure,age,gender)) {
			RDAccount rd=new RDAccount(tenure,principal);
			rd.setInterest(age, gender);
			System.out.println("Rate of Interest:"+rd.rateOfInterest);
			System.out.println("Interest:"+rd.calculateInterest());
			System.out.println("Amount Deposited:"+rd.calculateAmountDeposited());
			System.out.println("Maturity amount:"+rd.calculateMaturityAmount(rd.calculateAmountDeposited(),rd.calculateInterest()));
		}
	}
}
