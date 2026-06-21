/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.projectpembayaran;

/**
 *
 * @author user
 */
public class Pelunasan extends Transaksi {
    protected double bayar;

    public Pelunasan(String id, double hutang, double bayar) {
        super(id, hutang);
        this.bayar = bayar;
    }
}
