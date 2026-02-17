package com.uniTest.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;

public class MainTest {

    private MainService mainService;

    @BeforeEach
    public void setUp() {
        mainService = new MainService();
    }

    @Test
    public void testAdd_twoPositiveNumbers() {
        int result = mainService.add(1, 2);
        assertEquals(3, result);
    }

    @Test
    public void testAdd_twoNegativeNumbers() {
        int result = mainService.add(-1, -2);
        assertEquals(-3, result);
    }

    @Test
    public void testAdd_withZero() {
        int result = mainService.add(5, 0);
        assertEquals(5, result);
    }

    @Test
    void divide_byZero_throwsIllegalArgumentException() {

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> mainService.divide(10, 0));
        assertEquals("Division by zero is not allowed.", ex.getMessage());
    }

    @Test

    void firstNPositiveNumbers_nIs5_returns1to5() {

        int[] actual = mainService.makeArray(5);

        int[] expected = { 1, 2, 3, 4, 5 };

        assertArrayEquals(expected, actual);

    }

    @Test
    void firstNPositiveNumbers_nIs0_returnsEmptyArray() {

        int[] actual = mainService.makeArray(0);

        int[] expected = {};

        assertArrayEquals(expected, actual);

    }

    @Test
    void firstNPositiveNumbers_nIs1_returns1() {

        int[] actual = mainService.makeArray(1);

        int[] expected = { 1 };

        assertArrayEquals(expected, actual);

    }

    @Test
    void firstNPositiveNumbers_nIs10_returns1to10() {

        int[] actual = mainService.makeArray(10);

        int[] expected = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };

        assertArrayEquals(expected, actual);

    }
}
