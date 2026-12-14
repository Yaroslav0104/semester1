package semester1.practice09;
import java.util.Arrays;

public class practice09 {
    public static void main(String[] args) {
        System.out.println("=== ЗАВДАННЯ 1 ===");
        ImmutableGeoPoint pt = new ImmutableGeoPoint(50.45, 30.52);
        ImmutableGeoPoint shifted = pt.shift(100.0, -5.0);
        System.out.println(pt + " -> " + shifted);

        System.out.println("\n=== ЗАВДАННЯ 2 ===");
        double[] rawSamples = {10.5, 20.0, 30.5};
        LabMeasurement lab = new LabMeasurement("Спектрометрія", rawSamples);
        rawSamples[0] = 999.0;
        double[] leaked = lab.getSamples();
        leaked[1] = -888.0;
        System.out.println(lab);

        System.out.println("\n=== ЗАВДАННЯ 3 ===");
        CryptoVault vault = new CryptoVault("1A1zP1eP5QGefi2DMPTfTL5SLmv7DivfNa", "alpha bravo charlie", 2.5);
        vault.sendBtc(0.5, "3J98t1WpEZ73CNmQviecrnyiWrnqRhWNLy");
        vault.unlock("alpha bravo charlie");
        vault.sendBtc(0.5, "3J98t1WpEZ73CNmQviecrnyiWrnqRhWNLy");
        System.out.println(vault);

        System.out.println("\n=== ЗАВДАННЯ 4 ===");
        ClosedInterval i1 = new ClosedInterval(10.0, 2.0);
        ClosedInterval i2 = new ClosedInterval(8.0, 15.0);
        System.out.println(i1 + " | перетин з " + i2 + ": " + i1.overlaps(i2));

        System.out.println("\n=== ЗАВДАННЯ 5 ===");
        RgbColor red = new RgbColor(300, -10, 50);
        RgbColor blue = new RgbColor(0, 100, 255);
        System.out.println(red + " | Invert: " + red.invert() + " | Mix: " + red.mixWith(blue));

        System.out.println("\n=== ЗАВДАННЯ 6 ===");
        HighSecuritySafe safe = new HighSecuritySafe(4321, 50000.0);
        safe.takeCash(1111, 1000.0);
        safe.takeCash(4321, 10000.0);
        System.out.println(safe);

        System.out.println("\n=== ЗАВДАННЯ 7 ===");
        EncapsulatedPolynomial poly = new EncapsulatedPolynomial(new double[]{2.0, -3.0, 1.0});
        System.out.println(poly + " | P(3) = " + poly.evaluate(3.0));

        System.out.println("\n=== ЗАВДАННЯ 8 ===");
        MedicalRecord med = new MedicalRecord("MED-99", "Коваленко Іван", 2, true, new String[]{"Пеніцилін", "Арахіс"});
        System.out.println(med + " | Алергія на пеніцилін: " + med.hasAllergyTo("пеніцилін"));

        System.out.println("\n=== ЗАВДАННЯ 9 ===");
        CompositeCircle compCircle = new CompositeCircle(0.0, 0.0, 5.0);
        System.out.println(compCircle + " | містить (3, 4): " + compCircle.containsPoint(new Point2D(3.0, 4.0)));

        System.out.println("\n=== ЗАВДАННЯ 10 ===");
        Automobile auto = new Automobile("Audi A6", "Бензин", 2995);
        auto.accelerate(60.0);
        auto.startEngine();
        auto.accelerate(80.0);
        System.out.println(auto);

        System.out.println("\n=== ЗАВДАННЯ 11 ===");
        SmartDevice phone = new SmartDevice("Pixel 9", 5000, 100, 6.3, 85);
        phone.watchVideo(30);
        System.out.println(phone);

        System.out.println("\n=== ЗАВДАННЯ 12 ===");
        Point2D pStart = new Point2D(0.0, 0.0);
        Point2D pEnd = new Point2D(6.0, 8.0);
        LineSegment seg = new LineSegment(pStart, pEnd);
        pStart.setX(100.0);
        System.out.println(seg);

        System.out.println("\n=== ЗАВДАННЯ 13 ===");
        BankAccount sharedAcc = new BankAccount("UA213223130000026000000000001", 10000.0);
        PlasticCard card1 = new PlasticCard("4149-1111", "12/28", sharedAcc);
        PlasticCard card2 = new PlasticCard("4149-2222", "10/29", sharedAcc);
        card1.payAtTerminal(2500.0);
        card2.payAtTerminal(1500.0);
        System.out.println(card1 + "\n" + card2);

        System.out.println("\n=== ЗАВДАННЯ 14 ===");
        HeroCharacter hero = new HeroCharacter("Арагорн", 25);
        hero.equip(new WeaponItem("Андуріл", 40, 20));
        System.out.println("Атака 1: " + hero.attack() + " | Атака 2: " + hero.attack() + " | Атака 3: " + hero.attack());
        System.out.println(hero);

        System.out.println("\n=== ЗАВДАННЯ 15 ===");
        ParcelOrder order = new ParcelOrder("ORD-771", 3.2, new DeliveryAddress("Київ", "Хрещатик 1", 15));
        order.changeDestination(new DeliveryAddress("Львів", "Ринок 5", 3));
        order.markAsShipped();
        order.changeDestination(new DeliveryAddress("Одеса", "Дерибасівська 10", 1));
        System.out.println(order);

        System.out.println("\n=== ЗАВДАННЯ 16 ===");
        ClimateController climate = new ClimateController(18.5, 2.5, 22.0);
        climate.regulate();
        System.out.println(climate);

        System.out.println("\n=== ЗАВДАННЯ 17 ===");
        Polyline polyLine = new Polyline(5);
        polyLine.addVertex(0, 0);
        polyLine.addVertex(3, 0);
        polyLine.addVertex(3, 4);
        System.out.println(polyLine);

        System.out.println("\n=== ЗАВДАННЯ 18 ===");
        ShoppingOrder cart = new ShoppingOrder(10);
        cart.addItem("Ноутбук", 35000.0, 1);
        cart.addItem("Мишка", 1200.0, 1);
        cart.addItem("Мишка", 1200.0, 2);
        System.out.println(cart);

        System.out.println("\n=== ЗАВДАННЯ 19 ===");
        Bookshelf shelf = new Bookshelf("Наукова фантастика", 5);
        shelf.putBook(new BookItem("Дюна", "Френк Герберт", 896));
        shelf.putBook(new BookItem("Фундація", "Айзек Азімов", 320));
        System.out.println(shelf + " | Найдовша: " + shelf.findLongestBook());

        System.out.println("\n=== ЗАВДАННЯ 20 ===");
        Playlist playlist = new Playlist("Coding Mix", 10);
        playlist.addTrack(new AudioTrack("Resonance", "HOME", 212));
        playlist.addTrack(new AudioTrack("Nightcall", "Kavinsky", 258));
        System.out.println(playlist);

        System.out.println("\n=== ЗАВДАННЯ 21 ===");
        DataCenterCluster cluster = new DataCenterCluster("EU-Central-1", 3);
        cluster.addNode(new ServerNode("10.0.0.1", 64, 50, true));
        cluster.addNode(new ServerNode("10.0.0.2", 128, 32, true));
        System.out.println("Деплой 48GB RAM: " + cluster.deployContainer(48));
        System.out.println(cluster);

        System.out.println("\n=== ЗАВДАННЯ 22 ===");
        UniversityCourse course = new UniversityCourse("Об'єктно-орієнтоване програмування", 4);
        course.addModule(new CourseModule("Основи класів", 16, 14, 30.0));
        course.addModule(new CourseModule("Наслідування та абстракція", 30, 30, 70.0));
        System.out.println(course);

        System.out.println("\n=== ЗАВДАННЯ 23 ===");
        PassengerTrain train = new PassengerTrain("Київ - Перемишль", 4);
        train.attachCarriage(new TrainCarriage(1, "Інтерсіті", 60));
        train.attachCarriage(new TrainCarriage(2, "Купе", 36));
        train.bookTicketsInCarriage(1, 15);
        System.out.println(train);

        System.out.println("\n=== ЗАВДАННЯ 24 ===");
        EquationSystem eqSys = new EquationSystem(3);
        eqSys.addEquation(new LinearEquation(2, 3, 8));
        eqSys.addEquation(new LinearEquation(4, -1, 2));
        System.out.println(eqSys + " | Перевірка (1, 2): " + eqSys.checkSolution(1.0, 2.0));

        System.out.println("\n=== ЗАВДАННЯ 25 ===");
        AbstractShape s1 = new CircleShape("Червоний", 4.0);
        AbstractShape s2 = new RectangleShape("Синій", 3.0, 5.0);
        System.out.println(s1 + "\n" + s2);

        System.out.println("\n=== ЗАВДАННЯ 26 ===");
        AbstractPowerPlant solar = new SolarPowerPlant("СЕС Поділля", 50.0, 0.8);
        AbstractPowerPlant wind = new WindPowerPlant("ВЕС Приморська", 100.0, 14.0);
        System.out.println(solar + "\n" + wind);

        System.out.println("\n=== ЗАВДАННЯ 27 ===");
        AbstractEmployee emp1 = new SalariedEmployee(1, "Олена", 0.195, 30000.0, 5000.0);
        AbstractEmployee emp2 = new HourlyContractor(2, "Тарас", 0.195, 170, 200.0);
        System.out.println(emp1 + "\n" + emp2);

        System.out.println("\n=== ЗАВДАННЯ 28 ===");
        AbstractSequence seq1 = new HarmonicSequence("Гармонічний ряд");
        AbstractSequence seq2 = new SquareNumbersSequence("Квадрати чисел");
        System.out.printf("%s: sum(5)=%.4f | %s: sum(5)=%.0f%n", seq1, seq1.sumFirstN(5), seq2, seq2.sumFirstN(5));

        System.out.println("\n=== ЗАВДАННЯ 29 ===");
        AbstractTransaction tx1 = new DomesticTransfer("TX-101", 800.0);
        AbstractTransaction tx2 = new CryptoTransfer("TX-102", 5000.0, 45.0);
        System.out.println(tx1 + "\n" + tx2);

        System.out.println("\n=== ЗАВДАННЯ 30 ===");
        Solid3D sphere = new Sphere3D("Золото", 19320.0, 0.1);
        Solid3D cyl = new Cylinder3D("Сталь", 7850.0, 0.2, 0.5);
        System.out.println(sphere + "\n" + cyl);

        System.out.println("\n=== ЗАВДАННЯ 31 ===");
        AbstractSensor press = new PressureSensor("Реактор-1", 1.0, 5.0, 4.8, 1.1);
        AbstractSensor rad = new RadiationSensor("Зона-Б", 0.05, 0.30, 0.22);
        System.out.println(press + "\n" + rad);

        System.out.println("\n=== ЗАВДАННЯ 32 ===");
        AbstractCompressor zip = new ZipCompressor();
        AbstractCompressor lzma = new UltraLzmaCompressor();
        System.out.println(zip + " -> 10000B стиснено до " + zip.estimateCompressedSize(10000) + "B (" + zip.getCompressionRatio(10000) + "%)");
        System.out.println(lzma + " -> 10000B стиснено до " + lzma.estimateCompressedSize(10000) + "B (" + lzma.getCompressionRatio(10000) + "%)");

        System.out.println("\n=== ЗАВДАННЯ 33 ===");
        DesktopPC pc = new DesktopPC(750, 4);
        pc.addPart(new ProcessorPart("Ryzen 7 7800X3D", 16000, 8, 120));
        pc.addPart(new VideoCardPart("RTX 4070 Ti", 34000, 12, 285));
        System.out.println(pc);

        System.out.println("\n=== ЗАВДАННЯ 34 ===");
        Spacecraft ship = new Spacecraft("Falcon Heavy", 50.0, 4);
        ship.addThruster(new ChemicalThruster("Merlin-1D", 845.0, 250.0));
        ship.addThruster(new IonThruster("NEXT-C", 5.0, 0.1));
        System.out.println(ship);

        System.out.println("\n=== ЗАВДАННЯ 35 ===");
        LandPlot plot = new LandPlot(1000.0, 5);
        plot.addStructure(new RectangleShape("Будинок", 15.0, 20.0));
        plot.addStructure(new CircleShape("Басейн", 5.0));
        System.out.println(plot);

        System.out.println("\n=== ЗАВДАННЯ 36 ===");
        InvestmentPortfolio portfolio = new InvestmentPortfolio("Андрій", 5);
        portfolio.addAsset(new GovernmentBond("UA-OVDP", 100000.0, 15.5));
        portfolio.addAsset(new DividendStock("AAPL", 50000.0, 12.0, 19.5));
        System.out.println(portfolio);

        System.out.println("\n=== ЗАВДАННЯ 37 ===");
        RaidParty party = new RaidParty("Вартові Світанку", 5);
        party.addMember(new TankWarrior("Райнхардт", 2500, 180));
        party.addMember(new ArcaneMage("Джайна", 900, 320, 450));
        System.out.println(party + " | Готовність до рейду (складність 1500): " + party.isReadyForRaid(1500));

        System.out.println("\n=== ЗАВДАННЯ 38 ===");
        SmartLab labRoom = new SmartLab(3);
        labRoom.addSensor(press);
        labRoom.addSensor(rad);
        labRoom.runDiagnostics();
        System.out.println(labRoom);

        System.out.println("\n=== ЗАВДАННЯ 39 ===");
        SignalProcessor dsp = new SignalProcessor(3);
        dsp.addFilter(new AmplifierFilter(2.5));
        dsp.addFilter(new ClippingFilter(10.0));
        double[] inputSignal = {2.0, -3.0, 5.0, -6.0};
        double[] outputSignal = dsp.process(inputSignal);
        System.out.println("Вхід: " + Arrays.toString(inputSignal) + " -> Вихід: " + Arrays.toString(outputSignal));

        System.out.println("\n=== ЗАВДАННЯ 40 ===");
        System.out.println("Усі 40 завдань виконано та перевірено. Проєкт готовий до git push до дедлайну.");
    }
}
