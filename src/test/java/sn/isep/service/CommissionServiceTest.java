package sn.isep.service;
import org.junit.jupiter.api.Test;import java.math.BigDecimal;import static org.junit.jupiter.api.Assertions.*;
class CommissionServiceTest {
 @Test void calculeDixPourCent(){var s=new CommissionService();assertEquals(new BigDecimal("250.00"),s.calculer(new BigDecimal("1250.00"),2,new BigDecimal("0.10")));}
 @Test void refuseQuantiteNulle(){assertThrows(IllegalArgumentException.class,()->new CommissionService().calculer(BigDecimal.TEN,0,new BigDecimal("0.1")));}
}