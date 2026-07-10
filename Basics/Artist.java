import java.util.Scanner;

public class Artist {
    public static void main(String[] args) {
        Scanner S = new Scanner(System.in);
        System.out.println("----------Hey Singer! Tell me your details-----------------");
        System.out.println("Enter your id here:");
        String Id = S.nextLine();
        System.out.println("Enter your full name: ");
        String name = S.nextLine();
        System.out.println("Enter your address:");
        String address = S.nextLine();
        System.out.println("Enter Your Date of birth like this ex- 27 oct 2004:");
        String Dateofbirth = S.nextLine();
        System.out.println("Enter total number of albums:");
        int number = S.nextInt();
        S.close();

        Singers singer1 = new Singers(Id, name, address, Dateofbirth, number);
    }     
}

class Singers {
    String Singers_id;
    String Singers_name;
    String Singers_address;
    String Dateofbirth;
    int Number_of_albums_published;

    Singers(String singer_id, String name, String Singer_address, String Dateofbirth, int Number_of_albums_published) {
        setter(singer_id, name, Singer_address, Dateofbirth, Number_of_albums_published);
        Getter();
    }

    void setter(String singer_id, String name, String Singer_address, String Dateofbirth,
        int Number_of_albums_published) 
        {
        this.Singers_id = singer_id;
        this.Singers_name = name;
        this.Singers_address = Singer_address;
        this.Dateofbirth = Dateofbirth;
        this.Number_of_albums_published = Number_of_albums_published;
       }

    void Getter() {
        System.out.println("-----------Singer's Details-------------");
        System.out.println("Singer's id: " + this.Singers_id);
        System.out.println("Singer's name: " + this.Singers_name);
        System.out.println("Singer's address: " + this.Singers_address);
        System.out.println("Singer's Date of birth: " + this.Dateofbirth);
        System.out.println("Total Number of albums published: " + this.Number_of_albums_published);
    }
}
