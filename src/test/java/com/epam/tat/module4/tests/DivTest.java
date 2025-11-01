package com.epam.tat.module4.tests;

import com.epam.tat.module4.Calculator;
import org.testng.Assert;
import org.testng.annotations.*;

public class DivTest {
  private Calculator calculator;

  @BeforeMethod
  public void setUp() {
    calculator = new Calculator();
  }

  @Test(groups = {"arithmetic"})
  public void testDivLong() {
    Assert.assertEquals(calculator.div(10L, 2L), 5L);
  }

  @Test(expectedExceptions = NumberFormatException.class)
  public void testDivByZero() {
    calculator.div(5L, 0L);
  }

  @AfterMethod
  public void tearDown() {
    calculator = null;
  }

}