/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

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
public class Usluga implements ApstraktniDomenskiObjekat {

    private int idUsluga;
    private String naziv;
    private double cena;
    private String opis;

    public Usluga(int id, String naziv, double cena, String opis) {
        this.idUsluga = id;
        this.naziv = naziv;
        this.cena = cena;
        this.opis = opis;
    }

    public Usluga(int idUsluga, String naziv) {
        this.idUsluga = idUsluga;
        this.naziv = naziv;
    }

    public Usluga() {
    }
    

    @Override
    public String toString() {
        return naziv;
    }

    public int getIdUsluga() {
        return idUsluga;
    }

    public void setIdUsluga(int idUsluga) {
        this.idUsluga = idUsluga;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public double getCena() {
        return cena;
    }

    public void setCena(double cena) {
        this.cena = cena;
    }

    public String getOpis() {
        return opis;
    }

    public void setOpis(String opis) {
        this.opis = opis;
    }

    @Override
    public int hashCode() {
        int hash = 7;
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
        final Usluga other = (Usluga) obj;
        if (Double.doubleToLongBits(this.cena) != Double.doubleToLongBits(other.cena)) {
            return false;
        }
        if (!Objects.equals(this.naziv, other.naziv)) {
            return false;
        }
        return Objects.equals(this.opis, other.opis);
    }
    
    @Override
    public String vratiNazivTabele() {
        return "usluga";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListuSvih(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        try {
            while (rs.next()) {
                int idUsluga = rs.getInt("idUsluga");
                String naziv = rs.getString("naziv");
                double cena = rs.getDouble("cena");
                String opis = rs.getString("opis");

                Usluga u = new Usluga(idUsluga, naziv, cena, opis);
                lista.add(u);
            }
        } catch (SQLException ex) {
            Logger.getLogger(Usluga.class.getName()).log(Level.SEVERE, null, ex);
        }
        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "nazivUsluge, cena, opis";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        return "'" + naziv + "', " + cena + ", '" + opis + "'";
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "idUsluga=" + idUsluga;
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRs(ResultSet rs) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        return "naziv='" + naziv.replace("'", "''")
                + "', cena=" + cena
                + ", opis='" + opis + "'";
    }

}
