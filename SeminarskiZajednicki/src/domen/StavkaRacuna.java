/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import domen.Racun;
import java.io.Serializable;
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
public class StavkaRacuna implements ApstraktniDomenskiObjekat {

    private Racun racun;
    private int rb;
    private Usluga usluga;
    private double cena;//iz usluge
    private int kolicina;
    private double iznos;//kolicina*cena

    public StavkaRacuna(Racun racun, int rb, Usluga usluga, double cena, int kolicina) {
        this.racun = racun;
        this.rb = rb;
        this.usluga = usluga;
        this.cena = cena;
        this.kolicina = kolicina;
        this.iznos = cena*kolicina;
    }

    public StavkaRacuna(Racun racun, int rb, Usluga usluga, double cena, int kolicina, double iznos) {
        this.racun = racun;
        this.rb = rb;
        this.usluga = usluga;
        this.cena = cena;
        this.kolicina = kolicina;
        this.iznos = iznos;
    }

    public StavkaRacuna() {
    }

    public StavkaRacuna(Usluga usluga) {
        this.usluga = usluga;
    }


   

    public Usluga getUsluga() {
        return usluga;
    }

    public void setUsluga(Usluga usluga) {
        this.usluga = usluga;
    }

    public int getRb() {
        return rb;
    }

    public void setRb(int rb) {
        this.rb = rb;
    }

    public double getCena() {
        return cena;
    }

    public void setCena(double cena) {
        this.cena = cena;
    }

    public Racun getRacun() {
        return racun;
    }

    public void setRacun(Racun racun) {
        this.racun = racun;
    }
    public int getKolicina() {
        return kolicina;
    }

    public void setKolicina(int kolicina) {
        this.kolicina = kolicina;
    }
    public double getIznos() {
        return iznos;
    }

    public void setIznos(double iznos) {
        this.iznos = iznos;
    }
  
     @Override
    public String vratiNazivTabele() {
        return "stavkaracuna";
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
        final StavkaRacuna other = (StavkaRacuna) obj;
        return Objects.equals(this.usluga, other.usluga);
    }

    @Override
    public String toString() {
        return "usluga= " + usluga + ", iznos= " + iznos;
    }
    

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListuSvih(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        try {
            while(rs.next()){
                int idRacun = rs.getInt("stavkaracuna.idRacun"); 
                int rb = rs.getInt("stavkaracuna.rb");           
                int kolicina = rs.getInt("stavkaracuna.kolicina"); 
                double cena = rs.getDouble("stavkaracuna.cena");
                double iznos = rs.getDouble("stavkaracuna.iznos");
                
                
                int idUsluga = rs.getInt("stavkaracuna.idUsluga");
                String nazivUsluga = rs.getString("usluga.naziv");
                Double cenaU = rs.getDouble("usluga.cena");
                String opis = rs.getString("usluga.opis");
                Usluga usluga = new Usluga(idUsluga,nazivUsluga,cenaU,opis); 

                Racun racun = new Racun(idRacun); 
                StavkaRacuna sr = new StavkaRacuna(racun, rb, usluga, cena, kolicina, iznos);
                lista.add(sr);
            }
        } catch (SQLException ex) {
            Logger.getLogger(StavkaRacuna.class.getName()).log(Level.SEVERE, null, ex);
        }
        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {

        return "idRacun, idUsluga, kolicina, cena, iznos";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
    
        return racun.getIdRacun()+", "+usluga.getIdUsluga()+", "+kolicina+", "+cena+", "+iznos;
    }

    @Override
    public String vratiPrimarniKljuc() {
  
        return "idRacun="+racun.getIdRacun()+" AND rb="+rb;
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRs(ResultSet rs) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody

    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        return "idUsluga=" + usluga.getIdUsluga() +
               ", kolicina=" + kolicina +
               ", cena=" + cena +
               ", idRacun=" + racun.getIdRacun()+
               ", rb=" + rb +
               ", iznos=" + iznos;
    }

    

    

}
