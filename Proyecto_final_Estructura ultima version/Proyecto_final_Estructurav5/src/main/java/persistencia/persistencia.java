/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;

import datos.Grafomulti;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import datos.Capitales;

/**
 *
 * @author pertu1019
 */
public class persistencia {
    public void guardar(Capitales archivo) throws IOException {
        ObjectOutputStream salida = new ObjectOutputStream(new FileOutputStream("Capitales.obj"));
        salida.writeObject(archivo);
        salida.close();
    }

    public static Capitales cargar() throws IOException, ClassNotFoundException {
        ObjectInputStream entrada = new ObjectInputStream(new FileInputStream("capitales.obj"));
        Capitales capitales = (Capitales) entrada.readObject();
        entrada.close();
        return capitales;
    }
}
