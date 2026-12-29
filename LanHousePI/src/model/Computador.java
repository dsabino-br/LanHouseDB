/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Denis
 */
public class Computador {
    private int idComputador;
    private int numero;
    private String status; // LIVRE, OCUPADO, MANUTENCAO
    private Cliente clienteAtual;

    public Computador(int idComputador, int numero, String status) {
        this.idComputador = idComputador;
        this.numero = numero;
        this.status = status;
    }
    public Computador() {
    }

    public int getIdComputador() { return idComputador; }
    public void setIdComputador(int idComputador) { this.idComputador = idComputador; }
    public void setNumero(int numero) { this.numero = numero; }
    public void setStatus(String status) { this.status = status; }
    public void setClienteAtual(Cliente clienteAtual) { this.clienteAtual = clienteAtual; }
    public boolean associarCliente(Cliente cliente) {
        if (!"LIVRE".equalsIgnoreCase(this.status)) {
            return false;
        }
        this.clienteAtual = cliente;
        this.status = "OCUPADO";
        return true;
    }

    public void liberar() {
        this.clienteAtual = null;
        this.status = "LIVRE";
    }

    public int getNumero() { return numero; }
    public String getStatus() { return status; }
    public Cliente getClienteAtual() { return clienteAtual; }
}
