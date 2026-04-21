/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import domen.Mesto;
import domen.Osoba;
import domen.Racun;
import domen.TerminDezurstva;
import domen.Usluga;
import domen.Zaposleni;
import java.util.List;
import operacije.termindezurstva.KreirajTerminDezurstvaSO;
import operacije.login.LoginSO;
import operacije.mesto.UcitajMestaSO;
import operacije.osoba.KreirajOsobaSO;
import operacije.osoba.ObrisiOsobuSO;
import operacije.osoba.PromeniOsobuSO;
import operacije.osoba.UcitajOsobeSO;
import operacije.racun.KreirajRacunSO;
import operacije.racun.PromeniRacunSO;
import operacije.racun.UcitajRacuneSO;
import operacije.usluga.UcitajUslugeSO;

/**
 *
 * @author mluki
 */
public class Controller {
    private static Controller instance;

    private Controller() {
    }

    public static Controller getInstance() {
        if (instance == null) {
            instance = new Controller();
        }
        return instance;
    }
    public Zaposleni login(Zaposleni zap) throws Exception {
        LoginSO operacija = new LoginSO();
        operacija.izvrsi(zap, null);
        return operacija.getZaposleni();
    }

    public List<Mesto> ucitajMesta() throws Exception {
        UcitajMestaSO um = new UcitajMestaSO();
        um.izvrsi(null, null);
        return um.getListaMesta();
    }

    public Osoba kreirajOsobu(Osoba o) throws Exception {
        KreirajOsobaSO operacija = new KreirajOsobaSO();
        operacija.izvrsi(o, null);
        return operacija.getO();
    }

    public void promeniOsobu(Osoba o) throws Exception {
        PromeniOsobuSO operacija = new PromeniOsobuSO();
        operacija.izvrsi(o, null);
    }

    public List<Osoba> ucitajOsobe() throws Exception {
        UcitajOsobeSO operacija = new UcitajOsobeSO();
        operacija.izvrsi(null, null);
        return operacija.getListaOsoba();
    }

    public void obrisiOsobu(Osoba osobaBrisanje) throws Exception {
        ObrisiOsobuSO operacija = new ObrisiOsobuSO();
        operacija.izvrsi(osobaBrisanje, null);
    }

    public List<Usluga> ucitajUsluge() throws Exception {
        UcitajUslugeSO operacija = new UcitajUslugeSO();
        operacija.izvrsi(null,null);
        return operacija.getListaUsluga();
    }

    public Racun kreirajRacun(Racun r) throws Exception {
        KreirajRacunSO operacija = new KreirajRacunSO();
        operacija.izvrsi(r, null);
        return operacija.getR();
    }

    public void promeniRacun(Racun r1) throws Exception {
        PromeniRacunSO operacija = new PromeniRacunSO();
        operacija.izvrsi(r1, null);
    }

    public List<Racun> ucitajRacune() throws Exception {
        UcitajRacuneSO operacija = new UcitajRacuneSO();
        operacija.izvrsi(null, null);
        return operacija.getListaRacuna();
    }

    public void kreirajTerminDezurstva(TerminDezurstva td) throws Exception {
        KreirajTerminDezurstvaSO operacija = new KreirajTerminDezurstvaSO();
        operacija.izvrsi(td, null);
    }
}
