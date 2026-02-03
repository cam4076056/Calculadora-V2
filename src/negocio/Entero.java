/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package negocio;

/**
 * Clase Entero
 * 
 * Representa una especialización de la clase Matematicas1
 * para trabajar con operaciones utilizando valores enteros.
 * 
 * Hereda atributos y métodos de la clase Matematicas1 y
 * convierte los valores numéricos a tipo int.
 * 
 * @author Christian Mendez
 */
public class Entero extends Matematicas1 {

    /**
     * Primer número entero.
     */
    private int n1;

    /**
     * Segundo número entero.
     */
    private int n2;

    /**
     * Resultado de las operaciones en formato entero.
     */
    private int r;

    /**
     * Constructor vacío.
     * Inicializa el objeto sin valores asignados.
     */
    public Entero(){
        
    }

    /**
     * Obtiene el primer número entero.
     * Convierte el valor heredado de la clase Matematicas1 a int.
     * 
     * @return n1
     */
    public int getN1(){
        n1 = (int) super.getNumero1();
        return n1;
    }

    /**
     * Obtiene el segundo número entero.
     * Convierte el valor heredado de la clase Matematicas1 a int.
     * 
     * @return n2
     */
    public int getN2(){
        n2 = (int) super.getNumero2();
        return n2;
    }

    /**
     * Obtiene el resultado entero.
     * Convierte el resultado heredado de la clase Matematicas1 a int.
     * 
     * @return r
     */
    public int getR(){
        r = (int) super.getResultado();
        return r;
    }

    /**
     * Asigna el valor del primer número entero.
     * 
     * @param numeroa Valor entero a asignar
     */
    public void setN1(int numeroa){
        this.n1 = numeroa;
    }

    /**
     * Asigna el valor del segundo número entero.
     * 
     * @param numerob Valor entero a asignar
     */
    public void setN2(int numerob){
        this.n2 = numerob;
    }

    /**
     * Asigna el valor del resultado entero.
     * 
     * @param result Resultado entero
     */
    public void setR(int result){
        this.r = result;
    }

    /**
     * Realiza la suma de dos números enteros.
     * 
     * @return Resultado de n1 + n2
     */
    public int sumaEntero(){
        return n1 + n2;
    }

    /**
     * Realiza la resta de dos números enteros.
     * 
     * @return Resultado de n1 - n2
     */
    public int restaEntero(){
        return n1 - n2;
    }

    /**
     * Realiza la multiplicación de dos números enteros.
     * 
     * @return Resultado de n1 * n2
     */
    public int productoEntero(){
        return n1 * n2;
    }

    /**
     * Realiza la división de dos números enteros.
     * 
     * @return Resultado de n1 / n2
     */
    public int divisionEntero(){
        return n1 / n2;
    }
}