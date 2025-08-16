package com.example;

import java.util.EmptyStackException;

public class EmployeeStack {
        private int top;
        private Employee[] emp;

        public EmployeeStack(int size){
            emp=new Employee[size];
            top=-1;
        }
        void push(Employee e){
            if(top==emp.length-1){
                System.out.println("Overflow cannot add more employees");
                return;
            }
            top=top+1;
            emp[top]=e;


        }
        Employee pop(){
            Employee x;
            if(top==-1){
                System.out.println("Underflow cannot pop employees");
                return null;
            }
            x=emp[top];
            top=top-1;
            return x;
        }
    Employee peek(){
        if(top==-1){
            System.out.println("Underflow cannot pop employees");
            return null;
        }
        return emp[top];
    }
    public int size(){
        return top+1;
    }
    void  display(){
            if(top==-1){
                System.out.println("Underflow cannot display employees");
                throw  new EmptyStackException();
            }
        for(int i=top;i>=0;i--){
            emp[i].displayEmployee();
        }
    }
}
