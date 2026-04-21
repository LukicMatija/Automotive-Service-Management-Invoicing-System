/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import coordinator.Coordinator;
import domen.Zaposleni;
import forme.LoginForma;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import komunikacija.Komunikacija;

/**
 *
 * @author mluki
 */
public class LoginController {
    private final LoginForma lf;

    public LoginController(LoginForma lf) {
        this.lf = lf;
        this.lf.setLocationRelativeTo(null);
        lf.setTitle("Login forma");
        lf.setResizable(false);
        addActionListeners();
    }

    private void addActionListeners() {
        lf.loginAddActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    komunikacija.Komunikacija.getInstance().konekcija();
                } catch (Exception ee) {
                    JOptionPane.showMessageDialog(lf, "Ne može da se otvori glavna forma i meni", "Greska", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                String username = lf.getTxtUser().getText().trim();
                String password = String.valueOf(lf.getTxtPass().getPassword()).trim();
                if (username.isEmpty() || password.isEmpty()) {
                    JOptionPane.showMessageDialog(lf,
                            "Korisničko ime i šifra moraju biti uneti.",
                            "Greška",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }
                Zaposleni ulogovani = Komunikacija.getInstance().login(username, password);
                
                if (ulogovani != null) {
                    Coordinator.getInstance().setUlogovani(ulogovani);
                    JOptionPane.showMessageDialog(lf, "Korisničko ime i šifra su ispravni", "Uspeh", JOptionPane.INFORMATION_MESSAGE);
                    Coordinator.getInstance().otvoriGlavnuEkranskuFormu();
                    lf.dispose();
                } else {
                    JOptionPane.showMessageDialog(lf, "Korisničko ime i šifra nisu ispravni", "Greška", JOptionPane.ERROR_MESSAGE);
                }
                
            }
            
        });
    }
    public void otvoriFormu() {
        lf.setVisible(true);
    }
}
