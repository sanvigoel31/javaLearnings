class myMainEmployee {
    private int id;
    private String name;

    public myMainEmployee(String myname, int myid) {
        name = myname;
        id = myid;
    }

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

public class constructors {
    public static void main(String[] args) {
        myMainEmployee harry = new myMainEmployee("Sanvi", 12);

        // harry.id = 45;                // error: id is private
        // harry.name = "CodewithHarry"; // error: name is private

        // harry.setId(45);
        // harry.setName("CodewithHarry");

        System.out.println(harry.getId());
        System.out.println(harry.getName());
    }
}