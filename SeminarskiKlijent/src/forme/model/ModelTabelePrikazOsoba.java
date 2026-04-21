/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forme.model;

import domen.Mesto;
import domen.Osoba;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author mluki
 */
public class ModelTabelePrikazOsoba extends AbstractTableModel{

    private List<Osoba> listaOsoba = new ArrayList<>();
    private String[] kolone = {"id", "ime","prezime", "mesto"};

    public ModelTabelePrikazOsoba(List<Osoba> listaOsoba) {
        this.listaOsoba = listaOsoba;
    }

    
    
    @Override
    public int getRowCount() {
        return listaOsoba.size();
    }

    @Override
    public int getColumnCount() {
        return kolone.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Osoba o = listaOsoba.get(rowIndex);

        switch (columnIndex) {
            case 0:
                return o.getIdOsoba();
            case 1:
                return o.getIme();
            case 2:
                return o.getPrezime();
            case 3:
                return o.getMesto().getNaziv();
            default:
                return "N/A";
        }
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }
    
    public List<Osoba> getListaOsoba() {
        return listaOsoba;
    }

    public void setListaOsoba(List<Osoba> listaOsoba) {
        this.listaOsoba = listaOsoba;
    }

    public String[] getKolone() {
        return kolone;
    }

    public void setKolone(String[] kolone) {
        this.kolone = kolone;
    }
    public List<Osoba> pretrazi(String ime, String prezime, Mesto mesto) {
        List<Osoba> filtriranaListaOsoba = (List<Osoba>) listaOsoba.stream()
                .filter(p -> (ime == null || ime.isEmpty() || p.getIme().toLowerCase().contains(ime.toLowerCase())))
                .filter(p -> (prezime == null || prezime.isEmpty() || p.getPrezime().toLowerCase().contains(prezime.toLowerCase())))
                .filter(p -> (mesto == null || p.getMesto().equals(mesto))).collect(Collectors.toList());
        this.listaOsoba = filtriranaListaOsoba;
        fireTableDataChanged();
        return filtriranaListaOsoba;
    }
}
