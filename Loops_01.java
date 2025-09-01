public class Loops_01 {
    public static void main(String[] args) {
        //  While Loop
        int i = 1;
        while (i<=5){
            System.out.println(i);
            i++;
        }

        // 2. While Loop
        int i2 = 100;
        System.out.println("Natural Number are :  ");
        while (i2<=200){
            System.out.println(i2);
            i2++;
        }

        //  Do-While Loop
        int a = 23;
        do {
            System.out.println(a);
            a++;
        }while (a<=25);


        // 2. Do-While Loop
        int b = 100;
        do {
            System.out.println(b);
            b++;
        }while (b<100);

        // 3. Printing first n natural numbers
        int n = 1;
        do {
            System.out.println(n);
            n++;
        }while (n<51);


        // For-Loop
        for (i2=1; i2<=10 ; i2++){
            System.out.println(i2);
        }

        // 2. printing n odd number using For Loop
        int i3 ;
        for (i3=1 ; i3<=10 ; i3++){
            System.out.println(2*i3+1);
        }

        // 3. Decrement in For-Loop
        int i4 ;
        for (i4=5; i4>0 ; i4--){
            System.out.println(i4);
        }

        // 4. printing first 10 even number in reverse order
        int i5 ;
        for (i5=10; i5!=0; i5--){
            System.out.println(2*i5);
        }


         // * numbers from 1-10 using loop
        int i6 = 1;
        while (i6<=10){  // Using While-Loop
            System.out.println(i6);
            i6++;
        }

        int i7 = 1;
        do {         // Using Do-While Loop
            System.out.println(i7);
            i7++;
        }while (i7<11);

        int i8 ;
        for (i8=1 ; i8<=10 ; i8++){    // Using For Loop
            System.out.println(i8);
        }


        // ** Sum of numbers
        int a1 = 2;
        while (a1<=5){   // Using While Loop
            System.out.println(a1+1);
            a1++;
        }

        int b1 = 100;
        do {      //  Using Do-While Loop
            System.out.println(b1+100);
            b1++;
        }while (b1<110);

       int c1 ;
       for (c1=5 ; c1<=10 ; c1++){   // Using For-Loop
           System.out.println(c1+2);
       }


       //***Multiplication table
        int i9 = 1;
        System.out.println("Table of 2 : ");
       while (i9<=10){     // Using While Loop
           System.out.println(i9*2);
           i9++;
       }

       int a2 = 1 ;
       do {      // Using Do-While Loop
           System.out.println(a2*10);
           a2++;
       }while (a2<11);

       int b2 ;
       for (b2=1 ; b2<=10 ; b2++){   // Using For Loop
           System.out.println(b2*15);
       }





    }
}
