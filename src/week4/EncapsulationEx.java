package week4;
class Student {
    int sid;
    String sname;

    public int getSid() {
        return sid;
    }

    public void setSid(int sid) {
        if (sid > 0)
            this.sid = sid;
    }

    public String getSname() {
        return sname;
    }

    public void setSname(String sname) {
        this.sname = sname;
    }
}

public class EncapsulationEx {

    public static void main(String[] args) {

        Student obj = new Student();

        obj.setSid(101);
        obj.setSname("abhi");

        System.out.println("Student ID: " + obj.getSid());
        System.out.println("Student Name: " + obj.getSname());
    }
}
/*
Encapsulation:
Binding data & methods together in an single entity(to protect data through methods)
keeps variables private,access variables through methods(public)

 */