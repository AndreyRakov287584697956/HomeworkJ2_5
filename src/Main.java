import java.util.*;

class Library{
    Scanner scanner = new Scanner(System.in);
    HashMap<Integer, String> bookMap = new HashMap<>();

    public void addBook(int key, String value){
        bookMap.putIfAbsent(key, value);
    }
    public void find(){
        System.out.println("Какую книгу вы хотите взять (ключ)?");
        int bookFind = scanner.nextInt();
        if (bookMap.containsKey(bookFind)){
            System.out.println("Ваша книга: " + bookMap.get(bookFind));
            System.out.println();
            System.out.println("Книга выдана! Не забудьте вернуть после прочтения!");
        }
        else{
            System.out.println("Книга не найдена!");
        }

    }
}

class Contacts{
    LinkedHashMap<String, String> contactList = new LinkedHashMap<>();
    Scanner scanner = new Scanner(System.in);
    public void addContact(String name, String phoneNumber){
        contactList.putIfAbsent(name, phoneNumber);
    }
    public void findByName(){
        System.out.println("Введите имя контакта:");
        String s = scanner.nextLine();
        if (contactList.containsKey(s)){
            System.out.println("Номер телефона контакта: " + contactList.get(s));
        }
        else{
            System.out.println("Контакт не найден!");
        }
    }
}

class Students{
    TreeMap<String, Integer> studentList = new TreeMap<>();
    public void addStudent(String name, int mark){
        studentList.put(name, mark);
    }
    public void printList(){
        if (!studentList.isEmpty()){
            for(Map.Entry<String, Integer> i : studentList.entrySet()){
                System.out.println("Имя: " + i.getKey());
                System.out.println("Оценка: " + i.getValue());
                System.out.println();
            }
        }
        else{
            System.out.println("Список студентов пуст!");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        library.addBook(138146, "А. С. Пушкин. Сборник стихов");
        library.addBook(119474, "Всё о котах");
        library.addBook(205825, "Большая энциклопедия растений");
        System.out.println("Задание 1");
        library.find();
        Contacts contacts = new Contacts();
        contacts.addContact("Кто-то", "+79197041967");
        contacts.addContact("Ещё кто-то", "+79412875579");
        contacts.addContact("Контакт", "+79991236587");
        System.out.println();
        System.out.println("Задание 2");
        contacts.findByName();
        System.out.println();
        System.out.println("Задание 3");
        Students students = new Students();
        students.addStudent("Сергеев Андрей", 5);
        students.addStudent("Голубев Никита", 5);
        students.addStudent("Павлов Сергей", 3);
        students.addStudent("Котов Пётр", 4);
        students.addStudent("Александров Алексей", 2);
        students.printList();
    }
}