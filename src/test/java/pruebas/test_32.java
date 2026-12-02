/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package pruebas;

import static com.mycompany.act1_32.Act1_32.dia_laboral;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author tomas
 */
public class test_32 {
    
    public test_32() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    @Test
    public void Luenes_true() {
        assertEquals(dia_laboral("Lunes"), true);
    }

    @Test
    public void Lunes_false() {
        assertEquals(dia_laboral("pepe"), false);
    }

    @Test
    public void Martes_true() {
        assertEquals(dia_laboral("Martes"), true);
    }

    @Test
    public void Martes_false() {
        assertEquals(dia_laboral("AMsastes"), false);
    }

    @Test
    public void Miercoles_true() {
        assertEquals(dia_laboral("Miercoles"), true);
    }

    @Test
    public void Miercoles_false() {
        assertEquals(dia_laboral("mIERCOLES"), false);
    }

    @Test
    public void Jueves_true() {
        assertEquals(dia_laboral("Jueves"), true);
    }

    @Test
    public void Jueves_false() {
        assertEquals(dia_laboral("JUEVES"), false);
    }

    @Test
    public void Viernes_true() {
        assertEquals(dia_laboral("Viernes"), true);
    }

    @Test
    public void Viernes_false() {
        assertEquals(dia_laboral("ViEres"), false);
    }

    @Test
    public void Sabado_false() {
        assertEquals(dia_laboral("Sabado"), false);
    }

    @Test
    public void Domingo_false() {
        assertEquals(dia_laboral("Domingo"), false);
    }

    @Test
    public void Default_false() {
        assertEquals(dia_laboral("Oliver, ponme un 10 :)"), false);
    }
}
