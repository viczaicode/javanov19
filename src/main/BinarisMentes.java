
package main;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Karakter;
import model.Targy;

public class BinarisMentes {

    private Karakter karakter;
    byte Tordai_Levente = 1;
    
    public static void main(String[] args) {
        BinarisMentes prg = new BinarisMentes();
        prg.letrehozas();
        prg.mentes();
        
        /* Kikapcsolom a gépet */
        prg.betoltes();
    }

    private void letrehozas() {
        karakter = new Karakter("Kübli","Harcos", 1);
        karakter.felvesz(new Targy("Fejsze"));
    }
    
    public void mentes() {
        try (FileOutputStream fajlKi = new FileOutputStream("karakter.bin");
            ObjectOutputStream objKi = new ObjectOutputStream(fajlKi);) {
            
            objKi.writeObject(karakter);
            
            
            
        } catch (FileNotFoundException ex) {
            
            Logger.getLogger(BinarisMentes.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(BinarisMentes.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            /* mindig lefut */
            System.out.println("mentés után:");
            System.out.println(karakter.toString());
            System.out.println("Kikapcsolás után:");
            karakter = null;
            System.out.println(karakter);
        }
    }

    private void betoltes() {
        try (FileInputStream fajlBe = new FileInputStream("karakter.bin");
            ObjectInputStream objBe = new ObjectInputStream(fajlBe);) {
            
            karakter = (Karakter) objBe.readObject();
            //Object beKarakter = objBe.readObject();
            System.out.println("betöltés után:");
            System.out.println(karakter);
            System.out.println("Kikapcsolás után:");
            
            
            
        } catch (FileNotFoundException ex) {
            
            Logger.getLogger(BinarisMentes.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(BinarisMentes.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(BinarisMentes.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            /* mindig lefut */
        }
    }

    
}
