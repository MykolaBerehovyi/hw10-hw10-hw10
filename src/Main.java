public class Main {
    public static void main(String[] args) {
        Person person1 = new Person("Anna", 1990);
        Person person2 = new Person("Boris", 1985);
        Person person3 = new Person("Victor", 1990);
        Person person4 = new Person("Galina", 2000);

        System.out.println(person1.compareTo(person2)); // positive (bigger)
        System.out.println(person2.compareTo(person1)); // negative (less)
        System.out.println(person1.compareTo(person3)); // zero (equals)

        // ------------------------------------------------

        Integer[] numbers = {5, 2, 8, 1, 9, 3};
        String[] words = {"zebra", "apple", "mango", "banana"};

        Selection.sort(numbers);
        Selection.sort(words);

        for (int n : numbers) System.out.print(n + " ");
        System.out.println();
        for (String w : words) System.out.print(w + " ");

        // ======================================================== PART 4

        Integer[] a = {5, 2, 8, 1};
        Insertion.sort(a);
        for (int n : a) System.out.print(n + " ");
    }

}