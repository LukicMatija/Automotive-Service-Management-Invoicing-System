/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.osoba;

import domen.Osoba;
import operacije.ApstraktnaGenerickaOperacija;

/**
 *
 * @author mluki
 */
public class ObrisiOsobuSO extends ApstraktnaGenerickaOperacija {

    @Override
    protected void preduslovi(Object param) throws Exception {
        if(param==null || !(param instanceof Osoba)) {
            throw new Exception("Sistem ne može da obriše osobu");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        broker.delete((Osoba)param);
    }
    
}
