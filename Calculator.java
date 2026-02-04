public class Calculator {
      public int add(int a, int b){
	  return a+b;
	}
	  public int multiply(int a, int b){
	  return a*b;
	}
	
	  public int square(int n){
	  return n*n;
	}

    
	public static void main(String[]args){
	 Calculator myCalc= new Calculator();
	
// 1. solving (3*4+5*7)^2
   int prod1=myCalc.multiply(3,4);
   int prod2=myCalc.multiply(5,7);
   int combinedSum=myCalc.add(prod1, prod2);
   int result1=myCalc.square(combinedSum);
   
   System.out.println("Expression 1 Result " +  result1);
  
//2. solving (4+7)^2+(8+3)^2
   int sumA= myCalc.add(4,7);
   int sumB= myCalc.add(8,3);
   int squaredA= myCalc.square(sumA);
   int squaredB= myCalc.square(sumB);
   int result2= myCalc.add(squaredA, squaredB);
   
    System.out.println("Expression 2 Result:  " + result2);
	}
}
