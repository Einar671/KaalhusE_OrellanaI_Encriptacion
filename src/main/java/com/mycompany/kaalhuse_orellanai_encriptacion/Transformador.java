/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.kaalhuse_orellanai_encriptacion;

/**
 *
 * @author USUARIO
 */
public class Transformador<T,V,Z> {
    
    
    private AlgoritmoTransformacion<T,V,Z> algoritmo;
    
    public Transformador(AlgoritmoTransformacion<T,V,Z> algoritmo) {
        this.algoritmo = algoritmo;
    }
    
    public Z ejecutar(T dato, V clave){
        return algoritmo.encriptar(dato, clave);
    }
}
