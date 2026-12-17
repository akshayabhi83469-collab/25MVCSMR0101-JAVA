package week4;
class Grandfather{
    int height(){
        return  500;
    }



}
class father extends Grandfather{

}
class son extends father{

}
public class inherEx {
    public static void main(String[] args) {
       son obj = new son();
        System.out.println(obj.height());


    }
}
