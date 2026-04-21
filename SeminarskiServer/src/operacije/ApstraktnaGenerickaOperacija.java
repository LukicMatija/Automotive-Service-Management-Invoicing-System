/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije;

import java.sql.SQLException;
import repository.Repository;
import repository.db.DbRepository;
import repository.db.gen.DbRepositoryGeneric;

/**
 *
 * @author mluki
 */
public abstract class ApstraktnaGenerickaOperacija {
     protected final Repository broker;

    public ApstraktnaGenerickaOperacija() {
        this.broker = new DbRepositoryGeneric();
    }

    public final void izvrsi(Object obj, String kljuc) throws Exception {
        try {
            preduslovi(obj);
            zapocniTransakciju();
            izvrsiOperaciju(obj, kljuc);
            potvrdiTransakciju();
        } catch (SQLException e) {
            ponistiTransakciju();
            throw e;
        }
    }

    protected abstract void preduslovi(Object param) throws Exception;

    protected abstract void izvrsiOperaciju(Object param, String kljuc) throws Exception;

    private void zapocniTransakciju() throws Exception {
        ((DbRepository) broker).connect();
    }

    private void potvrdiTransakciju() throws Exception {
        ((DbRepository) broker).commit();
    }

    private void ponistiTransakciju() throws Exception {
        ((DbRepository) broker).rollback();
    }

    private void ugasiKonekciju() throws Exception {
        ((DbRepository) broker).disconnect();
    }
}
