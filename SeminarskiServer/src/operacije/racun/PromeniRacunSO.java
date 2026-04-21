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
public class PromeniRacunSO extends ApstraktnaGenerickaOperacija{
    List<StavkaRacuna> listaStavki = new ArrayList<>();
    Racun r;
    @Override
    protected void preduslovi(Object param) throws Exception {

    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        r = (Racun) param;
        listaStavki = r.getStavkeRacuna();
        String uslov = " JOIN usluga ON stavkaracuna.idUsluga = usluga.idUsluga WHERE stavkaracuna.idRacun = " + r.getIdRacun();
        List<StavkaRacuna> listaUBazi = broker.getAll(new StavkaRacuna(),uslov);
        broker.edit(r);
        List<StavkaRacuna> listaStavkiZaBrisanje = new ArrayList<>();
        List<StavkaRacuna> listaStavkiZaEdit = new ArrayList<>();
        List<StavkaRacuna> listaStavkiZaDodavanje = new ArrayList<>();
        for (StavkaRacuna trenutna : listaStavki) {
            boolean postoji = false;
            for (StavkaRacuna stavkaUBazi : listaUBazi) {   
                if (stavkaUBazi.equals(trenutna)) {
                    if(trenutna.getKolicina()!=stavkaUBazi.getKolicina()){
                        listaStavkiZaEdit.add(trenutna);
                    }
                    else{
                        postoji = true;
                    }
                    break;
                }
            }
            if (!postoji) {
                listaStavkiZaDodavanje.add(trenutna);
            }
        }
        for (StavkaRacuna stavkaUBazi : listaUBazi) {
            boolean postoji = false;
            for (StavkaRacuna trenutna : listaStavki) {
                if (stavkaUBazi.equals(trenutna) && stavkaUBazi.getKolicina() == trenutna.getKolicina()) {
                    postoji = true;
                    break;
                }
            }
            if (!postoji) {
                listaStavkiZaBrisanje.add(stavkaUBazi);
            }
        }
        
        
        for (StavkaRacuna stavkaRacuna : listaStavkiZaDodavanje) {
            broker.add(stavkaRacuna);
        }
        for (StavkaRacuna stavkaRacuna : listaStavkiZaBrisanje) {
            broker.delete(stavkaRacuna);
        }
        for (StavkaRacuna stavkaRacuna : listaStavkiZaEdit) {
            broker.edit(stavkaRacuna);
        }
        
    }
    
}
