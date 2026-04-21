/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.sql.ResultSet;
import java.io.Serializable;
import java.util.List;

/**
 *
 * @author mluki
 */
public interface ApstraktniDomenskiObjekat extends Serializable {

    public String vratiNazivTabele();

    public List<ApstraktniDomenskiObjekat> vratiListuSvih(ResultSet rs) throws Exception;

    public String vratiKoloneZaUbacivanje();

    public String vratiVrednostiZaUbacivanje();

    public String vratiPrimarniKljuc();

    public ApstraktniDomenskiObjekat vratiObjekatIzRs(ResultSet rs) throws Exception;

    public String vratiVrednostiZaIzmenu();
}
