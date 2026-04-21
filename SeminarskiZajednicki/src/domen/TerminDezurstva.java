/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.time.LocalDateTime;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author mluki
 */
public class TerminDezurstva implements ApstraktniDomenskiObjekat {

    private int idTerminDezurstva;
    private LocalDateTime vremePocetka;
    private LocalDateTime vremeZavrsetka;

    public TerminDezurstva(int id, LocalDateTime vremePocetka, LocalDateTime vremeZavrsetka) {
        this.idTerminDezurstva = id;
        this.vremePocetka = vremePocetka;
        this.vremeZavrsetka = vremeZavrsetka;
    }

    public int getIdTerminDezurstva() {
        return idTerminDezurstva;
    }

    public void setIdTerminDezurstva(int idTerminDezurstva) {
        this.idTerminDezurstva = idTerminDezurstva;
    }

    public LocalDateTime getVremePocetka() {
        return vremePocetka;
    }

    public void setVremePocetka(LocalDateTime vremePocetka) {
        this.vremePocetka = vremePocetka;
    }

    public LocalDateTime getVremeZavrsetka() {
        return vremeZavrsetka;
    }

    public void setVremeZavrsetka(LocalDateTime vremeZavrsetka) {
        this.vremeZavrsetka = vremeZavrsetka;
    }

    
     @Override
    public String vratiNazivTabele() {
        return "termindezurstva";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListuSvih(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            while(rs.next()){
                int idTerminDezurstva = rs.getInt("idTerminDezurstva");
                LocalDateTime vremePocetka = rs.getTimestamp("termindezurstva.vremePocetka").toLocalDateTime();
                LocalDateTime vremeZavrsetka = rs.getTimestamp("termindezurstva.vremeZavrsetka").toLocalDateTime();

                TerminDezurstva td = new TerminDezurstva(idTerminDezurstva, vremePocetka, vremeZavrsetka);
                lista.add(td);
            }
        } catch (SQLException ex) {
            Logger.getLogger(TerminDezurstva.class.getName()).log(Level.SEVERE, null, ex);
        }
        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "vremePocetka, vremeZavrsetka";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        return "'" + vremePocetka + "', '" + vremeZavrsetka + "'";
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "idTerminDezurstva="+idTerminDezurstva;
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRs(ResultSet rs) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        return "vremePocetka='" + vremePocetka
                + "', vremeZavrsetka='" + vremeZavrsetka + "'";
    }

}
