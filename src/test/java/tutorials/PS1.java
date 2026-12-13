package tutorials;

import org.testng.annotations.Test;

public class PS1 extends PS{

    @Test
    public void testRun(){
        PS2 ps2 = new PS2(6);  //Parameterized Constructor
        int a = 5;
        test1();

        System.out.println(ps2.increment());
        System.out.println(ps2.decrement());

        //tutorials.PS3 ps3 = new tutorials.PS3(3);
        System.out.println(ps2.multiplyTwo());
        System.out.println(ps2.multiplyThree());

    }
}
