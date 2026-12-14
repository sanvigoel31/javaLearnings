public class arrays {
    public static void main(String[] args){
        int [] marks = new int[5];
        // int [] marks = {10,20,30,40,50} declaration + initialization
        marks[0] = 100;
        marks[1] =80;
        marks[2] = 78;
        marks[3] = 67;
        marks[4] = 98;
        System.out.println(marks[4]);
        String [] students = {"Harry","Shubham","Sanvi","Anna"};
        System.out.println(students.length);
        System.out.println(students[2]);

        //displaying an array using for loop
        for(int i=0;i<marks.length;i++){
            System.out.println(marks[i]);
        }
        //displaying an array in reverse order
        for(int i=marks.length-1;i>=0;i--){
            System.out.println(marks[i]);
        }
    }
}