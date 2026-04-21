/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import domen.Osoba;
import domen.Racun;
import domen.StavkaRacuna;
import domen.Usluga;
import domen.Zaposleni;
import forme.model.ModelTabelePrikazRacuna;
import forme.model.ModelTabelePrikazStavkiRacuna;
import forme.racun.PrikazRacunaForma;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import komunikacija.Komunikacija;

/**
 *
 * @author mluki
 */
public class PrikaziRacunController {

    private final PrikazRacunaForma prf;

    public PrikaziRacunController(PrikazRacunaForma prf) {
        this.prf = prf;
        this.prf.setLocationRelativeTo(null);
        this.prf.setTitle("Prikaz računa");
        addActionListeners();
    }

    private void addActionListeners() {
        prf.pretraziAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                LocalDateTime vremeIzdavanja = null;
                if (!prf.getTxtDatum().getText().trim().isEmpty()) {
                    String vremeIzdavanjaText = prf.getTxtDatum().getText().trim();

                    if (!vremeIzdavanjaText.isEmpty()) {
                        try {
                            vremeIzdavanja = LocalDateTime.parse(vremeIzdavanjaText, DateTimeFormatter.ofPattern("dd.MM.yyyy, HH:mm"));
                        } catch (Exception ex) {
                            JOptionPane.showMessageDialog(prf, "Neispravan format. Očekivani format: dd.MM.yyyy, HH:mm", "Greška!", JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                    }
                }

                Zaposleni zaposleni = (Zaposleni) prf.getCmbZaposleni().getSelectedItem();
                Osoba osoba = (Osoba) prf.getCmbOsoba().getSelectedItem();
                Usluga usluga = (Usluga) prf.getCmbUsluga().getSelectedItem();
                String iznosS = prf.getTxtIznos().getText().trim();
                int iznos = 0;
                if (!iznosS.isEmpty()) {
                    try {
                        iznos = Integer.parseInt(iznosS);
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(prf, "Cena mora biti ceo broj!", "Greška!", JOptionPane.ERROR_MESSAGE);
                        return;

                    }
                }
                if (iznos < 0) {
                    JOptionPane.showMessageDialog(prf, "Iznos mora biti pozitivan", "Greška!", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                List<Racun> listaRacuna = Komunikacija.getInstance().ucitajRacune();
                ModelTabelePrikazRacuna model = new ModelTabelePrikazRacuna(listaRacuna);
                prf.getTblRacuni().setModel(model);
                List<Racun> listaRacuna1 = model.pretrazi(vremeIzdavanja, zaposleni, osoba, usluga, iznos);
                if (!listaRacuna1.isEmpty()) {
                    JOptionPane.showMessageDialog(prf,
                            "Sistem je našao račune po zadatim kriterijumima.",
                            "Uspeh",
                            JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(prf,
                            "Sistem ne može da nađe račune po zadatim kriterijumima.",
                            "Greška",
                            JOptionPane.ERROR_MESSAGE);
                }

            }
        });
        prf.getTblRacuni().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int red = prf.getTblRacuni().getSelectedRow();
                if (red != -1) {
                    ModelTabelePrikazRacuna mtpr = (ModelTabelePrikazRacuna) prf.getTblRacuni().getModel();
                    Racun racun = mtpr.getListaRacuna().get(red);
                    List<StavkaRacuna> listaStavki = racun.getStavkeRacuna();
                    System.out.println("LISTA STAVKI:::::"+ listaStavki);
                    ModelTabelePrikazStavkiRacuna mtpsr = new ModelTabelePrikazStavkiRacuna(listaStavki);
                    prf.getTblStavke().setModel(mtpsr);
                }
            }
            
        });
        prf.resetAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pripremiFormu();
            }
        });
        prf.promeniAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red = prf.getTblRacuni().getSelectedRow();

                if (red != -1) {
                    ModelTabelePrikazRacuna mtpr = (ModelTabelePrikazRacuna) prf.getTblRacuni().getModel();
                    Racun r = mtpr.getListaRacuna().get(red);

                    JOptionPane.showMessageDialog(prf, "Sistem je našao račun", "Uspeh", JOptionPane.INFORMATION_MESSAGE);

                    coordinator.Coordinator.getInstance().otvoriPromeniRacunFormu(r);

                } else {
                    JOptionPane.showMessageDialog(prf, "Sistem ne može da nađe račun", "Greška!", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }

    public void otvoriFormu() {
        pripremiFormu();
        prf.setVisible(true);
    }

    private void pripremiFormu() {
        prf.getCmbOsoba().removeAllItems();
        prf.getCmbUsluga().removeAllItems();
        prf.getCmbZaposleni().removeAllItems();
        List<Racun> listaRacuna = Komunikacija.getInstance().ucitajRacune();
        List<Osoba> listaOsoba = Komunikacija.getInstance().ucitajOsobe();
        prf.getCmbOsoba().addItem(null);
        prf.getCmbUsluga().addItem(null);
        for (Racun racun : listaRacuna) {
            if (!postoji(prf.getCmbZaposleni(), racun.getZaposleni())) {
                prf.getCmbZaposleni().addItem(racun.getZaposleni());
            }
        }
        for (Osoba osoba : listaOsoba) {
            prf.getCmbOsoba().addItem(osoba);
        }
        List<Usluga> listaUsluga = Komunikacija.getInstance().ucitajUsluge();
        for (Usluga usluga : listaUsluga) {
            prf.getCmbUsluga().addItem(usluga);
        }
        ModelTabelePrikazRacuna model = new ModelTabelePrikazRacuna(listaRacuna);
        prf.getTblRacuni().setModel(model);
        ModelTabelePrikazStavkiRacuna model1 = new ModelTabelePrikazStavkiRacuna();
        prf.getTblStavke().setModel(model1);
        

    }

    private boolean postoji(JComboBox<Zaposleni> comboBox, Zaposleni item) {
        for (int i = 0; i < comboBox.getItemCount(); i++) {
            if (comboBox.getItemAt(i).equals(item)) {
                return true;
            }
        }
        return false;
    }
}
