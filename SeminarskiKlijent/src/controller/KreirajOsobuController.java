/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import domen.Mesto;
import domen.Osoba;
import forme.osobe.KreirajOsobaForma;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author mluki
 */
public class KreirajOsobuController {

    private final KreirajOsobaForma kof;
    private Osoba osoba = null;

    public KreirajOsobuController(KreirajOsobaForma kof) {
        this.kof = kof;
        this.kof.setLocationRelativeTo(null);
        kof.setTitle("Ubaci osobu");
        addActionListeners();
    }

    private void addActionListeners() {
        kof.kreirajAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Mesto mesto = (Mesto) kof.getComboMesto().getSelectedItem();
                System.out.println(mesto.getIdMesto());
                osoba = new Osoba(-1, null, null, mesto);
                osoba = komunikacija.Komunikacija.getInstance().kreirajOsobu(osoba);
                if (osoba != null) {
                    JOptionPane.showMessageDialog(kof, "Sistem je kreirao osobu", "Uspeh", JOptionPane.INFORMATION_MESSAGE);
                    kof.getComboMesto().setEnabled(true);
                    kof.getTxtIme().setEditable(true);
                    kof.getTxtPrezime().setEditable(true);
                    kof.getBtnSacuvaj().setEnabled(true);
                    kof.getBtnKreiraj().setEnabled(false);
                    kof.getBtnKreiraj().setVisible(false);
                    kof.getTxtID().setText(osoba.getIdOsoba() + "");
                } else {
                    JOptionPane.showMessageDialog(kof, "Sistem ne može da kreira osobu", "Greška", JOptionPane.ERROR_MESSAGE);
                }
            }

        });
        kof.sacuvajAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Mesto mesto = (Mesto) kof.getComboMesto().getSelectedItem();
                String ime = kof.getTxtIme().getText();
                String prezime = kof.getTxtPrezime().getText();
                int id = osoba.getIdOsoba();
                if (ime.isEmpty() || prezime.isEmpty() || mesto == null) {
                    JOptionPane.showMessageDialog(
                            kof,
                            "Sistem ne može da zapamti osobu",
                            "Greška",
                            JOptionPane.ERROR_MESSAGE
                    );
                    return;
                }
                Osoba o = new Osoba(id, ime, prezime, mesto);
                try {
                    komunikacija.Komunikacija.getInstance().sacuvajOsobu(o);
                    JOptionPane.showMessageDialog(kof, "Sistem je zapamtio osobu", "Uspeh", JOptionPane.INFORMATION_MESSAGE);
                    kof.dispose();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(kof, "Sistem ne može da zapamti osobu", "Greška", JOptionPane.ERROR_MESSAGE);
                }
            }

        });
        kof.promeniAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int id = Integer.parseInt(kof.getTxtID().getText());
                String ime = kof.getTxtIme().getText().trim();
                String prezime = kof.getTxtPrezime().getText().trim();
                Mesto mesto = (Mesto) kof.getComboMesto().getSelectedItem();

                if (ime.isEmpty() || prezime.isEmpty() || mesto == null) {
                    JOptionPane.showMessageDialog(
                            kof,
                            "Sistem ne može da zapamti osobu",
                            "Greška",
                            JOptionPane.ERROR_MESSAGE
                    );
                    return;
                }

                Osoba o = new Osoba(id, ime, prezime, mesto);

                try {
                    komunikacija.Komunikacija.getInstance().sacuvajOsobu(o);
                    JOptionPane.showMessageDialog(kof, "Sistem je zapamtio osobu", "Uspeh", JOptionPane.INFORMATION_MESSAGE);
                    coordinator.Coordinator.getInstance().osveziFormuOsoba();
                    kof.dispose();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(kof, "Sistem ne može da zapamti osobu", "Greška", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        kof.izmenaAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                kof.getComboMesto().setEnabled(true);
                kof.getTxtPrezime().setEditable(true);
                kof.getTxtIme().setEditable(true);
                kof.getBtnObrisi().setVisible(false);
                kof.getBtnObrisi().setEnabled(false);
                kof.getBtnPromeni().setVisible(true);
                kof.getBtnPromeni().setEnabled(true);
            }
        });
        kof.obrisiAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    komunikacija.Komunikacija.getInstance().obrisiOsobu(osoba);
                    JOptionPane.showMessageDialog(kof, "Sistem je obrisao osobu", "Uspeh!", JOptionPane.INFORMATION_MESSAGE);
                    coordinator.Coordinator.getInstance().osveziFormuOsoba();
                    kof.dispose();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(kof, "Sistem ne može da obriše osobu", "Greška!", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }

    public void otvoriFormu() {
        pripremiFormu();
        kof.setVisible(true);
        System.out.println("obica");
    }

    public void otvoriFormu(Osoba o) {
        this.osoba = o;
        pripremiFormuIzmena();
        kof.setVisible(true);
        System.out.println("slozena");

    }

    private void pripremiFormu() {
        kof.getComboMesto().removeAllItems();
        kof.getComboMesto().setEnabled(false);
        kof.getBtnPromeni().setVisible(false);
        kof.getBtnPromeni().setEnabled(true);
        kof.getBtnSacuvaj().setEnabled(false);
        kof.getBtnObrisi().setEnabled(false);
        kof.getBtnObrisi().setVisible(false);
        kof.getBtnIzmena().setEnabled(false);
        kof.getBtnIzmena().setVisible(false);

        List<Mesto> listaMesta = komunikacija.Komunikacija.getInstance().vratiMesta();
        for (Mesto mesto : listaMesta) {
            System.out.println(mesto.getIdMesto());
            kof.getComboMesto().addItem(mesto);
        }
    }

    private void pripremiFormuIzmena() {
        kof.getComboMesto().removeAllItems();
        kof.getComboMesto().setEnabled(false);
        kof.getTxtPrezime().setEditable(false);
        kof.getTxtIme().setEditable(false);
        kof.getBtnPromeni().setVisible(false);
        kof.getBtnPromeni().setEnabled(false);
        kof.getBtnSacuvaj().setVisible(false);
        kof.getBtnSacuvaj().setEnabled(false);
        kof.getBtnKreiraj().setEnabled(false);
        kof.getBtnKreiraj().setVisible(false);

        List<Mesto> listaMesta = komunikacija.Komunikacija.getInstance().vratiMesta();
        for (Mesto mesto : listaMesta) {
            System.out.println(mesto.getIdMesto());
            kof.getComboMesto().addItem(mesto);
        }

        kof.getTxtID().setText(osoba.getIdOsoba() + "");
        kof.getTxtIme().setText(osoba.getIme());
        kof.getTxtPrezime().setText(osoba.getPrezime());
        kof.getComboMesto().setSelectedItem(osoba.getMesto());

    }
}
