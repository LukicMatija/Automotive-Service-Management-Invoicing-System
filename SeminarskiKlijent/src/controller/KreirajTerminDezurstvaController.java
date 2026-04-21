/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import coordinator.Coordinator;
import domen.TerminDezurstva;
import forme.termindezurstva.KreirajTerminDezurstvaForma;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javax.swing.JOptionPane;

/**
 *
 * @author mluki
 */
public class KreirajTerminDezurstvaController {
    public final KreirajTerminDezurstvaForma ktdf;
    final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy, HH:mm");

    public KreirajTerminDezurstvaController(KreirajTerminDezurstvaForma ktdf) {
        this.ktdf = ktdf;
        ktdf.setTitle("Dodaj TerminDezurstva");
        this.ktdf.setLocationRelativeTo(null);
        addActionListeners();
    }

    private void addActionListeners() {
        ktdf.sacuvajAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String vremePocetkaText = ktdf.getTxtPocetak().getText();
                String vremeZavrsetkaText = ktdf.getVremeZavrsetka().getText();
                LocalDateTime vremePocetka;
                LocalDateTime vremeZavrsetka;
                try {
                    vremePocetka = LocalDateTime.parse(vremePocetkaText, formatter);
                    vremeZavrsetka = LocalDateTime.parse(vremeZavrsetkaText, formatter);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(ktdf, "Neispravan format datuma i vremena!", "Greška", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if(vremePocetka.isAfter(vremeZavrsetka)){
                    JOptionPane.showMessageDialog(ktdf, "Vreme početka mora biti pre vremena završetka", "Greška", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                TerminDezurstva td = new TerminDezurstva(-1, vremePocetka, vremeZavrsetka);
                try {
                    komunikacija.Komunikacija.getInstance().kreirajTerminDezurstva(td);
                    JOptionPane.showMessageDialog(ktdf, "Sistem je zapamtio termin dežurstva", "Uspeh", JOptionPane.INFORMATION_MESSAGE);
                    ktdf.dispose();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(ktdf, "Sistem ne može da zapamti termin dežurstva", "Greška", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }
    public void otvoriFormu(){
        ktdf.setVisible(true);
    }
}
