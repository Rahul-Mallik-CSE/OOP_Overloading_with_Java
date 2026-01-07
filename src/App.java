class Box{
    double width,height,depth;

    Box(double w,double h,double d){
        width=w;
        height=h;
        depth=d;
    }

    Box(double len){
        //width=height=depth=len;
        this(len,len,len); // constructor chaining
    }
}




public class App {
    public static void main(String[] args) throws Exception {
        Box box1=new Box(10,20,15);
        Box box2=new Box(7);

        System.out.println("Volume of box1 is "+(box1.width*box1.height*box1.depth));
        System.out.println("Volume of box2 is "+(box2.width*box2.height*box2.depth));
    }
}
