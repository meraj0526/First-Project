class Student {
    String name;

    Student(String name) {
        this.name = name; // 'this.name' refers to the instance variable
    }

    void print() {
        System.out.println("Name: " + this.name);
    }
}
