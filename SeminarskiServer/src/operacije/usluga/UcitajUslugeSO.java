/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.usluga;

import domen.Usluga;
import java.util.List;
import operacije.ApstraktnaGenerickaOperacija;

/**
 *
 * @author mluki
 */
public class UcitajUslugeSO extends ApstraktnaGenerickaOperacija{
    private List<Usluga> listaUsluga;
    @Override
    protected void preduslovi(Object param) throws Exception {
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        listaUsluga = broker.getAll(new Usluga(), null);
    }

    public List<Usluga> getListaUsluga() {
        return listaUsluga;
    }

    public void setListaUsluga(List<Usluga> listaUsluga) {
        this.listaUsluga = listaUsluga;
    }
    
}
