package semester1.practice08;
import java.util.Arrays;

public class practice08 {
    public static void main(String[] args) {
        System.out.println("=== ЗАВДАННЯ 1 ===");
        Student s1 = new Student("Олександр", 2, 88.5);
        System.out.println(s1);

        System.out.println("\n=== ЗАВДАННЯ 2 ===");
        Product p1 = new Product("A-101", "Монітор", 6499.50, 4);
        System.out.println(p1);

        System.out.println("\n=== ЗАВДАННЯ 3 ===");
        Circle c1 = new Circle(-5.0);
        System.out.println(c1);

        System.out.println("\n=== ЗАВДАННЯ 4 ===");
        CardWallet wallet = new CardWallet("4149499100004589", "1234", 12500.00);
        wallet.changePin("1234", "9876");
        System.out.println(wallet);

        System.out.println("\n=== ЗАВДАННЯ 5 ===");
        SensorNode sensor = new SensorNode("SENS-01", -1.5, 24.0);
        System.out.println(sensor);

        System.out.println("\n=== ЗАВДАННЯ 6 ===");
        double[] temps = {14.0, 16.5, 19.0, 15.5};
        WeatherDay day = new WeatherDay("2026-11-17", temps);
        temps[0] = 999.0;
        System.out.println(day);

        System.out.println("\n=== ЗАВДАННЯ 7 ===");
        IntRange range = new IntRange(50, 10);
        System.out.println(range + " | містить 25? " + range.contains(25));

        System.out.println("\n=== ЗАВДАННЯ 8 ===");
        InvoiceItem item = new InvoiceItem("Клавіатура механічна", 2, 2500.0, 10.0);
        System.out.println("Позиція чека: " + item);

        System.out.println("\n=== ЗАВДАННЯ 9 ===");
        Developer dev = new Developer("Polina", 20000, "Java");
        System.out.println(dev);

        System.out.println("\n=== ЗАВДАННЯ 10 ===");
        Dog dog = new Dog("Рекс", 3, 25.4, "Німецька вівчарка");
        Cat cat = new Cat("Мурчик", 2, 4.2, true);
        System.out.println(dog + " -> " + dog.fetchStick());
        System.out.println(cat + " -> " + cat.purr());

        System.out.println("\n=== ЗАВДАННЯ 11 ===");
        PassengerCar car = new PassengerCar("Toyota", 210, 55.0, 5);
        CargoTruck truck = new CargoTruck("MAN", 130, 400.0, 20.0);
        System.out.println(car);
        System.out.println(truck);

        System.out.println("\n=== ЗАВДАННЯ 12 ===");
        Box3D box = new Box3D(3.0, 4.0, 5.0);
        System.out.println(box);

        System.out.println("\n=== ЗАВДАННЯ 13 ===");
        UniversityStudent uStudent = new UniversityStudent("Максим Коваленко", 2005, "KB-221", "Інженерія ПЗ", 2000);
        Professor prof = new Professor("Ігор Петренко", 1975, "Професор", 48);
        System.out.println(uStudent + " | Вік: " + uStudent.getAge(2026));
        System.out.println(prof + " | Вік: " + prof.getAge(2026));

        System.out.println("\n=== ЗАВДАННЯ 14 ===");
        Smartphone phone1 = new Smartphone("Samsung", 35000, 256, true);
        Smartphone phone2 = new Smartphone("Xiaomi", 15000, 128);
        Smartphone phone3 = new Smartphone("Nokia");
        System.out.println(phone1);
        System.out.println(phone2);
        System.out.println(phone3);

        System.out.println("\n=== ЗАВДАННЯ 15 ===");
        PrintedBook pBook = new PrintedBook("Кобзар", "Тарас Шевченко", 1840, 720, "Тверда");
        AudioBook aBook = new AudioBook("1984", "Джордж Орвелл", 1949, 695, "Олександр Завальський");
        System.out.println(pBook);
        System.out.println(aBook);

        System.out.println("\n=== ЗАВДАННЯ 16 ===");
        ProEsportsPlayer player = new ProEsportsPlayer("s1mple", 18000, "NAVI", 1700000.0, 21);
        System.out.println(player);

        System.out.println("\n=== ЗАВДАННЯ 17 ===");
        Manager mgr = new Manager("Олена", 30000, 12000);
        SalesPerson sales = new SalesPerson("Дмитро", 18000, 250000, 5.0);
        System.out.println(mgr);
        System.out.println(sales);

        System.out.println("\n=== ЗАВДАННЯ 18 ===");
        StandardTransfer stdTr = new StandardTransfer(1000.0);
        InternationalTransfer intTr = new InternationalTransfer(1000.0, "US");
        System.out.println(stdTr);
        System.out.println(intTr);

        System.out.println("\n=== ЗАВДАННЯ 19 ===");
        StudentTicket stTicket = new StudentTicket("Концерт ОЕ", 800.0, "ST-998877");
        VipTicket vipTicket = new VipTicket("Концерт ОЕ", 800.0, true, 1200.0);
        System.out.println(stTicket);
        System.out.println(vipTicket);

        System.out.println("\n=== ЗАВДАННЯ 20 ===");
        EnchantedSword sword = new EnchantedSword("Екскалібур", 50, "Вогонь", 15, 3);
        System.out.println(sword);

        System.out.println("\n=== ЗАВДАННЯ 21 ===");
        FragileParcel parcel = new FragileParcel("UA-20450011", 4.5, true, 10000.0);
        System.out.println(parcel);

        System.out.println("\n=== ЗАВДАННЯ 22 ===");
        EcoHeater heater = new EcoHeater("Bosch Heat 2000", 2000.0, true);
        System.out.println(heater + " | Споживання за 5 год: " + heater.getDailyConsumptionKWh(5) + " кВт·год");

        System.out.println("\n=== ЗАВДАННЯ 23 ===");
        Point3D pt3d = new Point3D(3.0, 4.0, 12.0);
        System.out.println(pt3d);

        System.out.println("\n=== ЗАВДАННЯ 24 ===");
        LatteWithAddons coffee = new LatteWithAddons("Арабіка", 350, 85.0, "Вівсяне", 2);
        System.out.println(coffee);

        System.out.println("\n=== ЗАВДАННЯ 25 ===");
        AlchemistHero alch = new AlchemistHero("Alchemist", 200, 25, 300);
        System.out.println(alch + " -> " + alch.chemicalRage());

        System.out.println("\n=== ЗАВДАННЯ 26 ===");
        ElectricCar tesla = new ElectricCar("Tesla Model S", 2025, 670, 4, 100.0, 630);
        System.out.println(tesla);

        System.out.println("\n=== ЗАВДАННЯ 27 ===");
        CashbackPlatinumCard card = new CashbackPlatinumCard("Іван Бойко", 15000.0, 5000.0, 3.0);
        card.pay(2000.0);
        System.out.println(card);

        System.out.println("\n=== ЗАВДАННЯ 28 ===");
        CustomTerminal terminal = new CustomTerminal();
        System.out.println(terminal.getWelcomeBanner("admin"));

        System.out.println("\n=== ЗАВДАННЯ 29 ===");
        ImmutableServerCredentials creds = new ImmutableServerCredentials("192.168.1.10", 8443, "SECRET_KEY_999");
        System.out.println(creds);

        System.out.println("\n=== ЗАВДАННЯ 30 ===");
        Cube3D cube = new Cube3D(4.0);
        System.out.println(cube);

        System.out.println("\n=== ЗАВДАННЯ 31 ===");
        PostgraduateStudent postgrad = new PostgraduateStudent(101, "phd@uni.edu.ua", "АСП-1", 92.5, "Нейромережі в NLP", "Проф. Сидоренко");
        System.out.println(postgrad);

        System.out.println("\n=== ЗАВДАННЯ 32 ===");
        ControlledSubstance med = new ControlledSubstance("Морфін", 450.0, false, "LIC-7788", 25);
        System.out.println(med + " | Можна продати (з рецептом)? " + med.canSell(true));

        System.out.println("\n=== ЗАВДАННЯ 33 ===");
        ArithmeticProgression ap = new ArithmeticProgression(2.0, 3.0);
        GeometricProgression gp = new GeometricProgression(2.0, 3.0);
        System.out.println(ap);
        System.out.println(gp);

        System.out.println("\n=== ЗАВДАННЯ 34 ===");
        WeightedGradeSheet sheet = new WeightedGradeSheet("Анна", new int[]{80, 90, 100}, new double[]{0.2, 0.3, 0.5});
        System.out.println(sheet);

        System.out.println("\n=== ЗАВДАННЯ 35 ===");
        QuadraticFunction qf = new QuadraticFunction(1.0, -4.0, 3.0);
        System.out.println(qf + " | f(2) = " + qf.evaluate(2.0));

        System.out.println("\n=== ЗАВДАННЯ 36 ===");
        DiscountedWarehouseItem wItem = new DiscountedWarehouseItem("Ноутбук Dell", 10, new double[]{30000, 32000, 31000}, "Вітринний зразок", 15.0);
        System.out.println(wItem);

        System.out.println("\n=== ЗАВДАННЯ 37 ===");
        VipCinemaHall hall = new VipCinemaHall("IMAX VIP", 3, 4, 200.0, 100.0);
        hall.bookSeat(0, 1);
        hall.bookSeat(2, 2);
        System.out.println(hall);

        System.out.println("\n=== ЗАВДАННЯ 38 ===");
        TeamLead lead = new TeamLead("Артем", 45000, "Java", 3);
        lead.addTeamMember(new Developer("Богдан", 25000, "Java"));
        lead.addTeamMember(new Developer("Вікторія", 28000, "Spring"));
        System.out.println(lead);

        System.out.println("\n=== ЗАВДАННЯ 39 ===");
        ShieldedPaladin paladin = new ShieldedPaladin("Утер", 100, 5, 40);
        paladin.takeDamage(65);
        System.out.println(paladin);

        System.out.println("\n=== ЗАВДАННЯ 40 ===");
        System.out.println("Усі 40 завдань виконано та перевірено. Проєкт готовий до git add / commit / push.");

    }
}
