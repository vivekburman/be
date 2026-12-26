import java.io.*;

class Person implements Serializable {
    private static final long serialVersionUID = 1L;
    String name;
    int age;
    String city;
    Person(String name, int age, String city) {
        this.name = name;
        this.age = age;
        this.city = city;
    }
}

public class Q04 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String[] parts = br.readLine().trim().split(",");
        String name = parts[0];
        int age = Integer.parseInt(parts[1]);
        String city = parts[2];

        String json = "{\"name\":\"" + name + "\",\"age\":" + age + ",\"city\":\"" + city + "\"}";
        System.out.println(json);

        Person original = new Person(name, age, city);
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        try (ObjectOutputStream oos = new ObjectOutputStream(bos)) {
            oos.writeObject(original);
        }
        Person restored;
        try (ObjectInputStream ois = new ObjectInputStream(new ByteArrayInputStream(bos.toByteArray()))) {
            restored = (Person) ois.readObject();
        }
        System.out.println(restored.name + " " + restored.age + " " + restored.city);
    }
}
