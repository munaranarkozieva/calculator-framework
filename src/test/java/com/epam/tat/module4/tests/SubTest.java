package com.epam.tat.module4.tests;

import com.epam.tat.module4.Calculator;
import org.testng.Assert;
import org.testng.annotations.*;

public class SubTest {
  private Calculator calculator;

  @BeforeMethod
  public void setUp() {
    calculator = new Calculator();
  }

  @Test(groups = {"arithmetic"})
  public void testSubLong() {
    Assert.assertEquals(calculator.sub(10L, 5L), 5L);
  }

  @AfterMethod
  public void tearDown() {
    calculator = null;
  }
}
