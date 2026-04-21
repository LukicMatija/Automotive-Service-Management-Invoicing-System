/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import coordinator.Coordinator;
import domen.Zaposleni;
import forme.GlavnaEkranskaForma;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JFrame;

/**
 *
 * @author mluki
 */
public class GlavnaEkranskaFormaController {
    
    Zaposleni ulogovani;
    private GlavnaEkranskaForma gef;
    
    public GlavnaEkranskaFormaController(GlavnaEkranskaForma gef) {
        this.gef = gef;
        this.gef.setLocationRelativeTo(null);
        ulogovani = Coordinator.getInstance().getUlogovani();
        this.gef.getLblUlogovani().setText("Dobrodošao, " + ulogovani.getIme() + " " + ulogovani.getPrezime());
        gef.setTitle("Glavna ekranska forma");
        addActionListeners();
    }
    
    public void otvoriFormu() {
        ulogovani = coordinator.Coordinator.getInstance().getUlogovani();
        String ime = ulogovani.getIme();
        String prezime = ulogovani.getPrezime();
        gef.setVisible(true);
    }

    public GlavnaEkranskaForma getGef() {
        return gef;
    }
    

    private void addActionListeners() {
        gef.kreirajOsobuAddActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                Coordinator.getInstance().otvoriKreirajOsobuFormu();
            }
            
        });
        
        gef.prikaziOsobuAddActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                Coordinator.getInstance().otvoriPrikazOsobuFormu();
            }
            
        });
        
        gef.kreirajRacunAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Coordinator.getInstance().otvoriKreirajRacunFormu();
            }
        });
        
        gef.prikaziRacunAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Coordinator.getInstance().otvoriPrikazRacunaFormu();
            }
        });
        gef.kreirajTerminAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Coordinator.getInstance().otvoriKreirajTerminDezurstvaFormu();
            }
        });
    }
}
