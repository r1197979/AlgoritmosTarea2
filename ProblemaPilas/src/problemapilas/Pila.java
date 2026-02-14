/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package problemapilas;
/**
 *
 * @author robertapp
 */
public class Pila<T>{
    
    private T[] pila;    
    private int tope;

    public Pila(){
        pila = (T[])new Object[10];
        tope = -1;
    }
    
    public Pila(int cantidad){
        pila = (T[])new Object[cantidad];
        tope= -1;
    }
    
    public void push(T dato){
        if(pilaLlena()){
            System.out.println("Desbordamiento");
        }else{
            tope++;
            pila[tope]= dato;
        }
    }
    
    public T pop(){
        T dato = null;
        if(pilaVacia()){
            System.out.println("Subdesbordamiento");
        }else{
            dato= pila[tope];
            tope--;
        }
        return dato;
    }
    
    public boolean pilaLlena(){
        return tope==pila.length-1;
    }
    
    public boolean pilaVacia(){
        return tope==-1;
    }
    
    
    
    //punto 3
    public String invierteCadena(String c){
        Pila<Character> pila = new Pila();

        for(int i=0; i< c.length(); i++){
            pila.push(c.charAt(i));
        }
        
        String invertir = "";
        while(!pila.pilaVacia()){
            invertir= invertir+ pila.pop();
        }
        return invertir;
    }
    
    
    
    //punto 4
    public boolean revisarSintaxis(String cadena){
        
        Pila<Character> pila= new Pila<>();
        char caracter;
        
        for(int i=0; i<cadena.length(); i++){
            caracter= cadena.charAt(i);
            
            switch(caracter){

                //parentesis para abrir
                case '(': pila.push(caracter); break;
                case '{': pila.push(caracter); break;
                case '[': pila.push(caracter); break;

                //parentesis para cerrar
                case ')':
                    if(pila.pilaVacia() || pila.pop() != '(') return false;
                    break;
                case '}':
                    if(pila.pilaVacia() || pila.pop() != '{') return false;
                    break; 
                case ']':
                    if(pila.pilaVacia() || pila.pop() != '[') return false;
                    break;
            }
            
        }
        return pila.pilaVacia();
    }
    
    
    
    //punto 5
    public Pila<Integer> ordenarNumeros(int [] enteros){
        
        Pila<Integer> pila= new Pila<>();
        Pila<Integer> pilaOrdenamiento= new Pila<>();
        
        for(int i=0; i<enteros.length; i++){
            int num= enteros[i];
            
            while(!pila.pilaVacia()){
                int tope= pila.pop();
                
                if(tope> num){
                    pilaOrdenamiento.push(tope);
                }else{
                    pila.push(tope);
                    break;
                }
            }
            pila.push(num);
            
            while(!pilaOrdenamiento.pilaVacia()){
                pila.push(pilaOrdenamiento.pop());
            }
        }
        return pila; 
    }
}
