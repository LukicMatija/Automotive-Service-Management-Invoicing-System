/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import domen.Mesto;
import domen.Osoba;
import forme.model.ModelTabelePrikazOsoba;
import forme.osobe.PrikazOsobaForma;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author mluki
 */
public class PrikazOsobaController {

    private final PrikazOsobaForma pof;

    public PrikazOsobaController(PrikazOsobaForma pof) {
        this.pof = pof;
        this.pof.setResizable(false);
        this.pof.setLocationRelativeTo(null);
        this.pof.setTitle("Prikaz osoba");
        addActionListeners();
    }

    private void addActionListeners() {
        pof.pretraziAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String ime = pof.getTxtIme().getText().trim();
                String prezime = pof.getTxtPrezime().getText().trim();
                Mesto mesto = (Mesto) pof.getComboMesto().getSelectedItem();

                

                List<Osoba> listaOsoba = komunikacija.Komunikacija.getInstance().ucitajOsobe();
                ModelTabelePrikazOsoba mtpo = new ModelTabelePrikazOsoba(listaOsoba);
                pof.getTblOsobe().setModel(mtpo);
                List<Osoba> rezultat = mtpo.pretrazi(ime, prezime, mesto);

                if (rezultat.isEmpty()) {
                    JOptionPane.showMessageDialog(pof,
                            "Sistem ne može da nađe osobe po zadatim kriterijumima.",
                            "Greška",
                            JOptionPane.ERROR_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(pof,
                            "Sistem je našao osobe po zadatim kriterijumima.",
                            "Uspeh",
                            JOptionPane.INFORMATION_MESSAGE);
                }

            }

        });
        pof.promeniAddActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                int red = pof.getTblOsobe().getSelectedRow();

                if (red != -1) {
                    ModelTabelePrikazOsoba mtpo = (ModelTabelePrikazOsoba) pof.getTblOsobe().getModel();
                    Osoba o = mtpo.getListaOsoba().get(red);

                    JOptionPane.showMessageDialog(pof, "Sistem je našao osobu", "Uspeh", JOptionPane.INFORMATION_MESSAGE);

                    coordinator.Coordinator.getInstance().otvoriPromeniOsobuFormu(o);

                } else {
                    JOptionPane.showMessageDialog(pof, "Sistem ne može da nađe osobu", "Greška!", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        pof.resetAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pripremiFormu();
            }
        });
        
    }

    public void otvoriFormu() {
        pripremiFormu();
        pof.setVisible(true);
    }

    public void pripremiFormu() {
        pof.getComboMesto().removeAllItems();
        pof.getTxtIme().setText("");
        pof.getTxtPrezime().setText("");
        pof.getComboMesto().addItem(null);
        List<Mesto> listaMesta = komunikacija.Komunikacija.getInstance().vratiMesta();
        for (Mesto mesto : listaMesta) {
            pof.getComboMesto().addItem(mesto);
        }

        List<Osoba> listaOsoba = komunikacija.Komunikacija.getInstance().ucitajOsobe();
        ModelTabelePrikazOsoba mtpo = new ModelTabelePrikazOsoba(listaOsoba);
        pof.getTblOsobe().setModel(mtpo);
    }

    public void osveziFormu() {
        pripremiFormu();
    }
}
