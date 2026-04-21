/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.osoba;

import domen.Osoba;
import java.util.ArrayList;
import java.util.List;
import operacije.ApstraktnaGenerickaOperacija;

/**
 *
 * @author mluki
 */
public class UcitajOsobeSO extends ApstraktnaGenerickaOperacija{
    private List<Osoba> listaOsoba = new ArrayList<>();

    @Override
    protected void preduslovi(Object param) throws Exception {

    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        String uslov = " JOIN mesto ON osoba.idMesto = mesto.idMesto";
        listaOsoba = broker.getAll(new Osoba(), uslov);
        System.out.println("lista osoba je: "+ listaOsoba);
    }

    public List<Osoba> getListaOsoba() {
        return listaOsoba;
    }

    public void setListaOsoba(List<Osoba> listaOsoba) {
        this.listaOsoba = listaOsoba;
    }
    
    
    
}
