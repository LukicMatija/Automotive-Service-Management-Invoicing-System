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
public class KreirajOsobaSO extends ApstraktnaGenerickaOperacija{
    private Osoba o;
    @Override
    protected void preduslovi(Object param) throws Exception {
        if (param == null || !(param instanceof Osoba)) {
            throw new Exception("Sistem ne moze da kreira osobu");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        o = (Osoba) param;
        int id = broker.add(o);
        o.setIdOsoba(id);
    }

    public Osoba getO() {
        return o;
    }

    public void setO(Osoba o) {
        this.o = o;
    }
    
    
}
