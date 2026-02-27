package testNGPractice;

import jdk.jfr.Enabled;
//import org.junit.AfterClass;
//import org.junit.Assert;
//import org.junit.BeforeClass;
//import org.junit.Test;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


public  class Day1 {
    @BeforeClass
    public static void setup(){
        System.out.println("Setup");
    }


    @Test
    public void test1(){
        System.out.println("Test 1");
    }

    @Test(priority = -1)
    public void test2(){
        System.out.println("Test 2");
    }

    @Test(enabled = false)
    public void test3(){
        System.out.println("Test 3");
         Assert.assertTrue(false);
    }

    @AfterClass
    public  void teardown(){
        System.out.println("Teardown");
    }



}
