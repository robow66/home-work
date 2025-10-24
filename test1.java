public class Test1 {
    public static void main(String[] args) {

        ExampleBox<Integer> numberBox = new ExampleBox<>();
        numberBox.setData(25);
        System.out.println("Number stored: " + numberBox.getData());


        ExampleBox<String> textBox = new ExampleBox<>();
        textBox.setData("Java Generics Example");
        System.out.println("Text stored: " + textBox.getData());
    }
}
