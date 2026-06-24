package Java;

public class lab {
    String name;
    int roll ;
    float marks;
    void setData (String n, int r, float m ){
        name =n;
        roll =r;
        marks =m;

    }
    void getData() {
        System.out.println("Name ="+name);
        System.out.println("Roll ="+roll);
        System.out.println("Marks ="+marks);
    }
    
}

class New {
    public static void main(String[] args) {
      lab s1 = new lab();
        s1.setData ("Prakhar" , 101 , 99.50f);
        s1.getData();
        
    }
    
}
