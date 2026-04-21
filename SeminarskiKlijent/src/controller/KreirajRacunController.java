/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import coordinator.Coordinator;
import domen.Osoba;
import domen.Racun;
import domen.StavkaRacuna;
import domen.Usluga;
import domen.Zaposleni;
import forme.model.ModelTabeleIzabraneStavke;
import forme.racun.KreirajRacunForma;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import komunikacija.Komunikacija;

/**
 *
 * @author mluki
 */
public class KreirajRacunController {

    private final KreirajRacunForma krf;
    private Racun racun;
    List<StavkaRacuna> listaStavki = new ArrayList<>();

    public KreirajRacunController(KreirajRacunForma krf, Racun racun) {
        this.krf = krf;
        this.racun = racun;
    }

    public KreirajRacunController(KreirajRacunForma krf) {
        this.krf = krf;
        this.krf.setTitle("Kreiraj račun");
        this.krf.setLocationRelativeTo(null);
        addActionListeners();

    }

    private void addActionListeners() {
        krf.kreirajAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Zaposleni zaposleni = (Zaposleni) krf.getCmbZaposleni().getSelectedItem();
                Osoba osoba = (Osoba) krf.getCmbOsoba().getSelectedItem();
                if (osoba == null) {
                    JOptionPane.showMessageDialog(krf, "Sistem ne može da kreira račun", "Greška", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                LocalDateTime vreme = LocalDateTime.now();
                Racun r1 = new Racun(-1, vreme, 0, zaposleni, osoba);
                racun = Komunikacija.getInstance().kreirajRacun(r1);
                if (racun != null) {
                    JOptionPane.showMessageDialog(krf, "Sistem je kreirao račun", "Uspeh", JOptionPane.INFORMATION_MESSAGE);

                    krf.getCmbOsoba().setEnabled(false);
                    krf.getTxtKolicina().setEditable(true);
                    krf.getBtnKreiraj().setEnabled(false);
                    krf.getBtnDodaj().setEnabled(true);
                    krf.getBtnSacuvaj().setEnabled(true);
                    krf.getBtnObrisi().setEnabled(true);
                    krf.getCmbUsluga().setEnabled(true);
                    krf.getCmbZaposleni().setEnabled(false);
                } else {
                    JOptionPane.showMessageDialog(krf, "Sistem ne može da kreira račun", "Greška", JOptionPane.ERROR_MESSAGE);
                }

            }
        });
        krf.dodajStavkuAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int kolicina = 0;
                try {
                    kolicina = Integer.parseInt(krf.getTxtKolicina().getText());
                } catch (NumberFormatException e1) {
                    JOptionPane.showMessageDialog(krf, "Sistem ne može da doda stavku", "Greška", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Usluga usluga = (Usluga) krf.getCmbUsluga().getSelectedItem();
                double cena = usluga.getCena();
                double iznos = cena * kolicina;
                StavkaRacuna sr = new StavkaRacuna(racun, -1, usluga, cena, kolicina, iznos);
                if (listaStavki.contains(sr)) {
                    for (StavkaRacuna stavkaRacuna : listaStavki) {
                        if (stavkaRacuna.equals(sr)) {
                            stavkaRacuna.setKolicina(kolicina + stavkaRacuna.getKolicina());
                            stavkaRacuna.setIznos(iznos + stavkaRacuna.getIznos());
                            ModelTabeleIzabraneStavke model = (ModelTabeleIzabraneStavke) krf.getTblStavke().getModel();
                            model.fireTableDataChanged();
                        }
                    }
                } else {
                    listaStavki.add(sr);
                    ModelTabeleIzabraneStavke model = new ModelTabeleIzabraneStavke(listaStavki);
                    krf.getTblStavke().setModel(model);
                }
                double ukupnaCena = 0;
                for (StavkaRacuna stavkaRacuna : listaStavki) {
                    ukupnaCena += stavkaRacuna.getIznos();
                }
                krf.getjLabel6().setText("Ukupna cena: " + ukupnaCena);
                krf.getTxtKolicina().setText("");
                System.out.println(racun.getIdRacun());

            }
        });
        krf.obrisiStavkuAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red = krf.getTblStavke().getSelectedRow();
                if (red == -1) {
                    JOptionPane.showMessageDialog(krf, "Niste izabrali stavku za izbacivanje!", "Greška", JOptionPane.ERROR_MESSAGE);
                    krf.getTxtKolicina().setText("");
                    return;
                }
                ModelTabeleIzabraneStavke model = (ModelTabeleIzabraneStavke) krf.getTblStavke().getModel();
                StavkaRacuna sr = model.vratiStavku(red);
                model.izbaciStavku(sr);
                listaStavki.remove(sr);
                double ukupnaCena = 0;
                for (StavkaRacuna stavkaRacuna : listaStavki) {
                    ukupnaCena += stavkaRacuna.getIznos();
                }
                krf.getjLabel6().setText("Ukupna cena: " + ukupnaCena);
                krf.getTxtKolicina().setText("");
                System.out.println(racun.getIdRacun());

            }
        });
        krf.sacuvajAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (listaStavki.isEmpty()) {
                    JOptionPane.showMessageDialog(krf, "Sistem ne može da zapamti račun", "Greška", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                double ukupnaCena = 0;
                for (StavkaRacuna stavkaRacuna : listaStavki) {
                    ukupnaCena += stavkaRacuna.getIznos();
                    System.out.println(stavkaRacuna.getUsluga().getNaziv() + " " + stavkaRacuna.getIznos());

                }
                racun.setOsoba((Osoba) krf.getCmbOsoba().getSelectedItem());
                racun.setZaposleni((Zaposleni) krf.getCmbZaposleni().getSelectedItem());
                racun.setStavkeRacuna(listaStavki);
                racun.setUkupanIznos(ukupnaCena);
                try {
                    Komunikacija.getInstance().sacuvajRacun(racun);
                    JOptionPane.showMessageDialog(krf, "Sistem je zapamtio račun", "Uspeh", JOptionPane.INFORMATION_MESSAGE);
                    krf.dispose();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(krf, "Sistem ne može da zapamti račun", "Greška", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }

    private void pripremiKreirajFormu() {
        krf.getBtnDodaj().setEnabled(false);
        krf.getBtnObrisi().setEnabled(false);
        krf.getBtnSacuvaj().setEnabled(false);
        krf.getCmbOsoba().removeAllItems();
        krf.getCmbUsluga().removeAllItems();
        krf.getCmbZaposleni().removeAllItems();

        krf.getCmbUsluga().setEnabled(false);
        krf.getTxtKolicina().setEditable(false);

        krf.getCmbZaposleni().addItem(Coordinator.getInstance().getUlogovani());

        List<Osoba> osobe = Komunikacija.getInstance().ucitajOsobe();
        for (Osoba osoba : osobe) {
            krf.getCmbOsoba().addItem(osoba);
        }

        List<Usluga> stavke = Komunikacija.getInstance().ucitajUsluge();
        for (Usluga usluga : stavke) {
            krf.getCmbUsluga().addItem(usluga);
        }
        ModelTabeleIzabraneStavke model = new ModelTabeleIzabraneStavke();
        krf.getTblStavke().setModel(model);
    }

    private void pripremiPromeniFormu() {

    }

    public void otvoriFormu() {
        pripremiKreirajFormu();
        krf.setVisible(true);
    }

    public void otvoriFormu(Racun r) {

        racun = r;
        krf.getCmbZaposleni().addItem(Coordinator.getInstance().getUlogovani());

        List<Osoba> osobe = Komunikacija.getInstance().ucitajOsobe();
        for (Osoba osoba : osobe) {
            krf.getCmbOsoba().addItem(osoba);
        }

        List<Usluga> stavke = Komunikacija.getInstance().ucitajUsluge();
        for (Usluga usluga : stavke) {
            krf.getCmbUsluga().addItem(usluga);
        }
        ModelTabeleIzabraneStavke model = new ModelTabeleIzabraneStavke(r.getStavkeRacuna());
        listaStavki = r.getStavkeRacuna();
        krf.getTblStavke().setModel(model);
        pripremiPromeniFormu();
        krf.getCmbOsoba().setSelectedItem(r.getOsoba());
        krf.getCmbZaposleni().setSelectedItem(r.getZaposleni());
        krf.getBtnKreiraj().setEnabled(false);
        krf.setTitle("Izmena računa");
        krf.setVisible(true);
    }

}
