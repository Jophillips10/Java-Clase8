package pa.gob.dntic.clase_8;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

public class TareaTest {

    private CalculadoraDePrioridad cal;

    @BeforeEach
    void setUp(){
        cal = new CalculadoraDePrioridad();
    }

    @Test
    void Test_Calculadora_Prioridad_Retorna_3() throws Exception {
        int resp = cal.prioridad("Incidente",3,false);
        assertEquals(3,resp);
    }

    @Test
    void Test_Calculadora_Prioridad_Retorna2() throws Exception {
        int resp = cal.prioridad("Cambio",1,false);
        assertEquals(2,resp);
    }

    @Test
    void Test_Calculadora_Prioridad_Retorna1() throws Exception {
        int resp = cal.prioridad("Solicitud",1,false);
        assertEquals(1,resp);
    }

    @Test
    void Test_Calculadora_Prioridad_Retorna3() throws Exception {
        int resp = cal.prioridad("Incidente",5,false);
        assertEquals(3,resp);
    }

    @Test
    void Test_Calculadora_Prioridad_Retorna4() throws Exception {
        int resp = cal.prioridad("Incidente",6,false);
        assertEquals(4,resp);
    }

    @Test
    void casoCritico() throws Exception {
        int resp = cal.prioridad("Cambio",1,true);
        assertEquals(5,resp);
    }

    @Test
    void Test_Calculadora_Prioridad_Lambda() throws Exception {
        assertThrows(IllegalArgumentException.class, () -> cal.prioridad("Incidente", -1, false));
    }


    // prueba del metodo nivel

    @Test
    void pruebaNivel5() throws Exception {
        String nivel = cal.nivel(5);
        assertEquals("Urgente",nivel);
    }

    @Test
    void pruebaNivel4() throws Exception {
        String nivel = cal.nivel(4);
        assertEquals("Alta",nivel);
    }

    @Test
    void pruebaNivel3() throws Exception {
        String nivel = cal.nivel(3);
        assertEquals("Media",nivel);
    }

    @Test
    void pruebaNivel2() throws Exception {
        String nivel = cal.nivel(2);
        assertEquals("Baja",nivel);
    }

    @Test
    void pruebaNivel1() throws Exception {
        String nivel = cal.nivel(1);
        assertEquals("Baja",nivel);
    }




}
