/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Structures;

/**
 *
 * @author aguil
 * @param <T>
 */
public class Queue <T> {
    private int front;
    private int rear;
    private T[] queue;
   
    public Queue(int size){
        if(size >= 2){
            this.queue = (T[]) new Object[size];
            this.front = -1;
            this.rear = -1;
        }else{
            System.out.println("Error: La cola no puede ser creada");
        }
    }
    
    public boolean isEmpty(){
        return front == -1 && rear == -1;
    }
    
    public boolean isFull(){
        return (front == 0 && rear == queue.length - 1) || rear == front - 1;
    }
    
    public int size(){
        if(isEmpty()){
           return 0; 
        }else if(front > rear){ // Cola circular
            return queue.length - (front - rear - 1);
        }
        return rear - front + 1; // Cola simple
    }
    
    public boolean insert(T value){
        if(!isFull()){
            if(isEmpty()){ // Caso 1: primer elemento en cola
                this.front = 0;
                this.rear = 0;
            }else if(rear == queue.length - 1 && front > 0){ // Caso 2: la cola pasa de simple a circular
                this.rear = 0;
            }else{ // Caso 3: la cola no cambia de estado y se mantiene como esta
                this.rear++;
            }
            // Insertar elemento en posicion correspondiente
            queue[rear] = value;
            return true;
        }else{
            System.out.println("Error: La cola esta llena");
            return false;
        }
    }
    
    public T delete(){
        T deletedValue = null;
        if(!isEmpty()){
            deletedValue = queue[front];
            if(front == rear){ // Caso 1: la cola solo tiene un elemento
                front = -1;
                rear = -1;
            }else if(front == queue.length - 1){ // Caso 2: la cola pasa de circular a simple
                front = 0;
            }else{ // Caso 3: La cola no cambia de estado y se mantiene como esta
                front++;
            }
        }else{
            System.out.println("Error: La cola esta vacia");
        }
        return deletedValue;
    }
    
    public T getFront(){
        if(!isEmpty()){
            return queue[front];
        }
        return null;
    }
    
    public T getRear(){
        if(!isEmpty()){
            return queue[rear];
        }
        return null;
    }
}
