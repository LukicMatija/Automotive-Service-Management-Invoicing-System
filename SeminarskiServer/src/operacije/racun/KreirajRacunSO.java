/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.racun;

import domen.Racun;
import operacije.ApstraktnaGenerickaOperacija;

/**
 *
 * @author mluki
 */
public class KreirajRacunSO extends ApstraktnaGenerickaOperacija{
    Racun r;
    @Override
    protected void preduslovi(Object param) throws Exception {
        if (param == null) {
            throw new Exception("Sistem ne moze da kreira račun");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        r = (Racun) param;
        int id = broker.add(r);
        r.setIdRacun(id);
    }

    public Racun getR() {
        return r;
    }

    public void setR(Racun r) {
        this.r = r;
    }
    
}
