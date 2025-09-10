package src.introducao;

public class Aluno {

    private String name;
    private String age;
    private String dateBirthday;

    public Aluno(String name, String age, String dateBirthday) {
        this.name = name;
        this.age = age;
        this.dateBirthday = dateBirthday;
    }

    public Aluno(){
      this("Vai se fuder","10","Te amo");
    }

    public String getName() {
        return name;
    }

    public String getAge() {
        return age;
    }

    public String getDateBirthday() {
        return dateBirthday;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public void setDateBirthday(String dateBirthday) {
        this.dateBirthday = dateBirthday;
    }

    @Override
    public String toString() {
        return "Aluno{" +
                "name='" + name + '\'' +
                ", age='" + age + '\'' +
                ", dateBirthday='" + dateBirthday + '\'' +
                '}';
    }
}
