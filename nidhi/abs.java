abstract class pen{
    public abstract void dhakan();

}

class pencil extends pen{
    public void dhakan(){
        System.out.println("ths is pen");
    }

}
public class abs {
    public static void main(String[]args){
pencil myobj = new pencil();
myobj.dhakan();
        System.out.println();
    }
}

