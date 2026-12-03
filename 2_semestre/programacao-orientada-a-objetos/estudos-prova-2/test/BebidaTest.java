import org.junit.jupiter.api.*; import static org.junit.jupiter.api.Assertions.*;

class BebidaTest {
 @Test 
 void choppComLacre(){assertEquals(15,new Bebida("Chopp",12,500,true).calcularPreco(),0.001);}

 @Test
  void bebidaSemAlcool(){assertEquals(6,new Bebida("Refri",6,350,false).calcularPreco(),0.001);}

 @Test 
 void volumeZero(){assertThrows(IllegalArgumentException.class,()->new Bebida("Refri",6,0,false));}

 @Test 
 void volumeNegativo(){assertThrows(IllegalArgumentException.class,()->new Bebida("Refri",6,-10,false));}

 @Test
  void textoIncluiAlcool(){assertTrue(new Bebida("Chopp",12,500,true).toString().contains("[alcoólica]"));}
}
