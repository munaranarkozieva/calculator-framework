package com.epam.tat.module4.tests;

import com.epam.tat.module4.Calculator;
import org.testng.Assert;
import org.testng.annotations.*;

public class SinTest {
  private Calculator calculator;

  @BeforeMethod
  public void setUp() {
    calculator = new Calculator();
  }

  @Test(groups = {"trigonometry"})
  public void testSin() {
    double input = Math.PI / 2;
    double expected = Math.sin(input);
    Assert.assertEquals(calculator.sin(input), expected, 0.0001);
  }

  @AfterMethod
  public void tearDown() {
    calculator = null;
  }
}