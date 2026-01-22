package com.demo.CalculatorMgmt;

import java.util.Scanner;

import com.demo.exceptionHandling.WrongOperatorException;
import com.demo.study.Calculator;

public class MainCalculations {
	


	public static void main(String[] args) throws WrongOperatorException {
		Scanner sc=new Scanner(System.in);
		
		try {
			System.out.println("Enter the first number:");
			int num1=sc.nextInt();
			
			System.out.println("Enter the second number:");
			int num2=sc.nextInt();
			
			System.out.println("Enter the operator(+,-,*,/,%):");
			String op=sc.next();
			
			int result=Calculator.calculate(num1,num2,op);
			System.out.println("Result :" +result);
		}
		catch(ArithmeticException e) {
			System.out.println(" Arithmetic Error :" +e.getMessage());
		}
		
		catch(Exception e) {
			System.out.println(" Unexpected Error :" +e.getMessage());
		}
		finally {
			sc.close();
		}
		

	}

}
