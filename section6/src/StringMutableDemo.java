import java.io.CharArrayReader;
import java.io.CharArrayWriter;
import java.io.IOException;

public class StringMutableDemo {

    public static void main(String[] args) throws IOException {

        System.out.println("------------------ method:1 ------------------");
        StringBuilder stringBuilder1 = new StringBuilder();
        stringBuilder1.append("Roger");

        stringBuilder1.insert(0, "Gold D ");
        System.out.println(stringBuilder1.toString());

        stringBuilder1.deleteCharAt(5);
        System.out.println(stringBuilder1.toString());

        stringBuilder1.insert(5,'D');
        System.out.println(stringBuilder1.toString());

        stringBuilder1.setLength(4);

        stringBuilder1.reverse();
        System.out.println(stringBuilder1.toString());
        stringBuilder1.reverse();
        System.out.println(stringBuilder1.toString());

        String newString1 = stringBuilder1.toString();


        System.out.println("------------------ method:2 ------------------");
        StringBuffer stringBuffer1 = new StringBuffer();
        stringBuffer1.append("roger");

        stringBuffer1.insert(0, "gold d ");
        System.out.println(stringBuffer1.toString());

        stringBuffer1.deleteCharAt(5);
        System.out.println(stringBuffer1.toString());

        stringBuffer1.insert(5,'D');
        System.out.println(stringBuffer1.toString());

        stringBuffer1.setLength(4);

        stringBuffer1.reverse();
        System.out.println(stringBuffer1.toString());
        stringBuffer1.reverse();
        System.out.println(stringBuffer1.toString());

        String newString2 = stringBuffer1.toString();


        
        System.out.println("------------------ method:3 ------------------");
        CharArrayWriter charArrayWriterObj = new CharArrayWriter();
        charArrayWriterObj.write("hello");
        charArrayWriterObj.write(", hello");
        String newString3 = charArrayWriterObj.toString();
        System.out.println(newString3);


    }

}
