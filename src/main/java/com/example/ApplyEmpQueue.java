package com.example;
import java.util.Scanner;
public class ApplyEmpQueue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmployeeQueue queue=new EmployeeQueue(10);
        while(true){
            System.out.println("1.enqueue");
            System.out.println("2.dequeue");
            System.out.println("3.peek");
            System.out.println("4.size");
            System.out.println("5.display");
            System.out.println("6.exit");
            System.out.println("enter choice: ");
            int choice=sc.nextInt();

            if(choice==6)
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
                    queue.enqueue(new Employee(id,name,salary));
                    break;
                    case 2:
                        Employee toremove=queue.dequeue();
                        if(toremove!=null) {
                            System.out.println("remove employee details:");
                            toremove.displayEmployee();
                        }
                            break;
                         case 3:
                             Employee topeek=queue.peek();
                             if(topeek!=null) {
                                 System.out.println("peek employee details:");
                                 topeek.displayEmployee();
                             }
                             break;
                             case 4:
                                 System.out.println("size of queue: "+queue.size());
                                 break;
                                 case 5:
                                     queue.display();
                                     break;
                        }
            }
        }
    }


