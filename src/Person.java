public class Person {
    protected int id;
    private String name;
    private int age;
    private static int idGenerator = 1;

    public Person(){
        this.id = idGenerator++;
        this.name = "Unknown";
        this.age = 0;
    }

    public Person(String name, int age) {
        this(); //memanggil Person() diatas
        setName(name);
        setAge(age);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            return;
        }

        this.name = name.trim();
    }

    public void setAge(int age) {
        if ( age < 0 || age > 120) {
            return;
        }

        this.age = age;
    }

    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);

    }
    @Override
    public String toString() {
        return id + " : " + name + " "
            + "(" + age +  " Year)";
    }


}
