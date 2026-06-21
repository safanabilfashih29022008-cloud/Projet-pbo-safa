/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.projectpembayaran;

/**
 *
 * @author user
 */
public class Transaksi {
    protected String id;
    protected double totalHutang;

    public Transaksi(String id, double hutang) {
        this.id = id;
        this.totalHutang = hutang;
    }
}
