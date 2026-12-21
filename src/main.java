class University {
    public String name;
    public java.util.Vector<Faculty> faculties = new java.util.Vector<Faculty>();

    public University(String name) {
        this.name = name;
    }

    public void addFaculty(Faculty faculty) {
        faculties.add(faculty);
    }

    public String getName() {
        return name;
    }
}

public class main {
    public static void main(String[] args) {
        University vsu = new University("ВГУ");

        Faculty fkn = new Faculty();
        fkn._name = "ФКН";
        Institute spo = new Institute();
        spo._name = "Системное программирование";
        spo._address = "ул. Университетская, 1";

        vsu.addFaculty(fkn);
        fkn._unnamed_Institute_.add(spo);
        spo._unnamed_Faculty_ = fkn;

        Research_Associate ivanov = new Research_Associate();
        ivanov._name = "Иванов";
        ivanov._email = "ivanov@vsu.ru";
        ivanov._fieldOfStudy = "ИИ";
        spo._unnamed_Research_Associate_.add(ivanov);
        ivanov._unnamed_Institute_.add(spo);

        Project aiProject = new Project();
        aiProject._name = "Разработка ИИ";
        aiProject._start = new Date();
        aiProject._attribute = new Date();

        Participation participation = new Participation();
        participation._hours = 20;
        participation.setUnnamed_Project_(aiProject);
        participation.setUnnamed_Research_Associate_(ivanov);
        aiProject._unnamed_Participation_.add(participation);
        ivanov._unnamed_Participation_.add(participation);

        Lecturer petrov = new Lecturer();
        petrov._name = "Петров";
        petrov._email = "petrov@vsu.ru";
        petrov._fieldOfStudy = "Программирование";

        Course javaCourse = new Course();
        javaCourse._name = "Java";
        javaCourse._id = 101;
        javaCourse._hours = 4.0f;

        petrov._teaches.add(javaCourse);
        javaCourse._teaches.add(petrov);

        Administrative_Employee admin = new Administrative_Employee();
        admin._name = "Сидорова";
        admin._email = "old@vsu.ru";

        ivanov._email = "ivanov_new@vsu.ru";

        System.out.println("Университет: " + vsu.getName());
        System.out.println("Факультет: " + fkn._name);
        System.out.println("Кафедра: " + spo._name + ", адрес: " + spo._address);
        System.out.println("Научный сотрудник: " + ivanov._name + ", область: " + ivanov._fieldOfStudy);
        System.out.println("Проект: " + aiProject._name + ", часов: " + participation._hours);
        System.out.println("Преподаватель: " + petrov._name + ", курс: " + javaCourse._name);
        System.out.println("Email после изменения: " + ivanov._email);
    }
}
