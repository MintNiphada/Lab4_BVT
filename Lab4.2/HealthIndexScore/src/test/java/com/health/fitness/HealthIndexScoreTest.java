package com.health.fitness;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class HealthIndexScoreTest {


    @Test
    void TC001_NormalValue() {

        HealthIndexScore health =
                new HealthIndexScore(43, 73, 21);

        assertEquals(10, health.getTotalScore());

        assertEquals(
            HealthIndexScore.FitnessLevel.STANDARD,
            health.getFitnessLevel()
        );
    }
    
    @Test
    void TC002_VO2Max_MinMinus() {

        HealthIndexScore health =
                new HealthIndexScore(24, 73, 21);

        assertEquals(7, health.getTotalScore());

        assertEquals(
            HealthIndexScore.FitnessLevel.STANDARD,
            health.getFitnessLevel()
        );
    }
    
    @Test
    void TC003_VO2Max_Min() {

        HealthIndexScore health =
                new HealthIndexScore(25, 73, 21);

        assertEquals(8, health.getTotalScore());

        assertEquals(
            HealthIndexScore.FitnessLevel.STANDARD,
            health.getFitnessLevel()
        );
    }
    
    @Test
    void TC004_VO2Max_MinPlus() {

        HealthIndexScore health =
                new HealthIndexScore(26, 73, 21);

        assertEquals(8, health.getTotalScore());

        assertEquals(
            HealthIndexScore.FitnessLevel.STANDARD,
            health.getFitnessLevel()
        );
    }
    
    @Test
    void TC005_VO2Max_MaxMinus() {

        HealthIndexScore health =
                new HealthIndexScore(59, 73, 21);

        assertEquals(11, health.getTotalScore());

        assertEquals(
            HealthIndexScore.FitnessLevel.STANDARD,
            health.getFitnessLevel()
        );
    }
    
    @Test
    void TC006_VO2Max_Max() {

        HealthIndexScore health =
                new HealthIndexScore(60, 73, 21);

        assertEquals(11, health.getTotalScore());

        assertEquals(
            HealthIndexScore.FitnessLevel.STANDARD,
            health.getFitnessLevel()
        );
    }
    
    @Test
    void TC007_VO2Max_MaxPlus() {

        HealthIndexScore health =
                new HealthIndexScore(61, 73, 21);

        assertEquals(12, health.getTotalScore());

        assertEquals(
            HealthIndexScore.FitnessLevel.EXCELLENT,
            health.getFitnessLevel()
        );
    }
    
    @Test
    void TC008_RHR_MinMinus() {

        assertThrows(
            IllegalArgumentException.class,
            () -> new HealthIndexScore(43, 39, 21)
        );

    }
    
    @Test
    void TC009_RHR_Min() {

        HealthIndexScore health =
                new HealthIndexScore(43, 40, 21);

        assertEquals(12, health.getTotalScore());

        assertEquals(
            HealthIndexScore.FitnessLevel.EXCELLENT,
            health.getFitnessLevel()
        );
    }
    
    @Test
    void TC010_RHR_MinPlus() {

        HealthIndexScore health =
                new HealthIndexScore(43, 41, 21);

        assertEquals(12, health.getTotalScore());

        assertEquals(
            HealthIndexScore.FitnessLevel.EXCELLENT,
            health.getFitnessLevel()
        );
    }
    
    @Test
    void TC011_RHR_MaxMinus() {

        HealthIndexScore health =
                new HealthIndexScore(43, 219, 21);

        assertEquals(8, health.getTotalScore());

        assertEquals(
            HealthIndexScore.FitnessLevel.STANDARD,
            health.getFitnessLevel()
        );
    }
    
    @Test
    void TC012_RHR_Max() {

        HealthIndexScore health =
                new HealthIndexScore(43, 220, 21);

        assertEquals(8, health.getTotalScore());

        assertEquals(
            HealthIndexScore.FitnessLevel.STANDARD,
            health.getFitnessLevel()
        );
    }
    
    @Test
    void TC013_RHR_MaxPlus() {

        assertThrows(
            IllegalArgumentException.class,
            () -> new HealthIndexScore(43, 221, 21)
        );

    }
    
    @Test
    void TC014_HRR_MinMinus() {

        HealthIndexScore health =
                new HealthIndexScore(43, 73, 11);

        assertEquals(7, health.getTotalScore());

        assertEquals(
            HealthIndexScore.FitnessLevel.STANDARD,
            health.getFitnessLevel()
        );
    }
    
    @Test
    void TC015_HRR_Min() {

        HealthIndexScore health =
                new HealthIndexScore(43, 73, 12);

        assertEquals(9, health.getTotalScore());

        assertEquals(
            HealthIndexScore.FitnessLevel.STANDARD,
            health.getFitnessLevel()
        );
    }
    
    @Test
    void TC016_HRR_MinPlus() {

        HealthIndexScore health =
                new HealthIndexScore(43, 73, 13);

        assertEquals(9, health.getTotalScore());

        assertEquals(
            HealthIndexScore.FitnessLevel.STANDARD,
            health.getFitnessLevel()
        );
    }
    
    @Test
    void TC017_HRR_MaxMinus() {

        HealthIndexScore health =
                new HealthIndexScore(43, 73, 29);

        assertEquals(11, health.getTotalScore());

        assertEquals(
            HealthIndexScore.FitnessLevel.STANDARD,
            health.getFitnessLevel()
        );
    }
    
    @Test
    void TC018_HRR_Max() {

        HealthIndexScore health =
                new HealthIndexScore(43, 73, 30);

        assertEquals(11, health.getTotalScore());

        assertEquals(
            HealthIndexScore.FitnessLevel.STANDARD,
            health.getFitnessLevel()
        );
    }
    
    @Test
    void TC019_HRR_MaxPlus() {

        assertThrows(
            IllegalArgumentException.class,
            () -> new HealthIndexScore(43, 73, 31)
        );

    }
}
