/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import domen.TerminDezurstva;
import domen.Zaposleni;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author mluki
 */
public class ZaposleniTermin implements ApstraktniDomenskiObjekat {

    private Zaposleni zaposleni;
    private TerminDezurstva terminDezurstva;
    private String smena;

    public ZaposleniTermin(Zaposleni zaposleni, TerminDezurstva terminDezurstva, String smena) {
        this.zaposleni = zaposleni;
        this.terminDezurstva = terminDezurstva;
        this.smena = smena;
    } 

    public Zaposleni getZaposleni() {
        return zaposleni;
    }

    public void setZaposleni(Zaposleni zaposleni) {
        this.zaposleni = zaposleni;
    }

    public TerminDezurstva getTerminDezurstva() {
        return terminDezurstva;
    }

    public void setTerminDezurstva(TerminDezurstva terminDezurstva) {
        this.terminDezurstva = terminDezurstva;
    }

    public String getSmena() {
        return smena;
    }

    public void setSmena(String smena) {
        this.smena = smena;
    }

   @Override
    public String vratiNazivTabele() {
        return "zaposleni_termin";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListuSvih(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();

        try {
            while (rs.next()) {
                int idZaposleni = rs.getInt("zaposlenitermin.zaposleni");
                String ime = rs.getString("zaposleni.ime");
                String prezime = rs.getString("zaposleni.prezime");
                String korisnickoIme = rs.getString("zaposleni.korisnickoIme");
                String sifra = rs.getString("zaposleni.sifra");

                Zaposleni z = new Zaposleni(idZaposleni, ime, prezime, korisnickoIme, sifra);

                int idTerminDezurstva = rs.getInt("zaposlenitermin.terminDezurstva");
                LocalDateTime vremePocetka = rs.getTimestamp("termindezurstva.vremePocetka").toLocalDateTime();
                LocalDateTime vremeZavrsetka = rs.getTimestamp("termindezurstva.vremeZavrsetka").toLocalDateTime();

                TerminDezurstva td = new TerminDezurstva(idTerminDezurstva, vremePocetka, vremeZavrsetka);

                String smena = rs.getString("smena");

                ZaposleniTermin zt = new ZaposleniTermin(z, td, smena);
                lista.add(zt);
            }
        } catch (SQLException ex) {
            Logger.getLogger(ZaposleniTermin.class.getName()).log(Level.SEVERE, null, ex);
        }
        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "idZaposleni, idTermin, smena";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        return zaposleni.getIdZaposleni() + ", " + terminDezurstva.getIdTerminDezurstva() + ", '" + smena + "'";
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "zaposlenitermin.idZaposleni=" + zaposleni.getIdZaposleni() +" AND zaposlenitermin.idTermin=" + terminDezurstva.getIdTerminDezurstva();
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRs(ResultSet rs) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        return "idZaposleni=" + zaposleni.getIdZaposleni()+", idTermin=" + terminDezurstva.getIdTerminDezurstva()+ ", smena='" + smena + "'";
    }


}
