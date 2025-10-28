package br.backend;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface ICalculadora extends Remote {


    public double getValorA() throws RemoteException;

    public double getValorB() throws RemoteException;

    public void setValorA(double valorA) throws RemoteException;

    public void setValorB(double valorB) throws RemoteException;

    Double somar() throws RemoteException;

    Double subtrair() throws RemoteException;

    Double multiplicar() throws RemoteException;

    Double dividir() throws RemoteException;

}
