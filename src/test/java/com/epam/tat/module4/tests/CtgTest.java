package com.epam.tat.module4.tests;

import com.epam.tat.module4.Calculator;
import org.testng.Assert;
import org.testng.annotations.*;

public class CtgTest {
  private Calculator calculator;

  @BeforeMethod
  public void setUp() {
    calculator = new Calculator();
  }

  @Test(groups = {"trigonometry"})
  public void testCtg() {
    double input = Math.PI / 4;
    double expected = 1.0 / Math.tan(input);
    Assert.assertEquals(calculator.ctg(input), expected, 0.0001);
  }

  @AfterMethod
  public void tearDown() {
    calculator = null;
  }
}
// ctg(double a) returns tanh(a) instead of 1 / tan(a).
//calculator implementation in Jar file is incorrect.and this is read only file