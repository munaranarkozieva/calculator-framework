package com.epam.tat.module4.tests;

import com.epam.tat.module4.Calculator;
import org.testng.Assert;
import org.testng.annotations.*;

public class SumTest {
  private Calculator calculator;

  @BeforeMethod
  public void setUp() {
    calculator = new Calculator();
  }

  @AfterMethod
  public void tearDown() {
    calculator = null;
  }

  @DataProvider(name = "sumLongData")
  public Object[][] sumLongData() {
    return new Object[][]{
        {5L, 3L, 8L},
        {0L, 0L, 0L},
        {-2L, 2L, 0L},
        {-5L, -7L, -12L}
    };
  }

  @Test(dataProvider = "sumLongData", groups = {"arithmetic"})
  public void testSumLong(long a, long b, long expected) {
    Assert.assertEquals(calculator.sum(a, b), expected, "sum(long, long) failed");
  }

  @DataProvider(name = "sumDoubleData")
  public Object[][] sumDoubleData() {
    return new Object[][]{
        {1.5, 2.5, 4.0},
        {0.0, 0.0, 0.0},
        {-2.0, 2.0, 0.0},
        {-3.5, -1.5, -5.0}
    };
  }

  @Test(dataProvider = "sumDoubleData", groups = {"arithmetic"})
  public void testSumDouble(double a, double b, double expected) {
    Assert.assertEquals(calculator.sum(a, b), expected, 0.0001, "sum(double, double) failed");
  }
}
