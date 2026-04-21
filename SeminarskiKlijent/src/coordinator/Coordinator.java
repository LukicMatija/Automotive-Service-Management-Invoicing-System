/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package coordinator;

import controller.GlavnaEkranskaFormaController;
import controller.KreirajOsobuController;
import controller.KreirajRacunController;
import controller.KreirajTerminDezurstvaController;
import controller.LoginController;
import controller.PrikazOsobaController;
import controller.PrikaziRacunController;
import domen.Osoba;
import domen.Racun;
import domen.Zaposleni;
import forme.GlavnaEkranskaForma;
import forme.termindezurstva.KreirajTerminDezurstvaForma;
import forme.LoginForma;
import forme.osobe.KreirajOsobaForma;
import forme.osobe.PrikazOsobaForma;
import forme.racun.KreirajRacunForma;
import forme.racun.PrikazRacunaForma;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author mluki
 */
public class Coordinator {

    private static Coordinator instance;
    private Zaposleni ulogovani;
    private LoginController loginController;
    private GlavnaEkranskaFormaController gefController;
    //Osoba
    private KreirajOsobuController kofController;
    private PrikazOsobaController pofController;
    //Racun
    private KreirajRacunController krfController;
    private PrikaziRacunController prfController;
    private Map<String, Object> parametri;
    //Termin dezurstva
    private KreirajTerminDezurstvaController ktdfController;

    private Coordinator() {
        parametri = new HashMap<>();
    }

    public static Coordinator getInstance() {
        if (instance == null) {
            instance = new coordinator.Coordinator();
        }
        return instance;
    }

    public void dodajParam(String s, Object o) {
        parametri.put(s, o);
    }

    public Object vratiParam(String s) {
        return parametri.get(s);
    }

    public Zaposleni getUlogovani() {
        return ulogovani;
    }

    public void setUlogovani(Zaposleni ulogovani) {
        this.ulogovani = ulogovani;
    }

    //glavne
    public void otvoriLoginFormu() {
        loginController = new LoginController(new LoginForma());
        loginController.otvoriFormu();
    }

    public void otvoriGlavnuEkranskuFormu() {
        gefController = new GlavnaEkranskaFormaController(new GlavnaEkranskaForma());
        gefController.otvoriFormu();
    }

    //osoba
    public void otvoriKreirajOsobuFormu() {
        kofController = new KreirajOsobuController(new KreirajOsobaForma(gefController.getGef(), true));
        kofController.otvoriFormu();
    }

    public void otvoriPrikazOsobuFormu() {
        pofController = new PrikazOsobaController(new PrikazOsobaForma(gefController.getGef(), true));
        pofController.otvoriFormu();
    }

    public void otvoriPromeniOsobuFormu(Osoba o) {
        kofController = new KreirajOsobuController(new KreirajOsobaForma(gefController.getGef(), true));
        kofController.otvoriFormu(o);
    }

    public void osveziFormuOsoba() {
        pofController.osveziFormu();
    }

    //racun
    public void otvoriKreirajRacunFormu() {
        krfController = new KreirajRacunController(new KreirajRacunForma(gefController.getGef(), true));
        krfController.otvoriFormu();
    }

    public void otvoriPrikazRacunaFormu() {
        prfController = new PrikaziRacunController(new PrikazRacunaForma(gefController.getGef(), true));
        prfController.otvoriFormu();
    }

    public void otvoriPromeniRacunFormu(Racun r) {
        krfController = new KreirajRacunController(new KreirajRacunForma(gefController.getGef(), true));
        krfController.otvoriFormu(r);
    }
    
    //Termin dezurstva
    public void otvoriKreirajTerminDezurstvaFormu(){
        ktdfController = new KreirajTerminDezurstvaController(new KreirajTerminDezurstvaForma(gefController.getGef(), true));
        ktdfController.otvoriFormu();
    }
}
