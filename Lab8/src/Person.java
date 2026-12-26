public class Person {
    private int height; // Height in cm
    private int age;    // Age in years
    private boolean gender; // true = Male, false = Female

    public Person(int height, int age, boolean gender) {
        this.height = height;
        this.age = age;
        this.gender = gender;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
    public boolean isGender() {
        return gender;
    }

    public void setGender(boolean gender) {
        this.gender = gender;
    }

    @Override
    public String toString() {
        String genderStr = gender ? "Male" : "Female";
        return "Person [Age: " + age + " yrs, Height: " + height + " cm, Gender: " + genderStr + "]";
    }
}
