import Utility.ConsoleReader;
import Utility.RandomGenerator;
import Utility.RandomObject;
import Utility.RandomPerson;

public class test {

    public static void main(String[] args) {

        int x = 0, p = 0;

        while(x < 1000){
                    int y = RandomGenerator.genRandomInt(0,1000);
                    System.out.println(y);
                    x++;
                    if(y<101) p++;
        }
        System.out.println("P prob: %"+(p/10));

    }

}
