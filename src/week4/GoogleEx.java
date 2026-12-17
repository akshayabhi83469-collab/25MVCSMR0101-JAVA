package week4;

class GoogleAccount {
    private int id;
    private String pwd;

    public void setPwd(String pwd) {
        this.pwd = pwd;
    }

    public int getId() {
        return id;
    }

    public GoogleAccount(int id, String pwd) {
        this.id = id;
        this.pwd = pwd;
    }
}

public class GoogleEx {
    public static void main(String[] args) {

        GoogleAccount obj = new GoogleAccount(101, "8790");

        System.out.println(obj.getId());

        obj.setPwd("2222");

    }
}
