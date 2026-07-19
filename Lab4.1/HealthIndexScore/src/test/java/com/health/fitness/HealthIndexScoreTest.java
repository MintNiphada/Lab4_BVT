package com.health.fitness;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class HealthIndexScoreTest {

    @Test
    void TC001_NormalValue() {

        HealthIndexScore health =
                new HealthIndexScore(35, 73, 15);

        assertEquals(8, health.getTotalScore());

        assertEquals(
            HealthIndexScore.FitnessLevel.STANDARD,
            health.getFitnessLevel()
        );
    }
    
    @Test
    void TC002_VO2Max_Min() {

        HealthIndexScore health =
                new HealthIndexScore(0, 73, 15);

        assertEquals(6, health.getTotalScore());

        assertEquals(
            HealthIndexScore.FitnessLevel.STANDARD,
            health.getFitnessLevel()
        );
    }
    
    @Test
    void TC003_VO2Max_MinPlus() {

        HealthIndexScore health =
                new HealthIndexScore(1, 73, 15);

        assertEquals(6, health.getTotalScore());

        assertEquals(
            HealthIndexScore.FitnessLevel.STANDARD,
            health.getFitnessLevel()
        );
    }
    
    @Test
    void TC004_VO2Max_MaxMinus() {

        HealthIndexScore health =
                new HealthIndexScore(59, 73, 15);

        assertEquals(10, health.getTotalScore());

        assertEquals(
            HealthIndexScore.FitnessLevel.STANDARD,
            health.getFitnessLevel()
        );
    }
    
    @Test
    void TC005_VO2Max_Max() {

        HealthIndexScore health =
                new HealthIndexScore(60, 73, 15);

        assertEquals(10, health.getTotalScore());

        assertEquals(
            HealthIndexScore.FitnessLevel.STANDARD,
            health.getFitnessLevel()
        );
    }
    
    @Test
    void TC006_RHR_Min() {

        HealthIndexScore health =
                new HealthIndexScore(35, 40, 15);

        assertEquals(10, health.getTotalScore());

        assertEquals(
            HealthIndexScore.FitnessLevel.STANDARD,
            health.getFitnessLevel()
        );
    }
    
    @Test
    void TC007_RHR_MinPlus() {

        HealthIndexScore health =
                new HealthIndexScore(35, 41, 15);

        assertEquals(10, health.getTotalScore());

        assertEquals(
            HealthIndexScore.FitnessLevel.STANDARD,
            health.getFitnessLevel()
        );
    }
    
    @Test
    void TC008_RHR_MaxMinus() {

        HealthIndexScore health =
                new HealthIndexScore(35, 219, 15);

        assertEquals(6, health.getTotalScore());

        assertEquals(
            HealthIndexScore.FitnessLevel.STANDARD,
            health.getFitnessLevel()
        );
    }
    
    @Test
    void TC009_RHR_Max() {

        HealthIndexScore health =
                new HealthIndexScore(35, 220, 15);

        assertEquals(6, health.getTotalScore());

        assertEquals(
            HealthIndexScore.FitnessLevel.STANDARD,
            health.getFitnessLevel()
        );
    }
    
    @Test
    void TC010_HRR_Min() {

        HealthIndexScore health =
                new HealthIndexScore(35, 73, 0);

        assertEquals(6, health.getTotalScore());

        assertEquals(
            HealthIndexScore.FitnessLevel.STANDARD,
            health.getFitnessLevel()
        );
    }
    
    @Test
    void TC011_HRR_MinPlus() {

        HealthIndexScore health =
                new HealthIndexScore(35, 73, 1);

        assertEquals(6, health.getTotalScore());

        assertEquals(
            HealthIndexScore.FitnessLevel.STANDARD,
            health.getFitnessLevel()
        );
    }
    
    @Test
    void TC012_HRR_MaxMinus() {

        HealthIndexScore health =
                new HealthIndexScore(35, 73, 29);

        assertEquals(10, health.getTotalScore());

        assertEquals(
            HealthIndexScore.FitnessLevel.STANDARD,
            health.getFitnessLevel()
        );
    }
    
    @Test
    void TC013_HRR_Max() {

        HealthIndexScore health =
                new HealthIndexScore(35, 73, 30);

        assertEquals(10, health.getTotalScore());

        assertEquals(
            HealthIndexScore.FitnessLevel.STANDARD,
            health.getFitnessLevel()
        );
    }
    
}