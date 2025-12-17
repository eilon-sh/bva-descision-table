package bva_desciisionTable.bva_desciisionTable;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class CoinDecisionTest {
	@Test
    public void R1() {
    	CoinDecision cd = new CoinDecision();
        String result = cd.CoinDecision("H", "H", "H", "H");
        assertEquals("Positive", result); 
    }
	
	@Test
    public void R2() {
    	CoinDecision cd = new CoinDecision();
        String result = cd.CoinDecision("H", "H", "H", "T");
        assertEquals("Positive", result); 
    }
	
	@Test
    public void R4() {
    	CoinDecision cd = new CoinDecision();
        String result = cd.CoinDecision("H", "H", "T", "T");
        assertEquals("Positive", result); 
    }
	
	@Test
    public void R12() {
    	CoinDecision cd = new CoinDecision();
        String result = cd.CoinDecision("T", "H", "T", "T");
        assertEquals("Negative", result); 
    }
	
	@Test
    public void R16() {
    	CoinDecision cd = new CoinDecision();
        String result = cd.CoinDecision("T", "T", "T", "T");
        assertEquals("Negative", result); 
    }
}
