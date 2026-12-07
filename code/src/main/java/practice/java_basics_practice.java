package practice;

public class JavaBasicsPractice {
    // methods go inside the class

    // psvm makes this main module - it's executed when we run the class
    // this if __name__ == '__main__'
    public static void main(String[] args) {
        // print(7+5)
        System.out.prinln(7+5);
        int age = 19;
        String name = "Ingrid";
        boolean graduated = false;
        double gpa = 3.8;
        char grade = 'A';  // note must be single quotes

        System.out.println(name.substring(2,4));

        // StringBuilder is like a mutable version of a String
        StringBuilder sb = new StringBuilder("ban");
        sb.append("phone");
        sb.insert(3, "ana");
        sb.setCharAt(1,'o');
        sb.reverse();

        // practice with StringBuilder class
        System.out.println(new StringBuilder("Tim").append(" Horton"));

        double x = Math.cos(48);

        System.out.println("Age is " + String.valueOf(age));

        // declaring an array: length = 5, empty so default value 0 is used
        int[] numbers = new int[5];
        // combine construction and initialisation
        int[] numbers_2 = {1,2,4,8,16,128,256};

    }
}

