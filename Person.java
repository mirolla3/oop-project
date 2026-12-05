package oop_project;

/**
 *
 * @author User
 */
public abstract class Person {
   protected String Id;
   protected String Name;
   protected String Email;

       public Person() {
    }

    public Person(String Id, String Name, String Email) {
        this.Id = Id;
        this.Name = Name;
        this.Email = Email;
    }

    public String getId() {
        return Id;
    }

    public void setId(String Id) {
        this.Id = Id;
    }

    public String getName() {
        return Name;
    }

    public void setName(String Name) {
        this.Name = Name;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String Email) {
        this.Email = Email;
    }
   
      public abstract void displayInfo();

}
