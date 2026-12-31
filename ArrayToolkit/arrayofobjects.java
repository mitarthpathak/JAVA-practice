package ArrayToolkit;

class students{
    int rollno;
    String name;
    int marks;
}
class array{
    public static void main(String a[]){
        students s1 = new students();
        s1.name = "mitarth";
        s1.rollno = 14;
        s1.marks = 98;
        students s2 = new students();
        s2.name = "mitarth";
        s2.rollno = 14;
        s2.marks = 98;
        students s3 = new students();
        s3.name = "mitarth";
        s3.rollno = 14;
        s3.marks = 98;
        students std[] = new students[3];
        std[0] = s1;
        std[1] = s2;
        std[2] = s3;
        for (int i=0;i<std.length;i++){
            System.out.print(std[i].rollno + ":" + std[i].name + " = " + std[i].marks + "\n");
        }

    }
}