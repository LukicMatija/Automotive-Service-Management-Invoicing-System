/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import domen.Racun;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author mluki
 */
public class Zaposleni implements ApstraktniDomenskiObjekat {

    private int idZaposleni;
    private String ime;
    private String prezime;
    private String korisnickoIme;
    private String sifra;
    private List<Racun> racuni;

    public Zaposleni() {
    }

    public Zaposleni(int id, String ime, String prezime, String korisnickoIme, String sifra) {
        this.idZaposleni = id;
        this.ime = ime;
        this.prezime = prezime;
        this.korisnickoIme = korisnickoIme;
        this.sifra = sifra;
    }

    public Zaposleni(int id, String ime, String prezime, String korisnickoIme, String sifra, List<Racun> racuni) {
        this.idZaposleni = id;
        this.ime = ime;
        this.prezime = prezime;
        this.korisnickoIme = korisnickoIme;
        this.sifra = sifra;
        this.racuni = racuni;
    }

    public int getIdZaposleni() {
        return idZaposleni;
    }

    public void setIdZaposleni(int idZaposleni) {
        this.idZaposleni = idZaposleni;
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }

    public String getKorisnickoIme() {
        return korisnickoIme;
    }

    public void setKorisnickoIme(String korisnickoIme) {
        this.korisnickoIme = korisnickoIme;
    }

    public String getSifra() {
        return sifra;
    }

    public void setSifra(String sifra) {
        this.sifra = sifra;
    }

    public List<Racun> getRacuni() {
        return racuni;
    }

    public void setRacuni(List<Racun> racuni) {
        this.racuni = racuni;
    }
    
    
    @Override
    public int hashCode() {
        int hash = 5;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Zaposleni other = (Zaposleni) obj;
        if (!Objects.equals(this.korisnickoIme, other.korisnickoIme)) {
            return false;
        }
        return Objects.equals(this.sifra, other.sifra);
    }

    @Override
    public String toString() {
        return ime + " " + prezime;
    }

   
    @Override
    public String vratiNazivTabele() {
        return "zaposleni"; 
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListuSvih(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        try {
            while(rs.next()){
                int idZaposleni = rs.getInt("idZaposleni");
                String ime = rs.getString("ime");
                String prezime = rs.getString("prezime");
                String korisnickoIme = rs.getString("korisnickoIme");
                String sifra = rs.getString("sifra");
                
                Zaposleni z = new Zaposleni(idZaposleni, ime, prezime, korisnickoIme, sifra);
                lista.add(z);
            }
        } catch (SQLException ex) {
            Logger.getLogger(Zaposleni.class.getName()).log(Level.SEVERE, null, ex);
        }
        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "ime, prezime, korisnickoIme, sifra"; 
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        return "'"+ime+"', '"+prezime+"', '"+korisnickoIme+"', '"+sifra+"'";
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "idZaposleni="+idZaposleni;
    }
    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRs(ResultSet rs) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody

    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        return "ime='" + ime.replace("'", "''") +
               "', prezime='" + prezime.replace("'", "''") +
               "', korisnickoIme='" + korisnickoIme.replace("'", "''") +
               "', sifra='" + sifra.replace("'", "''") + "'";
    }
}
