package domen;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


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
public class Mesto implements ApstraktniDomenskiObjekat{
    private int idMesto;
    private String naziv;
    private long postanskiBroj;
    private List<Osoba> osobe;
    
    public Mesto(int id, String naziv, long postanskiBroj) {
        this.idMesto = id;
        this.naziv = naziv;
        this.postanskiBroj = postanskiBroj;
    }

    public Mesto(int id, String naziv, long postanskiBroj, List<Osoba> osobe) {
        this.idMesto = id;
        this.naziv = naziv;
        this.postanskiBroj = postanskiBroj;
        this.osobe = osobe;
    }

    public Mesto() {
    }

    
    
    public int getIdMesto() {
        return idMesto;
    }

    public void setIdMesto(int idMesto) {
        this.idMesto = idMesto;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public long getPostanskiBroj() {
        return postanskiBroj;
    }

    public void setPostanskiBroj(long postanskiBroj) {
        this.postanskiBroj = postanskiBroj;
    }

    public List<Osoba> getOsobe() {
        return osobe;
    }

    public void setOsobe(List<Osoba> osobe) {
        this.osobe = osobe;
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
        final Mesto other = (Mesto) obj;
        if (this.postanskiBroj != other.postanskiBroj) {
            return false;
        }
        return Objects.equals(this.naziv, other.naziv);
    }

    
    
    @Override
    public String toString() {
        return naziv + " " + postanskiBroj;
    }
    
    @Override
    public String vratiNazivTabele() {
        return "mesto";
        
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListuSvih(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        try {
            while(rs.next()){
                int idMesto = rs.getInt("idMesto");
                String naziv = rs.getString("naziv");
                Long postanskiBroj = rs.getLong("postanskiBroj");

                Mesto m = new Mesto(idMesto, naziv, postanskiBroj);
                lista.add(m);
            }
        } catch (SQLException ex) {
            Logger.getLogger(Mesto.class.getName()).log(Level.SEVERE, null, ex);
        }
        return lista;
    }


     @Override
    public String vratiKoloneZaUbacivanje() {
        return "naziv, postanskiBroj";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        return "'"+naziv+"', '"+postanskiBroj+"'";
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "mesto.idMesto="+ idMesto;
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRs(ResultSet rs) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        return "naziv='" + naziv + "', postanskiBroj='" + postanskiBroj + "'";
    }

 
    
    
}
