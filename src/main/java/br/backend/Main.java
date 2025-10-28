package br.backend;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        try{

            Registry registro = LocateRegistry.createRegistry(1099);
            Calculadora calc = new Calculadora();
            ICalculadora stub = (ICalculadora) UnicastRemoteObject.exportObject(calc, 0);
            registro.bind("calculadora", stub);
            System.out.println("Servidor rodando no portal");

        } catch (Exception e){
            System.out.println("Erro: " + e.getMessage());
        }



    }
}