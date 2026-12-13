package tutorials;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class PS {

    @BeforeMethod
    public void beforeRun(){
        System.out.println("*****Before Method******");
    }

    public void test1(){
        System.out.println("*****Parent Class Method******");
    }


    @AfterMethod
    public void afterRun(){
        System.out.println("*****After Method******");
    }
}
