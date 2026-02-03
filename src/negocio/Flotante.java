/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package negocio;

/**
 * Clase Flotante
 * 
 * Representa una especialización de la clase Matematicas1
 * para trabajar con números de tipo flotante (float).
 * 
 * Esta clase se encarga únicamente de la conversión de datos
 * y de realizar operaciones básicas con valores flotantes,
 * mientras que la clase Matematicas1 gestiona la lógica general.
 * 
 * @author Christian Mendez
 */
public class Flotante extends Matematicas1 {

    /**
     * Primer número flotante.
     */
    private float a;

    /**
     * Segundo número flotante.
     */
    private float b;

    /**
     * Resultado de las operaciones en formato flotante.
     */
    private float r;

    /**
     * Constructor vacío.
     * Se utiliza para inicializar el objeto sin valores asignados.
     * 
     * Se convertirá el dato solamente, ya que Matematicas se encarga
     * de las operaciones.
     */
    public Flotante(){
        
    }

    /**
     * Obtiene el primer número flotante.
     * Convierte el valor heredado desde Matematicas1 a float.
     * 
     * @return a
     */
    public float getA(){
        a = (float) super.getNumero1();
        return a;
    }

    /**
     * Obtiene el segundo número flotante.
     * Convierte el valor heredado desde Matematicas1 a float.
     * 
     * @return b
     */
    public float getB(){
        b = (float) super.getNumero2();
        return b;
    }

    /**
     * Obtiene el resultado flotante.
     * Convierte el resultado heredado desde Matematicas1 a float.
     * 
     * @return r
     */
    public float getR(){
        this.r = (float) super.getResultado();
        return this.r;
    }

    /**
     * Asigna el valor del primer número flotante.
     * 
     * @param numeroa Valor flotante a asignar
     */
    public void setA(float numeroa){
        this.a = numeroa;
    }

    /**
     * Asigna el valor del segundo número flotante.
     * 
     * @param numerob Valor flotante a asignar
     */
    public void setB(float numerob){
        this.b = numerob;
    }

    /**
     * Asigna el valor del resultado flotante.
     * 
     * @param result Resultado flotante
     */
    public void setR(float result){
        this.r = result;
    }

    /**
     * Realiza la suma de dos números flotantes.
     * 
     * @return Resultado de a + b
     */
    public float sumaFlotante(){
        return a + b;
    }

    /**
     * Realiza la resta de dos números flotantes.
     * 
     * @return Resultado de a - b
     */
    public float restaFlotante(){
        return a - b;
    }

    /**
     * Realiza la multiplicación de dos números flotantes.
     * 
     * @return Resultado de a * b
     */
    public float productoFlotante(){
        return a * b;
    }

    /**
     * Realiza la división de dos números flotantes.
     * 
     * @return Resultado de a / b
     */
    public float divisionFlotante(){
        return a / b;
    }
}
