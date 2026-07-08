import java.util.*;
public class Calculator{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        String op = sc.next();
        int b = sc.nextInt();

        if(op .equals("+")){
            int p = a+b;
            System.out.println(p);
        }
        else if(op.equals("-")){
            int q = a-b;
            System.out.println(q);

        }
       else if(op.equals("*")){
            int r = a*b;
            System.out.println(r);

        }
       
        else if(op.equals("%")){
        int t = a%b;
        System.out.println(t);
        }
 else if(op.equals("/")){
    if(b==0){
        System.out.println("cannot divide by zero");
    }else{
            
            System.out.println(a/b);
        }

    }
    else{
        System.out.println("Invalid Operator");
    }
}
}

