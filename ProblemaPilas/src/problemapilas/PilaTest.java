/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package problemapilas;

/**
 *
 * @author robertapp
 */
public class PilaTest {
    public static void main(String[] args){
        
        //problema 2
        Pila<String> pila = new Pila<>(3);
        System.out.println("Pila vacia? "+pila.pilaVacia());
        pila.push("rojo");
        pila.push("verde");
        pila.push("cafe");
        pila.push("morado"); //debe marcar desbordamiento
        
        System.out.println("Pila llena? "+ pila.pilaLlena());
        System.out.println(pila.pop());
        System.out.println(pila.pop());
        System.out.println(pila.pop());
        System.out.println(pila.pop()); //debe marcar subdesbordamiento
        
        System.out.println("Pila llena? "+ pila.pilaLlena());
        System.out.println("Pila vacia? "+ pila.pilaVacia());
        
        //problema 3
        String cadena = pila.invierteCadena("Tormenta");
        System.out.println(cadena);
        
        //problema 4
        String prueba1= "({[]})";
        String prueba2= "()[[]}";
        System.out.println(prueba1+ " verdadero o falso? "+ pila.revisarSintaxis(prueba1));
        System.out.println(prueba2+ " verdadero o falso? "+ pila.revisarSintaxis(prueba2));

        //problema 5
        int[] enteros= {77,206,14,1,21,15};
        Pila<Integer> numerosOrdenados= new Pila<>();
        numerosOrdenados= numerosOrdenados.ordenarNumeros(enteros);

        while(!numerosOrdenados.pilaVacia()){
            System.out.println(numerosOrdenados.pop());
        }
    }
}
