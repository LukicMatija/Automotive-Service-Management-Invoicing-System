/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forme.model;

import domen.Osoba;
import domen.Racun;
import domen.Usluga;
import domen.Zaposleni;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author mluki
 */
public class ModelTabelePrikazRacuna extends AbstractTableModel {
    private List<Racun> listaRacuna = new ArrayList<>();
    private String[] kolone = {"Ime zaposlenog", "Prezime zaposlenog","Datum","Ime osobe", "Prezime osobe", "Ukupan iznos"};
    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy, HH:mm");

    public ModelTabelePrikazRacuna(List<Racun> listaRacuna) {
        this.listaRacuna = listaRacuna;
    }
    
    
    @Override
    public int getRowCount() {
        return listaRacuna.size();
    }

    @Override
    public int getColumnCount() {
        return kolone.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Racun r = listaRacuna.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return r.getZaposleni().getIme();
            case 1:
                return r.getZaposleni().getPrezime();
            case 2:
                if (r.getVremeIzdavanja() != null) {
                    return r.getVremeIzdavanja().format(formatter);
                }
                return "";
            case 3:
                return r.getOsoba().getIme();
            case 4:
                return r.getOsoba().getPrezime();
            case 5:
                return r.getUkupanIznos();
            default:
                throw new AssertionError();
        }
    }
    
    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }

    public List<Racun> getListaRacuna() {
        return listaRacuna;
    }

    public void setListaRacuna(List<Racun> listaRacuna) {
        this.listaRacuna = listaRacuna;
    }
    
    public List<Racun> pretrazi(LocalDateTime vremeIzdavanja, Zaposleni zaposleni, Osoba osoba, Usluga usluga, double iznos) {
        System.out.println(osoba);
        System.out.println(zaposleni);
        List<Racun> filtrirani = listaRacuna.stream()
                .filter(r -> vremeIzdavanja == null || r.getVremeIzdavanja().isAfter(vremeIzdavanja))
                .filter(r -> zaposleni == null || r.getZaposleni().equals(zaposleni))
                .filter(r -> osoba == null || r.getOsoba().equals(osoba))
                .filter(r -> usluga == null || r.getStavkeRacuna().stream().anyMatch(s -> s.getUsluga().equals(usluga)))
                .filter(r -> iznos <= 0 || r.getStavkeRacuna().stream().anyMatch(s -> s.getIznos()>= iznos))
                .collect(Collectors.toList());
        this.listaRacuna = filtrirani;
        fireTableDataChanged();
        return filtrirani;
    }
    
    
    
}
