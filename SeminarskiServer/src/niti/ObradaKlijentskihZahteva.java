/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package niti;

import controller.Controller;
import domen.Mesto;
import domen.Osoba;
import domen.Racun;
import domen.TerminDezurstva;
import domen.Usluga;
import domen.Zaposleni;
import java.io.IOException;
import java.net.Socket;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import komunikacija.KlijentskiZahtev;
import komunikacija.Posiljalac;
import komunikacija.Primalac;
import komunikacija.ServerskiOdgovor;
import server.Server;

/**
 *
 * @author mluki
 */
public class ObradaKlijentskihZahteva extends Thread{
    private Socket s;
    private Posiljalac posiljalac; 
    private Primalac primalac;
    private boolean kraj = false;
    Server server;

   public ObradaKlijentskihZahteva(Socket s, Server server) {
        this.s = s;
        this.server = server;
        posiljalac = new Posiljalac(s);
        primalac = new Primalac(s);
    }

    @Override
    public void run() {
        while (!kraj) {
            try {
                if (s.isClosed()) {
                    break;
                }
                KlijentskiZahtev kz = (KlijentskiZahtev) primalac.primi();
                ServerskiOdgovor odgovor = new ServerskiOdgovor();
                if (kz == null) {
                    System.out.println("Klijent se odvezao!");
                    break;
                }
                switch (kz.getOperacija()) {
                    case LOGIN:
                        Zaposleni z = (Zaposleni) kz.getParametar();
                        z = Controller.getInstance().login(z);
                        odgovor.setOdgovor(z);
                        break;
                    case UCITAJ_MESTA:
                        List <Mesto> mesta = Controller.getInstance().ucitajMesta();
                        odgovor.setOdgovor(mesta);
                        break;
                    case KREIRAJ_OSOBA:
                        Osoba o = (Osoba) kz.getParametar();
                        o = Controller.getInstance().kreirajOsobu(o);
                        odgovor.setOdgovor(o);
                        break;
                    case PROMENI_OSOBA:
                        Osoba o1 = (Osoba) kz.getParametar();
                        Controller.getInstance().promeniOsobu(o1);
                        odgovor.setOdgovor(null);
                    case PRIKAZ_OSOBA:
                        List<Osoba> osobe = Controller.getInstance().ucitajOsobe();
                        odgovor.setOdgovor(osobe);
                        break;
                    case IZBRISI_OSOBA:
                        Osoba osobaBrisanje = (Osoba) kz.getParametar();
                        controller.Controller.getInstance().obrisiOsobu(osobaBrisanje);
                        odgovor.setOdgovor(null);
                    case UCITAJ_USLUGE:
                        List<Usluga> usluge = Controller.getInstance().ucitajUsluge();
                        odgovor.setOdgovor(usluge);
                        break;
                    case KREIRAJ_RACUN:
                        Racun r = (Racun) kz.getParametar();
                        r = Controller.getInstance().kreirajRacun(r);
                        odgovor.setOdgovor(r);
                        break;
                    case PROMENI_RACUN:
                        Racun r1 = (Racun) kz.getParametar();
                        Controller.getInstance().promeniRacun(r1);
                        odgovor.setOdgovor(null);
                        break;
                    case UCITAJ_RACUNE:
                        List<Racun> listaRacuna = controller.Controller.getInstance().ucitajRacune();
                        odgovor.setOdgovor(listaRacuna);
                        break;
                    case KREIRAJ_TERMIN:
                        TerminDezurstva td = (TerminDezurstva) kz.getParametar();
                        Controller.getInstance().kreirajTerminDezurstva(td);
                        odgovor.setOdgovor(null);
                        break;
                }
                
                
                posiljalac.posalji(odgovor);
            
            } 
            catch (java.net.SocketException e) {
                System.out.println("Veza sa klijentom je zatvorena.");
                break; 
            } catch (IOException ex) {
                Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
                break;
            }catch (Exception ex) {
                Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }
       
     public void prekini() {
        kraj = true;
        try {
            if (s != null && !s.isClosed()) {
                s.close();
            }
        } catch (IOException ex) {
            if (!(ex instanceof java.net.SocketException)) {
                Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
            }
        } finally {
            server.ukloniKlijenta(this);
        }
    }
    
    
}
