/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package negocio;

/**
 *
 * @author Christian Mendez
 */
public class Matematicas1 {
    
    private double numero1;
    private double numero2;
    private double resultado;
    /**
     * Constructor vacio
     */
    public Matematicas1() {

    }
    /**
     * 
     * @param n1 operando 1
     * @param n2 operando 2
     */
    public Matematicas1(double n1, double n2) {
        this.numero1 = n1;
        this.numero2 = n2;
    }

    public double getNumero1() {
        return this.numero1;
    }

    public double getNumero2() {
        return this.numero2;
    }

    public double getResultado() {
        return this.resultado;
    }

    public void setNumero1(double n1) {
        this.numero1 = n1;
    }

    public void setNumero2(double n2) {
        this.numero2 = n2;
    }

    public void setResultado(double r) {
        this.resultado = r;
    }
    /**
     * 
     * @return suma de los dos números
     */
    public double suma() {
        return numero1+numero2;
    }
    /**
     * 
     * @return resta de los dos números
     */
    public double resta() {
        return numero1-numero2;
    }
    /**
     * 
     * @return producto de los dos numeros
     */
    public double producto() {
        return numero1*numero2;
    }
    public double division(){
        return(this.numero1/this.numero2);
    }
    @Override
    public String toString(){
        return this.resultado+"";
    }
}
