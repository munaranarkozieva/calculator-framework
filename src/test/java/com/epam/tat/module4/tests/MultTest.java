package com.epam.tat.module4.tests;

import com.epam.tat.module4.Calculator;
import org.testng.Assert;
import org.testng.annotations.*;

public class MultTest {
  private Calculator calculator;

  @BeforeMethod
  public void setUp() {
    calculator = new Calculator();
  }

  @Test(groups = {"arithmetic"})
  public void testMultLong() {
    Assert.assertEquals(calculator.mult(4L, 5L), 20L);
  }

  @AfterMethod
  public void tearDown() {
    calculator = null;
  }
}
