public class TextBlockDemo {

    public static void main(String[] args) {
        String input1 = "i'm John Marston, " +
                " i'm 26 years old!";
        System.out.println(input1);


        String input2 = "i'm John Marston,\ni'm 26 years old!";
        System.out.println(input2);


        String input3 ="<html>\n" +
                "\t<body>\n" +
                "\t\t<p>John Marston</p>\n"+
                "\t</body>\n" +
                "</html>\n";
        System.out.println(input3);


        String textBlockObj = """
              <html>
                <body>
                    <p>Django Unchained</p>
                </body>
              </html>
              """;
        System.out.println(textBlockObj);


    }

}
