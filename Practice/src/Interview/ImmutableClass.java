//Rules of Immutability:
//Class is final
//Fields are private final
//No setters
//Fields set only via constructor
//🔹 Benefits:
//Thread-safe, Secure,Easy to cache

package Interview;

public final class ImmutableClass {

    private final int age;
    private final String name;

    public ImmutableClass(int age, String name) {
        this.age = age;
        this.name = name;
    }

    // Only getters, no setters
    public int getAge(){
        return age;
    }

    public String getName(){
        return name;
    }


}
