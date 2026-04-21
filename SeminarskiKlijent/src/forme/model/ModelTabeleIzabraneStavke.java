/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forme.model;

import domen.StavkaRacuna;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author mluki
 */
public class ModelTabeleIzabraneStavke extends AbstractTableModel{
    
    private List<StavkaRacuna> lista = new ArrayList<>();
    private String[] kolone = {"Naziv","Kolicina","Cena","Iznos"};

    public ModelTabeleIzabraneStavke() {
    }

    public ModelTabeleIzabraneStavke(List<StavkaRacuna> lista) {
        this.lista = lista;
    }
    
    

    @Override
    public int getRowCount() {
        return lista.size();
    }

    @Override
    public int getColumnCount() {
        return kolone.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        StavkaRacuna sr = lista.get(rowIndex);
        switch(columnIndex){
            case 0:
                return sr.getUsluga().getNaziv();
            case 1:
                return sr.getKolicina();
            case 2:
                return sr.getCena();
            case 3:
                return sr.getIznos();
            default:
                return "N/A";
        }
        
    }
    
    @Override
    public String getColumnName(int column){
        return kolone[column];
    }

    public List<StavkaRacuna> getLista() {
        return lista;
    }

    public void setLista(List<StavkaRacuna> lista) {
        this.lista = lista;
    }
    
    public void dodajStavku(StavkaRacuna sr){
        lista.add(sr);
        fireTableDataChanged();
    }
    public StavkaRacuna vratiStavku(int red) {
        if (red >= 0 && red < lista.size()) {
            return lista.get(red);
        }
        return null;
    }
    public void izbaciStavku(StavkaRacuna sr){
        lista.remove(sr);
        fireTableDataChanged();
    }
}
