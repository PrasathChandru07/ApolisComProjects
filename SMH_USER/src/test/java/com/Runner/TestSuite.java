package com.Runner;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;

@RunWith(Suite.class)
@Suite.SuiteClasses({
    HomePageRunner.class,
    AnnualCalendarRunner.class,
    AppointmentRunner.class
})
public class TestSuite {
}