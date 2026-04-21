/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import niti.ObradaKlijentskihZahteva;

/**
 *
 * @author mluki
 */
public class Server extends Thread{
    private ServerSocket serverSoket;
    private boolean kraj = false;
    private List<ObradaKlijentskihZahteva> klijenti;

    public Server() {
        klijenti = new ArrayList<>();
    }

    @Override
    public void run() {
        try {
            serverSoket = new ServerSocket(9000);
            while (!kraj) {
                Socket s = serverSoket.accept();
                System.out.println("Klijent je povezan");

                ObradaKlijentskihZahteva okz = new ObradaKlijentskihZahteva(s, this);
                synchronized (klijenti) {
                    klijenti.add(okz);
                }
                okz.start();
            }
        } catch (SocketException e) {
            if (kraj) {
                System.out.println("Server je zaustavljen!");
            } else {
                e.printStackTrace();
            }
        } catch (IOException ex) {
            ex.printStackTrace();
        }
        zaustaviSveKlijente();
        try {
            if (serverSoket != null && !serverSoket.isClosed()) {
                serverSoket.close();
            }
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    private void zaustaviSveKlijente() {
        List<ObradaKlijentskihZahteva> kopijaKlijenata;
        synchronized (klijenti) {
            kopijaKlijenata = new ArrayList<>(klijenti);
        }

        for (ObradaKlijentskihZahteva k : kopijaKlijenata) {
            k.prekini();
        }

        synchronized (klijenti) {
            klijenti.clear();
        }
    }

    public void ukloniKlijenta(ObradaKlijentskihZahteva klijent) {
        synchronized (klijenti) {
            klijenti.remove(klijent);
        }
    }

    public void zaustaviServer() {
        kraj = true;
        try {
            if (serverSoket != null && !serverSoket.isClosed()) {
                serverSoket.close();
            }
        } catch (IOException ex) {
            Logger.getLogger(Server.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
