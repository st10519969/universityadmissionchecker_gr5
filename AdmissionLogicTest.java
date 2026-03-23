
package com.mycompany.universityadmissionchecker_gr5;

import org.junit.Test;
import static org.junit.Assert.*;

public class AdmissionLogicTest {
    // creating an object of AdmissionLogic to use in all tests
    AdmissionLogic Logic = new AdmissionLogic();
    
    public AdmissionLogicTest() {
    }

    @Test
    public void testDetermineDecision() {
        
        // Applicant should be accepted
        String result1 = Logic.determineDecision(75, true, 18);
        assertEquals("Accepted", result1);
        
        // Applicant should be waitlisted
        String result2 = Logic.determineDecision(65, true, 18);
        assertEquals("Waitlisted", result2);
        
        //Applicant should be rejected due to low avg
        String result3 = Logic.determineDecision(50, true, 18);
        assertEquals("Rejected", result3);
        
        // Applicant should be rejected due to failing maths 
        String result4 = Logic.determineDecision(80, false, 18);
        assertEquals("Rejected", result4);
        
        // Applicant should not be eligible because they are not of age
        String result5 = Logic.determineDecision(90, true, 18);
        assertEquals("Not Eligible", result5);
    }

    @Test
    public void testIsScholarshipCandidate() {
        
        //Return true for high avg
        boolean result1 = Logic.isScholarshipCandidate(90);
        assertTrue(result1);
        
        // Return false for low avg
        boolean result2 = Logic.isScholarshipCandidate(70);
        assertFalse(result2);
    }
    
}

