package org.example.seeders;

import org.example.dao.CourseDAO;
import org.example.dao.MaterialDAO;
import org.example.models.Course;
import org.example.models.Material;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;

public class EducationPlatformSeeder {

    private final CourseDAO courseDAO;
    private final MaterialDAO materialDAO;

    public EducationPlatformSeeder(CourseDAO courseDAO, MaterialDAO materialDAO) {
        this.courseDAO = courseDAO;
        this.materialDAO = materialDAO;
    }

    public void seed() {
        if (!courseDAO.getAll().isEmpty()) {
            System.out.println("✅ Курси вже існують, сидер пропущено.");
            return;
        }

        System.out.println("🌱 Створення тестових курсів та матеріалів...");

        // 1. Java Programming Basics
        Course javaBasics = new Course(UUID.randomUUID(),
                "Java Programming Basics",
                "Вступний курс у мову програмування Java та основи синтаксису.");
        courseDAO.add(javaBasics);
        addMaterials(javaBasics, Arrays.asList(
                new String[]{"Вступ до Java", "Огляд мови Java, її історії та застосувань у сучасній індустрії."},
                new String[]{"Налаштування середовища", "Інсталяція JDK, налаштування IDE (IntelliJ IDEA, Eclipse)."},
                new String[]{"Змінні та типи даних", "Огляд примітивних типів даних, оголошення та ініціалізація змінних."},
                new String[]{"Умовні оператори", "Використання if, else, switch для прийняття рішень у коді."},
                new String[]{"Цикли", "Робота з циклами for, while та do-while для повторюваних дій."}
        ));

        // 2. Advanced Java and Spring
        Course javaSpring = new Course(UUID.randomUUID(),
                "Advanced Java and Spring",
                "Поглиблений курс по Java та роботі з фреймворком Spring.");
        courseDAO.add(javaSpring);
        addMaterials(javaSpring, Arrays.asList(
                new String[]{"Generics у Java", "Створення універсальних класів та методів для роботи з різними типами."},
                new String[]{"Lambda-вирази", "Скорочення синтаксису коду за допомогою лямбда-виразів."},
                new String[]{"Spring Boot Basics", "Швидкий старт створення веб-додатків на Spring Boot."},
                new String[]{"Dependency Injection", "Розуміння DI та використання анотацій @Autowired, @Component."},
                new String[]{"Spring Data JPA", "Робота з базами даних через Spring Data та Hibernate."}
        ));

        // 3. Web Development with HTML/CSS
        Course htmlCss = new Course(UUID.randomUUID(),
                "Web Development with HTML/CSS",
                "Основи створення веб-сторінок за допомогою HTML і CSS.");
        courseDAO.add(htmlCss);
        addMaterials(htmlCss, Arrays.asList(
                new String[]{"Вступ до HTML", "Структура HTML-документа, основні теги."},
                new String[]{"Списки та таблиці", "Використання тегів <ul>, <ol>, <table> для відображення даних."},
                new String[]{"CSS селектори", "Застосування стилів до елементів за допомогою селекторів."},
                new String[]{"Flexbox", "Розташування елементів на сторінці за допомогою CSS Flexbox."},
                new String[]{"CSS Grid", "Створення складних макетів за допомогою CSS Grid Layout."}
        ));

        // 4. JavaScript and Frontend Fundamentals
        Course jsFundamentals = new Course(UUID.randomUUID(),
                "JavaScript and Frontend Fundamentals",
                "Базові знання з JavaScript та розробки інтерфейсів.");
        courseDAO.add(jsFundamentals);
        addMaterials(jsFundamentals, Arrays.asList(
                new String[]{"Вступ до JavaScript", "Роль JavaScript у веб-розробці."},
                new String[]{"Змінні та типи даних", "var, let, const, примітиви та об’єкти."},
                new String[]{"Функції", "Оголошення, виклик та передача параметрів."},
                new String[]{"DOM Manipulation", "Зміна HTML через JavaScript."},
                new String[]{"Events", "Обробка кліків, наведеннь та інших подій."}
        ));

        // 5. React.js Advanced Concepts
        Course reactAdvanced = new Course(UUID.randomUUID(),
                "React.js Advanced Concepts",
                "Розширені концепції розробки на React.js.");
        courseDAO.add(reactAdvanced);
        addMaterials(reactAdvanced, Arrays.asList(
                new String[]{"React Hooks", "Використання useState, useEffect та власних хуків."},
                new String[]{"Context API", "Передача стану без пропсів через Context API."},
                new String[]{"React Router", "Створення багатосторінкових SPA-додатків."},
                new String[]{"Performance Optimization", "Мемоізація та оптимізація рендерингу."},
                new String[]{"Testing Components", "Тестування React-компонентів за допомогою Jest і React Testing Library."}
        ));

        // 6. Databases and SQL
        Course sqlCourse = new Course(UUID.randomUUID(),
                "Databases and SQL",
                "Основи роботи з реляційними базами даних і SQL.");
        courseDAO.add(sqlCourse);
        addMaterials(sqlCourse, Arrays.asList(
                new String[]{"Вступ до баз даних", "Що таке БД та їх типи."},
                new String[]{"Основи SQL", "SELECT, INSERT, UPDATE, DELETE."},
                new String[]{"JOIN операції", "З’єднання таблиць через INNER, LEFT, RIGHT JOIN."},
                new String[]{"Індекси", "Оптимізація пошуку в БД."},
                new String[]{"Нормалізація", "Принципи побудови правильної структури БД."}
        ));

        // 7. Algorithms and Data Structures
        Course algorithms = new Course(UUID.randomUUID(),
                "Algorithms and Data Structures",
                "Базові алгоритми та структури даних.");
        courseDAO.add(algorithms);
        addMaterials(algorithms, Arrays.asList(
                new String[]{"Масиви та списки", "Різниця та використання."},
                new String[]{"Стек і черга", "Принцип роботи LIFO та FIFO."},
                new String[]{"Сортування", "Bubble sort, Quick sort, Merge sort."},
                new String[]{"Пошук", "Лінійний та бінарний пошук."},
                new String[]{"Графи", "Базові поняття та алгоритми обходу."}
        ));

        // 8. Software Architecture Patterns
        Course architecture = new Course(UUID.randomUUID(),
                "Software Architecture Patterns",
                "Популярні патерни архітектури програмного забезпечення.");
        courseDAO.add(architecture);
        addMaterials(architecture, Arrays.asList(
                new String[]{"MVC", "Model-View-Controller патерн."},
                new String[]{"MVVM", "Model-View-ViewModel для UI-додатків."},
                new String[]{"Layered Architecture", "Поділ коду на шари: presentation, business, data."},
                new String[]{"Microservices", "Переваги та недоліки мікросервісів."},
                new String[]{"Event-Driven Architecture", "Взаємодія компонентів через події."}
        ));

        System.out.println("✅ Сидер завершив роботу.");
    }

    private void addMaterials(Course course, List<String[]> materials) {
        for (String[] m : materials) {
            Material material = new Material(UUID.randomUUID(), course, m[0], m[1]);
            materialDAO.add(material);
        }
    }
}
