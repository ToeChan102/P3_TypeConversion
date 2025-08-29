//public class TypeConversion{
    /*
     * File: TypeConversion.java
     * Description: Demo of data type conversion
     */
//package DataTypeConversion;

    public class TypeConversion {
        public static void main(String[] args) {

            int intNumberOne = 5;
            int intNumberTwo = 12;
            int intNumberThree = 10;
            float fltResult = 0.00f;
            double dblResult = 0.0;


            fltResult = intNumberTwo / intNumberOne;
            System.out.println("Result of my float math is " + fltResult);

            //Explicit conversion - now I use casting to cast the int to a float and my results are now as expected
            fltResult = (float)intNumberTwo / intNumberOne;
            System.out.println("Result of my float math is " + fltResult);

            // Implicit conversion from int to double
            System.out.println("My variable numInt: " + intNumberThree); // Output: numInt: 10
            dblResult = intNumberThree;
            System.out.println("My variable numDouble: " + dblResult); // Output: numDouble: 10.0

        }
    }
