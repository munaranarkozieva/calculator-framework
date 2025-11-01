package com.epam.tat.module4.tests;

import com.epam.tat.module4.Calculator;
import org.testng.Assert;
import org.testng.annotations.*;

public class TgTest {
  private Calculator calculator;

  @BeforeMethod
  public void setUp() {
    calculator = new Calculator();
  }

  @Test(groups = {"trigonometry"})
  public void testTg() {
    double input = Math.PI / 4;
    double expected = Math.tan(input);
    Assert.assertEquals(calculator.tg(input), expected, 0.0001);
  }

  @AfterMethod
  public void tearDown() {
    calculator = null;
  }
}