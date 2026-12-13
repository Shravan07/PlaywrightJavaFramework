package tutorials;

public class PS2 extends PS3{

    int a;  //Global Variable

    public PS2(int a) {     //Instance Variable
        super(a);           //Parent class "tutorials.PS3" constructor is invoked
        this.a = a;
    }

    public int increment(){
        a = a+1;
        return a;
    }

    public int decrement(){
        a = a-1;
        return a;
    }



}
