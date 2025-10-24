/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.kaalhuse_orellanai_encriptacion;

import java.util.List;

/**
 *
 * @author USUARIO
 */
public class Inicio {

    public static void main(String[] args) {
        testBit();
    }
    
    
     public static void testBit(){
         Transformador<String,String,List<Integer>> encriptacionBits = new Transformador(new AlgoritmoPorBit());

         //datos entrada //
         String mensajeOriginal = "El israel es gay";
         String clave = "organo";
         //
         List<Integer> encriptado = encriptacionBits.ejecutar(mensajeOriginal, clave);

         //Salida encriptada
         System.out.println(encriptado);
         //


         
         

    }
}
