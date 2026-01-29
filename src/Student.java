public class Student {
    public String  name;
    public int id;
    private boolean isPresent=true;

    void display(){
        System.out.println("-------Students-Info------");
        System.out.println("Name \t\t-"+this.name);
        System.out.println("Student Id \t-"+this.id);
        System.out.println(this);
        System.out.println("___________END__________");
    }

    int getNameLength(){
        return name.length();
    }

    void makeAbsent(){
        this.isPresent=false;
        System.out.println(this.name + " current status is absent");

    }

}
