/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import domen.Mesto;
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
public class Osoba implements ApstraktniDomenskiObjekat {

    private int idOsoba;
    private String ime;
    private String prezime;
    private Mesto mesto;

    
    
    public Osoba(int id, String ime, String prezime, Mesto mesto) {
        this.idOsoba = id;
        this.ime = ime;
        this.prezime = prezime;
        this.mesto = mesto;
    }

    public Osoba() {
    }

    public int getIdOsoba() {
        return idOsoba;
    }

    public void setIdOsoba(int idOsoba) {
        this.idOsoba = idOsoba;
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

    public Mesto getMesto() {
        return mesto;
    }

    public void setMesto(Mesto mesto) {
        this.mesto = mesto;
    }

    @Override
    public String toString() {
        return ime + " " + prezime;
    }

    @Override
    public int hashCode() {
        int hash = 3;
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
        final Osoba other = (Osoba) obj;
        if (!Objects.equals(this.ime, other.ime)) {
            return false;
        }
        if (!Objects.equals(this.prezime, other.prezime)) {
            return false;
        }
        return Objects.equals(this.mesto, other.mesto);
    }
    
    

    @Override
    public String vratiNazivTabele() {
        return "osoba";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListuSvih(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
          try {
              while(rs.next()){
                  int idOsoba = rs.getInt("osoba.idOsoba");
                  String ime = rs.getString("osoba.ime");
                  String prezime = rs.getString("osoba.prezime");
                  
                  int idMesto = rs.getInt("mesto.idMesto");
                  String naziv = rs.getString("mesto.naziv");
                  Long postanskiBroj = rs.getLong("mesto.postanskiBroj");
                  
                  Mesto mesto = new Mesto(idMesto, naziv, postanskiBroj);
                  Osoba o = new Osoba(idOsoba, ime, prezime, mesto);
                  lista.add(o);
                 
                  
              }
          } catch (SQLException ex) {
              Logger.getLogger(Osoba.class.getName()).log(Level.SEVERE, null, ex);
          }
        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "ime, prezime, idMesto"; 
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        return "'"+ime+"', '"+prezime+"', "+mesto.getIdMesto();
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "osoba.idOsoba="+idOsoba;
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRs(ResultSet rs) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody

    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        return "ime='" + ime.replace("'", "''") +
            "', prezime='" + prezime.replace("'", "''") +
            "', idMesto=" + mesto.getIdMesto();
    }

    
}
