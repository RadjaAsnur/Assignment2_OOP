public static void main() {
    Person [] persons = new Person[5];

    persons[0] = new Person("Unknown", 0);
    persons[1] = new Person("Radja", 20);
    persons[2] = new Person("Aziz", 19);

    for(Person person : persons) {
        System.out.println(person);
    }


}
