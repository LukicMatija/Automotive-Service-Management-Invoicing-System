/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.login;

import domen.Zaposleni;
import java.util.List;
import operacije.ApstraktnaGenerickaOperacija;

/**
 *
 * @author mluki
 */
public class LoginSO extends ApstraktnaGenerickaOperacija{

    Zaposleni zaposleni;
    @Override
    protected void preduslovi(Object param) throws Exception {
        if(param==null || !(param instanceof Zaposleni)) {
            throw new Exception("Korisničko ime i šifra nisu ispravni");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        List<Zaposleni> sviZaposleni = broker.getAll((Zaposleni) param, null);
        for (Zaposleni zaposleni1 : sviZaposleni) {
            System.out.println(zaposleni1.toString());
        }
        System.out.println("Svi zaposleni: " + sviZaposleni);
        
        if(sviZaposleni.contains((Zaposleni) param)) {
            for (Zaposleni z : sviZaposleni) {
                if(z.equals((Zaposleni) param)) {
                    zaposleni = z;
                    return;
                }
            }
        } else {
            zaposleni=null;
        }
    }
    public Zaposleni getZaposleni() {
        return zaposleni;
    }
    
}
