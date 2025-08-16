package com.example;

import java.util.EmptyStackException;

public class EmployeeQueue {
    private Employee[] emp;
    private int rear;
    private int front;

    EmployeeQueue(int size){
        emp = new Employee[size];
        rear = -1;
        front = -1;
    }
    void enqueue(Employee e){
        if(rear == emp.length-1){
            System.out.println("Queue is full not join any employee");
            return;
        }
        if(front == -1 && rear == -1){
            front = 0;
            rear = 0;
            emp[rear]=e;
        }
        else{
            rear++;
            emp[rear]=e;
        }
    }
    Employee dequeue(){
        if(front == -1 && rear == -1||front==rear+1){
            System.out.println("Queue is empty");
            return null;
        }
        Employee e=emp[front];
        front++;
        return e;
    }
    Employee peek(){
        if(front == -1 && rear == -1){
            System.out.println("Queue is empty");
            return null;
        }
       return emp[front];

    }
    int size(){
        if(front == -1 || front>rear){
            return 0;
        }
        return rear-front+1;
    }
    void display(){
        if(front == -1 && rear == -1){
            System.out.println("Queue is empty");
            throw  new EmptyStackException();
        }
        for(int i=front; i<=rear; i++){
            emp[i].displayEmployee();
        }
    }
}
