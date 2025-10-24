/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.kaalhuse_orellanai_encriptacion;

/**
 *
 * @author USUARIO
 */
public interface AlgoritmoTransformacion<T,V,Z> {
    
    Z encriptar(T mensaje,V clave);
}
