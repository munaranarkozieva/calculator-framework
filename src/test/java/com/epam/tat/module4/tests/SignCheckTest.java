package com.epam.tat.module4.tests;

import com.epam.tat.module4.Calculator;
import org.testng.Assert;
import org.testng.annotations.*;

public class SignCheckTest {
  private Calculator calculator;

  @BeforeMethod
  public void setUp() {
    calculator = new Calculator();
  }

  @Test(groups = {"boolean"})
  public void testIsPositive() {
    Assert.assertTrue(calculator.isPositive(10L));
    Assert.assertFalse(calculator.isPositive(-5L));
  }

  @Test(groups = {"boolean"})
  public void testIsNegative() {
    Assert.assertTrue(calculator.isNegative(-1L));
    Assert.assertFalse(calculator.isNegative(1L));
  }

  @AfterMethod
  public void tearDown() {
    calculator = null;
  }
}
