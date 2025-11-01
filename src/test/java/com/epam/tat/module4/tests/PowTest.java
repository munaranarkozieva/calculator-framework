package com.epam.tat.module4.tests;

import com.epam.tat.module4.Calculator;
import org.testng.Assert;
import org.testng.annotations.*;

public class PowTest {
  private Calculator calculator;

  @BeforeMethod
  public void setUp() {
    calculator = new Calculator();
  }

  @Test(groups = {"scientific"})
  public void testPow() {
    Assert.assertEquals(calculator.pow(2.0, 3.0), 8.0, 0.0001);
  }

  @AfterMethod
  public void tearDown() {
    calculator = null;
  }
}
