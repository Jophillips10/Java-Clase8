package pa.gob.dntic.clase_8;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ValidadorEdadTest {


    private pa.gob.dntic.clase_8.ValidadorEdad val;

    @BeforeEach
    void setUp(){
        val = new ValidadorEdad();
    }

    @Test
    void Test_Encontrar_Bug() throws Exception {
        boolean EsMayorDeEdad = val.esMayorDeEdad(18);
        assertEquals(true, EsMayorDeEdad);
    }


}
