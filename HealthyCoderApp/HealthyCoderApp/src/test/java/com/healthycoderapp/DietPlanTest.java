package com.healthycoderapp;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DietPlanTest {

    private DietPlanner dietPlanner;
    @BeforeEach
    void setUp(){
        this.dietPlanner = new DietPlanner(20,30,50);
    }

    @AfterEach
    void afterEach(){
        System.out.println("A unit test was finished");
    }


    @Test
    void should_ReturnCorrectDietPlan_When_CorrectCoder(){
        //give
        Coder coder = new Coder(1.82,75.0, 26, Gender.MALE);
        DietPlan expected = dietPlanner.calculateDiet(coder);

        //when
        DietPlan actual = dietPlanner.calculateDiet(coder);

        //then

        assertAll(
                ()-> assertEquals(expected.getCalories(), actual.getCalories()),
                ()-> assertEquals(expected.getProtein(), actual.getProtein()),
                ()-> assertEquals(expected.getFat(), actual.getFat()),
                ()-> assertEquals(expected.getCarbohydrate(), actual.getCarbohydrate())
        );

    }

}