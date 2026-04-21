/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package komunikacija;

import domen.Mesto;
import domen.Osoba;
import domen.Racun;
import domen.TerminDezurstva;
import domen.Usluga;
import domen.Zaposleni;
import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author mluki
 */
public class Komunikacija {

    private Socket soket;
    private Posiljalac posiljalac;
    private Primalac primalac;
    private static Komunikacija instance;

    public Komunikacija() {
    }

    public static Komunikacija getInstance() {
        if (instance == null) {
            instance = new Komunikacija();
        }
        return instance;
    }

    public void konekcija() throws IOException {
        soket = new Socket("localhost", 9000);
        posiljalac = new Posiljalac(soket);
        primalac = new Primalac(soket);
    }

    public Zaposleni login(String korisnickoIme, String sifra) {
        Zaposleni z = new Zaposleni();

        z.setKorisnickoIme(korisnickoIme);
        z.setSifra(sifra);

        KlijentskiZahtev kz = new KlijentskiZahtev(Operacija.LOGIN, z);
        posiljalac.posalji(kz);

        ServerskiOdgovor so = (ServerskiOdgovor) primalac.primi();

        z = (Zaposleni) so.getOdgovor();
        return z;
    }

    public List<Mesto> vratiMesta() {
        KlijentskiZahtev kz = new KlijentskiZahtev(Operacija.UCITAJ_MESTA, null);
        posiljalac.posalji(kz);
        ServerskiOdgovor so = (ServerskiOdgovor) primalac.primi();
        List<Mesto> mesta = (List<Mesto>) so.getOdgovor();
        return mesta;
    }

    public Osoba kreirajOsobu(Osoba o) {
        KlijentskiZahtev kz = new KlijentskiZahtev(Operacija.KREIRAJ_OSOBA, o);
        posiljalac.posalji(kz);
        ServerskiOdgovor so = (ServerskiOdgovor) primalac.primi();
        Osoba o1 = (Osoba) so.getOdgovor();
        return o1;
    }

    public void sacuvajOsobu(Osoba o) {
        KlijentskiZahtev kz = new KlijentskiZahtev(Operacija.PROMENI_OSOBA, o);
        posiljalac.posalji(kz);
        ServerskiOdgovor so = (ServerskiOdgovor) primalac.primi();
    }

    public List<Osoba> ucitajOsobe() {
        KlijentskiZahtev kz = new KlijentskiZahtev(Operacija.PRIKAZ_OSOBA, null);
        posiljalac.posalji(kz);
        ServerskiOdgovor so = (ServerskiOdgovor) primalac.primi();
        List<Osoba> listaOsoba = (List<Osoba>) so.getOdgovor();
        return listaOsoba;
    }

    public void obrisiOsobu(Osoba o) {
        KlijentskiZahtev kz = new KlijentskiZahtev(Operacija.IZBRISI_OSOBA, o);
        posiljalac.posalji(kz);

        ServerskiOdgovor so = (ServerskiOdgovor) primalac.primi();
    }

    public List<Usluga> ucitajUsluge() {
        KlijentskiZahtev kz = new KlijentskiZahtev(Operacija.UCITAJ_USLUGE, null);
        posiljalac.posalji(kz);
        ServerskiOdgovor so = (ServerskiOdgovor) primalac.primi();
        List<Usluga> listeUsluga = (List<Usluga>) so.getOdgovor();
        return listeUsluga;
    }

    public Racun kreirajRacun(Racun racun) {
        KlijentskiZahtev kz = new KlijentskiZahtev(Operacija.KREIRAJ_RACUN, racun);
        posiljalac.posalji(kz);
        ServerskiOdgovor so = (ServerskiOdgovor) primalac.primi();
        Racun r = (Racun) so.getOdgovor();
        return r;
    }

    public void sacuvajRacun(Racun racun) {
        KlijentskiZahtev kz = new KlijentskiZahtev(Operacija.PROMENI_RACUN, racun);
        posiljalac.posalji(kz);
        ServerskiOdgovor so = (ServerskiOdgovor) primalac.primi();
    }

    public List<Racun> ucitajRacune() {
        KlijentskiZahtev kz = new KlijentskiZahtev(Operacija.UCITAJ_RACUNE, null);
        List<Racun> listaRacuna = new ArrayList<>();

        posiljalac.posalji(kz);

        ServerskiOdgovor so = (ServerskiOdgovor) primalac.primi();
        listaRacuna = (List<Racun>) so.getOdgovor();
        return listaRacuna;
    }

    public void kreirajTerminDezurstva(TerminDezurstva td) {
        KlijentskiZahtev kz = new KlijentskiZahtev(Operacija.KREIRAJ_TERMIN, td);
        posiljalac.posalji(kz);
        ServerskiOdgovor so = (ServerskiOdgovor) primalac.primi();
    }
}
