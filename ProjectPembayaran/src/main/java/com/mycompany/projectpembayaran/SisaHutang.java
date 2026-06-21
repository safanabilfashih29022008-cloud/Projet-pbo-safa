/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.projectpembayaran;

/**
 *
 * @author user
 */
public class SisaHutang extends Pelunasan {
    public SisaHutang(String id, double hutang, double bayar) {
        super(id, hutang, bayar);
    }

    public double hitungSisa() {
        return totalHutang - bayar;
    }
}
