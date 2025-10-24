/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.kaalhuse_orellanai_encriptacion;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author USUARIO
 */
public class AlgoritmoPorBit implements AlgoritmoTransformacion<String, String, List<Integer>> {
    @Override
    public List<Integer> encriptar(String mensaje, String clave) {

        List<Integer> asciiMensaje = new ArrayList<>();
        List<Integer> asciiClave = new ArrayList<>();
        List<String> binarioMensaje = new ArrayList<>();
        List<String> binarioClave = new ArrayList<>();

        System.out.println("1.- Datos entrada");
        System.out.println("Texto Original: " + mensaje);
        System.out.println("Llave: " + clave);

        List<Character> claveExt = new ArrayList<>();
        for (int i = 0; i < mensaje.length(); i++) {
            char caracterClave = clave.charAt(i % clave.length());
            claveExt.add(caracterClave);
        }

        for (int i = 0; i < mensaje.length(); i++) {
            char elementoMensaje = mensaje.charAt(i);
            int codigoMensaje = (int) elementoMensaje;

            char charClave = claveExt.get(i);
            int codigoClave = (int) charClave;

            asciiMensaje.add(codigoMensaje);
            asciiClave.add(codigoClave);

            String binarioMsg = String.format("%8s", Integer.toBinaryString(codigoMensaje)).replace(' ', '0');
            String binarioClv = String.format("%8s", Integer.toBinaryString(codigoClave)).replace(' ', '0');

            binarioMensaje.add(binarioMsg);
            binarioClave.add(binarioClv);
        }

        System.out.println("\n2.- Proceso: ");

        System.out.println("Caracter \tAscii \tBinario");
        System.out.println("------------------------------------");
        for (int i = 0; i < mensaje.length(); i++) {
            System.out.println(
                    mensaje.charAt(i) + "\t\t" +
                            asciiMensaje.get(i) + "\t\t" +
                            binarioMensaje.get(i)
            );
        }

        System.out.println("\n--- Tabla de la Clave Extendida ---");
        System.out.println("Caracter \tAscii \tBinario");
        System.out.println("------------------------------------");
        for (int i = 0; i < claveExt.size(); i++) {
            System.out.println(
                    claveExt.get(i) + "\t\t" +
                            asciiClave.get(i) + "\t\t" +
                            binarioClave.get(i)
            );
        }

        List<String> binarioResultado = new ArrayList<>();
        List<Integer> asciiResultado = new ArrayList<>();

        for (int i = 0; i < binarioMensaje.size(); i++) {
            String binMsg = binarioMensaje.get(i);
            String binClv = binarioClave.get(i);
            String ResultBinario = "";

            for (int j = 0; j < binMsg.length(); j++) {
                if (binMsg.charAt(j) == binClv.charAt(j)) {
                    ResultBinario += '0';
                } else {
                    ResultBinario += '1';
                }
            }

            binarioResultado.add(ResultBinario);

            int asciiRes = Integer.parseInt(ResultBinario, 2);
            asciiResultado.add(asciiRes);
        }

        System.out.println("Resultado Binario \tResultado Ascii");
        System.out.println("---------------------------------------");
        for (int i = 0; i < binarioResultado.size(); i++) {
            System.out.println(
                    binarioResultado.get(i) + "\t\t" +
                            asciiResultado.get(i)
            );
        }

        System.out.println("\n3.- Salida");

        return asciiResultado;
    }

}