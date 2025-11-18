import org.example.Calculator;
import org.junit.jupiter.api.*;

public class CalculatorTests {

    Calculator calculator;

    @BeforeAll
    public static void setupClass(){
        System.out.println("Setup class çalıştırıldı.");
    }

    @BeforeEach
    public void Setup(){
        calculator = new Calculator();
        System.out.println("Setup çalıştırıldı.");
    }

    @Test
    public void toplamaTesti() {
        double toplamaSonucu = calculator.toplama(1.5,3.6);
        Assertions.assertEquals(5.1, toplamaSonucu);
    }

    @Test
    public void cikarmaTesti(){
        double cikarmaSonucu = calculator.cikarma(4.5,2.3);
        Assertions.assertEquals(2.2,cikarmaSonucu);
    }

    @Test
    public void carpmaTesti(){
        double carpmaSonucu = calculator.carpma(1.5,1.0);
        Assertions.assertEquals(1.5,carpmaSonucu);
    }

    @AfterEach
    public void tearDown(){
        System.out.println("Teardown çalıştırıldı.");
    }

    @AfterAll
    public static void tearDownClass(){
        System.out.println("Teardown class çalıştırıldı.");
    }
}
