/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package komunikacija;

import java.io.EOFException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.net.Socket;
import java.net.SocketException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author mluki
 */
public class Primalac {

    private Socket socket;

    public Primalac(Socket socket) {
        this.socket = socket;
    }

    public Socket getSocket() {
        return socket;
    }

    public void setSocket(Socket socket) {
        this.socket = socket;
    }

    public Object primi() {
        try {
            ObjectInputStream ois = new ObjectInputStream(socket.getInputStream());
            return ois.readObject();
        } catch (SocketException e) {
            if (e.getMessage().contains("Connection reset")) {
                System.out.println("Klijent je zatvorio konekciju!");
                return null;
            } else {
                try {
                    throw e;
                } catch (SocketException ex) {
                    Logger.getLogger(Primalac.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        } catch (EOFException e) {
            System.out.println("Кlijent se iskljucio!");
            return null;
        } catch (IOException ex) {
            Logger.getLogger(Primalac.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(Primalac.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }
}
