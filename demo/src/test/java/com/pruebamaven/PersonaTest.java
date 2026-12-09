package com.pruebamaven;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class PersonaTest {
    @Test
    void testFromString() {
        String cadena="60.0,150,Paco";
        Persona p=Persona.fromString(cadena);
        assertNotNull(p);
        assertEquals(60.0, p.getPeso());

    }
    @Test
    void testFromString_exception(){
        String cadena="";
        assertThrows(IllegalArgumentException.class,()-> Persona.fromString(cadena));
    }
}
