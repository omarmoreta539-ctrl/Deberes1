/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author AMARU
 */
public class Main {

    private static Object Pro1;

    public static void main(String[] srgs) {
        Provedor p1 = new Provedor();
        p1.id = 1;
        p1.nombre = "Carlos Méndez";
        p1.empresa = "TechSupplies S.A.";
        p1.telefono = "0991234567";
        p1.correo = "carlos.mendez@techsupplies.com";

        Provedor p2 = new Provedor();
        p2.id = 2;
        p2.nombre = "Ana Torres";
        p2.empresa = "Distribuidora Norte";
        p2.telefono = "0987654321";
        p2.correo = "ana.torres@distnorte.com";

        Provedor p3 = new Provedor();
        p3.id = 3;
        p3.nombre = "Luis Paredes";
        p3.empresa = "Importaciones del Pacífico";
        p3.telefono = "0976543210";
        p3.correo = "lparedes@impacpacifico.ec";

        Provedor p4 = new Provedor();
        p4.id = 4;
        p4.nombre = "Mariana Gutiérrez";
        p4.empresa = "Soluciones Industriales Cía.";
        p4.telefono = "0965432109";
        p4.correo = "m.gutierrez@solindustrial.com";

        Provedor p5 = new Provedor();
        p5.id = 5;
        p5.nombre = "Roberto Vega";
        p5.empresa = "Comercial Andina";
        p5.telefono = "0954321098";
        p5.correo = "rvega@comercialandina.ec";

    }
}
