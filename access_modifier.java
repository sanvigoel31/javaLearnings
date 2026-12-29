class myEmployee {
    private int id;
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String n) {
        name = n;
    }

    public void setId(int i) {
        id = i;
    }

    public int getId() {
        return id;
    }
}

public class access_modifier {
    public static void main(String[] args) {
        myEmployee harry = new myEmployee();

        // harry.id = 45;               // error: id is private
        // harry.name = "CodewithHarry"; // error: name is private

        harry.setId(45);
        harry.setName("CodewithHarry");

        System.out.println(harry.getId());
        System.out.println(harry.getName());
    }
}