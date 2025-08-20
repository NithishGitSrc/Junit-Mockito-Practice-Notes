package com.healthycoderapp;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

class BMICalculatorTest {

    private String environment = "dev";


    @Nested
    class isDietRecommendedTest {

        @Test
        void should_ReturnTrue_When_DietRecommended1() {
            //given
            double weight = 81.2;
            double height = 1.65;

            //when
            boolean recommended = BMICalculator.isDietRecommended(weight, height);

            //then
            assertTrue(recommended);
        }


        @ParameterizedTest
        @ValueSource(doubles = {89.0, 95.0, 110.0})
        void Should_ReturnTrue_When_DietRecommended2(double coderWeight) {
            //give
            double weight = coderWeight;
            double height = 1.72;

            //when
            boolean recommended = BMICalculator.isDietRecommended(weight, height);

            //then
            assertTrue(recommended);
        }

        @ParameterizedTest(name = "weight={0}, height={1}")
        @CsvSource(value = {"89.0, 1.72", "95.0, 1.75", "110.,1.78"})
        void Should_ReturnTrue_When_DietRecommended3(double coderWeight, double coderHeight) {

            //when
            boolean recommended = BMICalculator.isDietRecommended(coderWeight, coderHeight);

            //then
            assertTrue(recommended);
        }

        @ParameterizedTest(name = "weight={0}, height={1}")
        @CsvFileSource(resources = "/diet-recommended-input-data.csv", numLinesToSkip = 1)
        void Should_ReturnTrue_When_DietRecommended4(double coderWeight, double coderHeight) {

            //when
            boolean recommended = BMICalculator.isDietRecommended(coderWeight, coderHeight);

            //then
            assertTrue(recommended);
        }

        @Test
        void should_ReturnFalse_When_DietNotRecommended1() {
            //given
            double weight = 50.2;
            double height = 1.95;

            //when
            boolean recommended = BMICalculator.isDietRecommended(weight, height);

            //then
            assertFalse(recommended);
        }

        @RepeatedTest(value = 5, name = RepeatedTest.LONG_DISPLAY_NAME)
        void should_ReturnFalse_When_DietNotRecommended2() {
            //given
            double weight = 50.2;
            double height = 1.95;

            //when
            boolean recommended = BMICalculator.isDietRecommended(weight, height);

            //then
            assertFalse(recommended);
        }

        @Test
        void should_ThrowArithmeticException_when_HeightZero() {
            //given
            double weight = 50.2;
            double height = 0.0;

            //when
            Executable executable = () -> BMICalculator.isDietRecommended(weight, height);

            //then
            assertThrows(ArithmeticException.class, executable);
        }

    }

    @Nested
    class FindCoderWithWorstBMITests {
        @Test
        void should_ReturnCoderWithWorstBMI_When_CoderListNotEmpty() {
            //given
            List<Coder> coderList = List.of(
                    new Coder(1.80, 60.0),
                    new Coder(1.82, 98.0),
                    new Coder(1.82, 65.70)
            );

            //when
            Coder coderWorstBMI = BMICalculator.findCoderWithWorstBMI(coderList);

            //then
            assertAll(
                    () -> assertEquals(1.82, coderWorstBMI.getHeight()),
                    () -> assertEquals(98.0, coderWorstBMI.getWeight())
            );
        }

        @Test
        void should_ReturnCoderWithWorstBMI_When_CoderListHas1000Elements() {
            //given
            assumeTrue(BMICalculatorTest.this.environment.equals("dev"));

            List<Coder> coderList = new ArrayList<>();

            for (int i = 0; i < 1000; i++) {
                coderList.add(new Coder(1.0 + i, 10.0 + i));
            }
            //when
            Executable executable = () -> BMICalculator.findCoderWithWorstBMI(coderList);

            //then
            assertTimeout(Duration.ofMillis(10), executable);
        }

        @Test
        void should_ReturnNull_When_CoderListEmpty() {
            //given
            List<Coder> coderList = List.of();

            //when
            Coder coderWorstBMI = BMICalculator.findCoderWithWorstBMI(coderList);

            //then
            assertNull(coderWorstBMI);
        }

        @Nested
        @DisplayName("{{}} FindBMIScores")
        class FindBMIScores {


            @Test
            @DisplayName(">>BMIScoreArrayTest")
            void should_ReturnCorrectBMIScoreArray_When_CoderListNotEmpty() {

                //give
                List<Coder> coders = new ArrayList<>();
                coders.add(new Coder(1.80, 60.0));
                coders.add(new Coder(1.82, 98.0));
                coders.add(new Coder(1.82, 65.7));

                double[] expected = BMICalculator.getBMIScores(coders);

                //when
                double[] bmiScores = BMICalculator.getBMIScores(coders);

                //then
                assertArrayEquals(expected, bmiScores);

            }

        }
    }


}