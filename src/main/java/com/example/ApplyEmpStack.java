package com.example;
import java.util.Scanner;
public class ApplyEmpStack {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmployeeStack stack=new EmployeeStack(10);
        while(true){
            System.out.println("push");
            System.out.println("pop");
            System.out.println("peek");
            System.out.println("size");
            System.out.println("display");

            System.out.println("enter choice: ");
            int choice=sc.nextInt();
            sc.nextLine();

            if (choice==6)
                break;
            switch (choice){
                case 1:
                    System.out.println("enter employee details:");
                    System.out.println("enter id:");
                    int id=sc.nextInt();
                    sc.nextLine();
                    System.out.println("enter name:");
                    String name=sc.nextLine();
                    System.out.println("enter salary:");
                    double salary=sc.nextDouble();
                    sc.nextLine();
                    stack.push(new Employee(id,name,salary));
                    break;

                    case 2:
                        Employee toremove=stack.pop();
                        if(toremove!=null){
                            System.out.println("remove employee");
                            toremove.displayEmployee();
                        }
                        break;
                        case 3:
                            Employee toEmp=stack.peek();
                            if(toEmp!=null){
                                System.out.println("top employee");
                                toEmp.displayEmployee();
                            }

                            break;
                            case 4:
                                System.out.println("size item is: "+stack.size());
                                break;
                                case 5:
                                    stack.display();
                                    break;
                                    default:
                                        System.out.println("invalid choice");
                                        break;

            }
        }


    }
}
