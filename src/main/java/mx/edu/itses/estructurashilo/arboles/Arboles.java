/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package mx.edu.itses.estructurashilo.arboles;

import Clases.Nodo;

/**
 *
 * @author ferlo
 */
public class Arboles {

    public static void main(String[] args) {
        Nodo raiz = new Nodo("Maria Martín");
        
        
        
        Nodo a = new Nodo("Pablo");
        Nodo b = new Nodo("Socorro");
        Nodo c = new Nodo("Miguel");
        Nodo d = new Nodo("Modesto");
        Nodo e = new Nodo("Rosalba");
        Nodo f = new Nodo("Cecilia");
        Nodo g = new Nodo("Martín");
        Nodo h = new Nodo("Victor");
        Nodo i = new Nodo("Guadalupe");
        Nodo j = new Nodo("Lola");
        Nodo k = new Nodo("Olga");
        
        //conectar nodos
        
        raiz.agregarHijo(a);
        raiz.agregarHijo(b);
        raiz.agregarHijo(c);
        raiz.agregarHijo(d);
        raiz.agregarHijo(e);
        raiz.agregarHijo(f);
        raiz.agregarHijo(g);
        raiz.agregarHijo(h);
        raiz.agregarHijo(i);
        raiz.agregarHijo(j);
        raiz.agregarHijo(k);
        
        //dentro de carpeta fotos 2 imagenes
        

        //Pablo
        a.agregarHijo(new Nodo("Jimena"));
        a.agregarHijo(new Nodo ("Andrea"));
        a.agregarHijo(new Nodo ("Juan Pablo"));
        a.agregarHijo(new Nodo ("Alexa"));
        
        //socorro
        b.agregarHijo(new Nodo ("Eduardo"));
        b.agregarHijo(new Nodo ("Sofia"));
        
        //Miguel
        c.agregarHijo(new Nodo ("Marcos"));
        c.agregarHijo(new Nodo ("Fernando"));
        c.agregarHijo(new Nodo ("Oscar"));
        
        //Modesto
        d.agregarHijo(new Nodo ("Karen"));
        d.agregarHijo(new Nodo ("Viry"));
        
        //Rosalba
        
        e.agregarHijo(new Nodo ("Carlos"));
        e.agregarHijo(new Nodo ("Jesus"));
        e.agregarHijo(new Nodo ("Katy"));
        e.agregarHijo(new Nodo ("Paloma"));

        //Cecilia
        f.agregarHijo(new Nodo ("Cesar"));
        f.agregarHijo(new Nodo ("Luis"));
        
        //Martín
        
        g.agregarHijo(new Nodo ("Ruben"));
        g.agregarHijo(new Nodo ("Andres"));
        g.agregarHijo(new Nodo ("Yocelin"));
        
        //Victor
        
        h.agregarHijo(new Nodo ("Abigail"));
        h.agregarHijo(new Nodo ("Alejandro"));
        h.agregarHijo(new Nodo ("Zayra"));
        h.agregarHijo(new Nodo ("Emanuel"));

        //Olga
        k.agregarHijo(new Nodo ("Teresa"));
        k.agregarHijo(new Nodo ("Toño"));

        
        
        //estructura
        raiz.imprimirHijos("#");
    }
}
