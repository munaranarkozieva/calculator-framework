package com.epam.tat.module4.tests;

import com.epam.tat.module4.Calculator;
import org.testng.Assert;
import org.testng.annotations.*;

public class CosTest {
  private Calculator calculator;

  @BeforeMethod
  public void setUp() {
    calculator = new Calculator();
  }

  @Test(groups = {"trigonometry"})
  public void testCos() {
    double input = 0.0;
    double expected = Math.cos(input);
    Assert.assertEquals(calculator.cos(input), expected, 0.0001);
  }

  @AfterMethod
  public void tearDown() {
    calculator = null;
  }
}
//cos(double a) returns sin(a) instead of cos(a).
//calculator implementation in Jar file is incorrect.and this is read only file