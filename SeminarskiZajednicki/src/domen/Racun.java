/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.time.LocalDateTime;
import domen.Osoba;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author mluki
 */
public class Racun implements ApstraktniDomenskiObjekat {

    private int idRacun;
    private LocalDateTime vremeIzdavanja;
    private double ukupanIznos;// suma svih iznosa iz stavki
    private Zaposleni zaposleni;
    private Osoba osoba;
    private List<StavkaRacuna> stavkeRacuna;

    public Racun(int id, LocalDateTime vremeIzdavanja, double ukuonaCena, Zaposleni zaposleni, Osoba osoba, List<StavkaRacuna> stavkeRacuna) {
        this.idRacun = id;
        this.vremeIzdavanja = vremeIzdavanja;
        this.ukupanIznos = ukuonaCena;
        this.zaposleni = zaposleni;
        this.osoba = osoba;
        this.stavkeRacuna = stavkeRacuna;
    }

    public Racun(int id, LocalDateTime vremeIzdavanja, double ukupanIznos, Zaposleni zaposleni, Osoba osoba) {
        this.idRacun = id;
        this.vremeIzdavanja = vremeIzdavanja;
        this.ukupanIznos = ukupanIznos;
        this.zaposleni = zaposleni;
        this.osoba = osoba;
    }
    
    public Racun(int idRacun) {
        this.idRacun = idRacun;
    }

    public Racun() {
    }
    

    public int getIdRacun() {
        return idRacun;
    }

    public void setIdRacun(int idRacun) {
        this.idRacun = idRacun;
    }

    public LocalDateTime getVremeIzdavanja() {
        return vremeIzdavanja;
    }

    public void setVremeIzdavanja(LocalDateTime vremeIzdavanja) {
        this.vremeIzdavanja = vremeIzdavanja;
    }

    public double getUkupanIznos() {
        return ukupanIznos;
    }

    public void setUkupanIznos(double ukupanIznos) {
        this.ukupanIznos = ukupanIznos;
    }

    public Zaposleni getZaposleni() {
        return zaposleni;
    }

    public void setZaposleni(Zaposleni zaposleni) {
        this.zaposleni = zaposleni;
    }

    public Osoba getOsoba() {
        return osoba;
    }

    public void setOsoba(Osoba osoba) {
        this.osoba = osoba;
    }

   
    public List<StavkaRacuna> getStavkeRacuna() {
        return stavkeRacuna;
    }

    public void setStavkeRacuna(List<StavkaRacuna> stavkeRacuna) {
        this.stavkeRacuna = stavkeRacuna;
    }

    @Override
    public String toString() {
        return "Racun{" + "idRacun=" + idRacun + '}';
    }

    @Override
    public String vratiNazivTabele() {
        return "racun";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListuSvih(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        try {
            while(rs.next()){
                int idRacun = rs.getInt("racun.idRacun");
                LocalDateTime vremeIzdavanja = rs.getTimestamp("racun.vremeIzdavanja").toLocalDateTime();
                double ukupanIznos = rs.getDouble("racun.ukupanIznos");
                //zaposleni
                int idZ = rs.getInt("racun.idZaposleni");
                String imeZ = rs.getString("zaposleni.ime");
                String prezimeZ = rs.getString("zaposleni.prezime");
                String korisnickoImeZ = rs.getString("zaposleni.korisnickoIme");
                String sifraZ = rs.getString("zaposleni.sifra");
                //osoba
                int idO = rs.getInt("racun.idOsoba");
                String imeO = rs.getString("osoba.ime");
                String prezimeO = rs.getString("osoba.prezime");
                //mesto  
                int idMesto = rs.getInt("osoba.idMesto");
                String nazivM = rs.getString("mesto.naziv");
                Long postanskiBroj = rs.getLong("mesto.postanskiBroj");
                  
                Mesto mesto = new Mesto(idMesto, nazivM, postanskiBroj);
                
                Osoba osoba = new Osoba(idO, imeO, prezimeO, mesto);
                Zaposleni zaposleni = new Zaposleni(idZ, imeZ, prezimeZ, korisnickoImeZ, sifraZ); 

                Racun r = new Racun(idRacun, vremeIzdavanja, ukupanIznos, zaposleni, osoba);
                lista.add(r);
            }
        } catch (SQLException ex) {
            Logger.getLogger(Racun.class.getName()).log(Level.SEVERE, null, ex);
        }
        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "vremeIzdavanja, ukupanIznos, idZaposleni, idOsoba";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        return "'" + vremeIzdavanja + "' ,"+ ukupanIznos + ", " + zaposleni.getIdZaposleni() + ", " + osoba.getIdOsoba();
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "idRacun="+idRacun;
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRs(ResultSet rs) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        return "vremeIzdavanja='" + vremeIzdavanja
                + "', ukupanIznos=" + ukupanIznos
                + ", idZaposleni=" + zaposleni.getIdZaposleni()
                + ", idOsoba=" + osoba.getIdOsoba();
    }

}
