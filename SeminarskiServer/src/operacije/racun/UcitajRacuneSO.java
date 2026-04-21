/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.racun;

import domen.Racun;
import domen.StavkaRacuna;
import java.util.ArrayList;
import java.util.List;
import operacije.ApstraktnaGenerickaOperacija;

/**
 *
 * @author mluki
 */
public class UcitajRacuneSO extends ApstraktnaGenerickaOperacija {

    private List<Racun> listaRacuna;

    @Override
    protected void preduslovi(Object param) throws Exception {

    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        String upit = " JOIN zaposleni ON zaposleni.idZaposleni=racun.idZaposleni JOIN osoba ON osoba.idOsoba = racun.idOsoba JOIN mesto ON mesto.idMesto = osoba.idMesto";

        listaRacuna = broker.getAll(new Racun(), upit);

        for (Racun r : listaRacuna) {
            String uslov = " JOIN usluga ON usluga.idUsluga = stavkaRacuna.idUsluga "
                    + "WHERE stavkaracuna.idRacun = " + r.getIdRacun();
            List<StavkaRacuna> stavke = broker.getAll(new StavkaRacuna(), uslov);
            for (StavkaRacuna stavkaRacuna : stavke) {
                System.out.println(stavkaRacuna.getUsluga().getNaziv() + " " + stavkaRacuna.getIznos());
            }
            r.setStavkeRacuna(stavke);
        }
    }

    public List<Racun> getListaRacuna() {
        return listaRacuna;
    }

    public void setListaRacuna(List<Racun> listaRacuna) {
        this.listaRacuna = listaRacuna;
    }
    
}
