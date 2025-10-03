/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package poo;

/**
 *
 * @author Hp Core i7
 */
public class Garaje {

    private int capacidad;
    private Carro[] espacios;
    private int index;

    public Garaje(int capacidad) {
        this.capacidad = capacidad;
        this.espacios = new Carro[capacidad];
    }

    //aparcar carro
    public void aparcarCarro(Carro carro) {
        if (index < capacidad) {
            this.espacios[index++] = carro;
            System.out.printf("Aparcando %s-%s\n", carro.getMarca(), this.capacidad);
        } else {
            System.err.printf("Garaje lleno %d\n", this.capacidad);
        }
    }

    //listar carros()
    public void listar() {

        for (Carro espacio : espacios) {
            System.out.printf("%s[%s]\n", espacio.getMarca(), espacio.getModelo());
        }
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    }

}
