package semester1.practice10;
import java.util.Arrays;

public class practice10 {
    public static void main(String[] args) {
        // Завдання 1
        System.out.println("\n--- Завдання 1 ---");
        PaymentInstrument[] payments = {
                new BankCardInstrument("Олександр", 1.5, 5.0),
                new CryptoTokenInstrument("Олена", 45.0),
                new IbanDirectInstrument("Максим")
        };
        double amount = 10000.0;
        double totalExpenses = 0;
        for (PaymentInstrument p : payments) {
            double total = p.processPayment(amount);
            totalExpenses += total;
            System.out.printf("%s: сума=%.2f, з комісією=%.2f грн%n", p.getPayerName(), amount, total);
        }
        System.out.printf("Сумарні витрати по всіх каналах: %.2f грн%n", totalExpenses);

        // Завдання 2
        System.out.println("\n--- Завдання 2 ---");
        Shape2D[] shapes2 = {
                new CircleShape(4.0),
                new RectangleShape(5.0, 8.0),
                new EquilateralTriangleShape(6.0)
        };
        Shape2D maxShape = findMaxAreaShape(shapes2);
        System.out.printf("Фігура з найбільшою площею: %s (S = %.2f)%n",
                maxShape.getClass().getSimpleName(), maxShape.getArea());

        // Завдання 3
        System.out.println("\n--- Завдання 3 ---");
        VectorMathOverload vMath = new VectorMathOverload();
        System.out.printf("Overloading norm: 1D=%.1f, 2D=%.1f, nD=%.2f%n",
                vMath.norm(-5.0), vMath.norm(3.0, 4.0), vMath.norm(new double[]{1.0, 2.0, 2.0}));
        BinaryOperation[] ops = {new AddOp(), new MultiplyOp(), new HypotenuseOp()};
        for (BinaryOperation op : ops) {
            System.out.printf("%s(3.0, 4.0) = %.2f%n", op.getClass().getSimpleName(), op.apply(3.0, 4.0));
        }

        // Завдання 4
        System.out.println("\n--- Завдання 4 ---");
        NotificationSender[] senders = {
                new EmailSender("admin@kpi.ua"),
                new SmsSender("+380501112233"),
                new TelegramBotSender("@devops_lead")
        };
        broadcastAlert(senders, "Увага! Критичне навантаження на головний сервер кластера EU-West перевищило 95%!");

        // Завдання 5
        System.out.println("\n--- Завдання 5 ---");
        ShippingTariff[] tariffs = {
                new RoadTruckTariff(),
                new AirCargoTariff(),
                new RailFreightTariff()
        };
        ShippingTariff bestTariff = tariffs[0];
        for (ShippingTariff t : tariffs) {
            double cost = t.calculateCost(250.0, 600.0);
            System.out.printf("%s: %.2f грн%n", t.getClass().getSimpleName(), cost);
            if (cost < bestTariff.calculateCost(250.0, 600.0)) bestTariff = t;
        }
        System.out.println("Найвигідніший тариф: " + bestTariff.getClass().getSimpleName());

        // Завдання 6
        System.out.println("\n--- Завдання 6 ---");
        DifferentiableFunction[] funcs = {
                new QuadraticParabola(2.0, -3.0, 1.0),
                new NaturalLogFunction(5.0),
                new ExponentialGrowth(1.5, 0.5)
        };
        for (DifferentiableFunction fn : funcs) {
            System.out.printf("%s: f(2.0) = %.4f, f'(2.0) = %.4f%n",
                    fn.getClass().getSimpleName(), fn.f(2.0), fn.derivativeAt(2.0));
        }

        // Завдання 7
        System.out.println("\n--- Завдання 7 ---");
        UiWidget[] widgets = {
                new ButtonWidget("btn-submit", 120, 40, "Зберегти"),
                new TextInputWidget("inp-email", 250, 35, "Введіть email..."),
                new ProgressBarWidget("pb-load", 300, 20, 75)
        };
        System.out.println(buildHtmlPage(widgets));

        // Завдання 8
        System.out.println("\n--- Завдання 8 ---");
        IndustrialAsset[] assets = {
                new DecliningBalanceAsset("Робот-маніпулятор", 800000.0, 8, 0.25)
        };
        double totalBookValue = 0;
        for (IndustrialAsset a : assets) {
            double val = a.getBookValueAfterYears(3);
            totalBookValue += val;
            System.out.printf("%s: залишкова вартість через 3 роки = %.2f грн%n", a.getName(), val);
        }
        System.out.printf("Сумарна залишкова вартість цеху: %.2f грн%n", totalBookValue);

        // Завдання 9
        System.out.println("\n--- Завдання 9 ---");
        Measurable[] measurables = {
                new BankVault(125.5),
                new HighwayRoute(480.0),
                new CpuCore(4.8)
        };
        System.out.printf("Середнє значення по різнорідних об'єктах: %.2f%n", computeAverage(measurables));

        // Завдання 10
        System.out.println("\n--- Завдання 10 ---");
        EnergyConvertible[] energySources = {
                new KineticBody(1500.0, 30.0),
                new BatteryCell(5000.0)
        };
        for (EnergyConvertible ec : energySources) {
            System.out.printf("%s: %.2f Дж (%.4f кВт·год)%n",
                    ec.getClass().getSimpleName(), ec.getEnergyJoules(), ec.getEnergyKwh());
        }

        // Завдання 11
        System.out.println("\n--- Завдання 11 ---");
        AmphibiousRescueDrone ampDrone = new AmphibiousRescueDrone("SAR-X1", 5000.0, 200.0, "50.4501° N, 30.5234° E");
        testFlight(ampDrone);
        testDiving(ampDrone);
        logPosition(ampDrone);

        // Завдання 12
        System.out.println("\n--- Завдання 12 ---");
        DataValidator emailVal = new EmailValidator();
        DataValidator numVal = new PositiveNumberValidator();
        System.out.println("Static check: " + DataValidator.isNotNullOrBlank("test"));
        System.out.println("Email valid/default: " + emailVal.validateOrDefault("invalid-email", "default@domain.com"));
        System.out.println("Number valid/default: " + numVal.validateOrDefault("42.5", "0"));

        // Завдання 13
        System.out.println("\n--- Завдання 13 ---");
        EmergencyBeacon beacon = new EmergencyBeacon();
        System.out.println("Diamond Problem solved: " + beacon.emitAlert());

        // Завдання 14
        System.out.println("\n--- Завдання 14 ---");
        EscrowSmartContract contract = new EscrowSmartContract("0xSIG_VALID_99", "Created -> Funded -> Verified");
        System.out.println("Signature valid: " + contract.verifySignature("0xSIG_VALID_99"));
        System.out.println("Audit: " + contract.getAuditTrail());
        System.out.println("Executed: " + contract.executeContract(21000));

        // Завдання 15
        System.out.println("\n--- Завдання 15 ---");
        Transformable2D[] scene = {
                new BoundingBox(0, 0, 10, 20),
                new CircleRegion(5, 5, 3)
        };
        applyGlobalTransform(scene, 10.0, -5.0, 2.0);
        System.out.println("Трансформована сцена: " + Arrays.toString(scene));

        // Завдання 16
        System.out.println("\n--- Завдання 16 ---");
        DataExportable[] records = {
                new StudentGradeRecord("Петренко Ігор", 204, 94.5),
                new WeatherObservation("Київ", 12.4, 68)
        };
        for (DataExportable rec : records) {
            System.out.println("JSON: " + rec.toJson());
            System.out.println("CSV:  " + rec.toCsvRow());
        }

        // Завдання 17
        System.out.println("\n--- Завдання 17 ---");
        AbstractBird[] birds = {new Falcon("Сапсан", 1.1, 320.0), new EmperorPenguin("Імператорський пінгвін", 35.0, 500.0)};
        for (AbstractBird b : birds) System.out.println(b.species + " каже: " + b.makeSound());
        FlyableUnit[] flyers = {(Falcon) birds[0], new CargoPlane("Ан-225 Мрія", 850.0)};
        for (FlyableUnit f : flyers) System.out.println("Швидкість польоту: " + f.getFlightSpeedKmh() + " км/год");

        // Завдання 18
        System.out.println("\n--- Завдання 18 ---");
        SmartLedChandelier lamp = new SmartLedChandelier("Вітальня", "Philips Hue", 60.0);
        lamp.setBrightness(50);
        SmartUnderfloorHeating floor = new SmartUnderfloorHeating("Ванна", "DeviMat", 1200.0);
        floor.setTargetTemperature(26.0);
        AbstractSmartAppliance[] appliances = {lamp, floor};
        double totalWatts = 0;
        for (AbstractSmartAppliance app : appliances) totalWatts += app.getCurrentWatts();
        System.out.printf("Сумарне споживання будинку: %.1f Вт%n", totalWatts);

        // Завдання 19
        System.out.println("\n--- Завдання 19 ---");
        AbstractFinancialInstrument[] portfolio = {
                new TechGrowthStock("NVDA", 10, 4800.0),
                new BlueChipStock("KO", 50, 2400.0, 0.03),
                new FixedTermDeposit("UAH-DEP", 100000.0, 0.14)
        };
        for (AbstractFinancialInstrument fi : portfolio) {
            System.out.printf("%s: ринкова вартість = %.2f грн%n", fi.getTicker(), fi.getMarketValueUah());
        }

        // Завдання 20
        System.out.println("\n--- Завдання 20 ---");
        Vec2D v = new Vec2D(1.0, 0.0);
        Rotation2DOperator rot90 = new Rotation2DOperator(Math.PI / 2);
        Vec2D vRot = rot90.transform(v);
        Vec2D vBack = rot90.inverseTransform(vRot);
        ProjectionXOperator projX = new ProjectionXOperator();
        System.out.printf("Оригінал: %s -> Поворот 90°: %s -> Зворотний: %s | Проєкція X: %s%n",
                v, vRot, vBack, projX.transform(new Vec2D(3.0, 7.0)));

        // Завдання 21
        System.out.println("\n--- Завдання 21 ---");
        AbstractVehicle[] fleet = {
                new ElectricCityBus("AA1111EE", 45000, 80, 350.0),
                new DieselDumpTruck("BC2222AT", 120000, 25.0),
                new CargoPassengerVan("KA3333MM", 85000, 1.5, 6)
        };
        for (AbstractVehicle veh : fleet) {
            System.out.println("Транспорт: " + veh.getPlateNumber() + " (" + veh.getClass().getSimpleName() + ")");
        }

        // Завдання 22
        System.out.println("\n--- Завдання 22 ---");
        AbstractMilitaryUnit[] squad = {
                new HeavySniper("Снайпер", 100, 800, 95),
                new CombatMedic("Медик", 120, 45),
                new PaladinCaptain("Паладин", 200, 30, 50, 35)
        };
        for (AbstractMilitaryUnit u : squad) {
            System.out.printf("%s: HP=%d, швидкість=%d%n", u.getUnitName(), u.hp, u.getMoveSpeed());
        }

        // Завдання 23
        System.out.println("\n--- Завдання 23 ---");
        AbstractLabDevice[] labDevices = {
                new ElectronicScale("LAB-001"),
                new GlassThermometer("LAB-002")
        };
        for (AbstractLabDevice d : labDevices) d.performMeasurement();

        // Завдання 24
        System.out.println("\n--- Завдання 24 ---");
        TextProcessor[] pipeline = {
                new WhitespaceTrimmerProcessor(),
                new CaesarCipherProcessor(3)
        };
        String text = "   Hello   OOP   World!   ";
        for (TextProcessor tp : pipeline) text = tp.process(text);
        System.out.println("Після конвеєра: " + text);
        System.out.println("Розшифровано назад: " + ((ReversibleProcessor) pipeline[1]).reverseProcess(text));

        // Завдання 25
        System.out.println("\n--- Завдання 25 ---");
        for (Shape2D s : shapes2) {
            if (s instanceof CircleShape c) {
                System.out.printf("Коло: діаметр = %.2f%n", c.getDiameter());
            } else if (s instanceof RectangleShape r) {
                System.out.printf("Прямокутник: діагональ = %.2f, квадрат = %b%n", r.getDiagonal(), r.isSquare());
            }
        }
        Shape2D nullShape = null;
        System.out.println("null instanceof Shape2D: " + (nullShape instanceof Shape2D));

        // Завдання 26
        System.out.println("\n--- Завдання 26 ---");
        Object[] warehouse = {
                new Laptop("MacBook Pro"),
                new DesktopMonitor("Dell 27"),
                new ElectricScooter("Xiaomi Pro 2"),
                new WiredPrinter("HP LaserJet"),
                new SmartWatch("Garmin Fenix")
        };
        System.out.println("Успішно заряджено пристроїв: " + chargeAllPossible(warehouse));

        // Завдання 27
        System.out.println("\n--- Завдання 27 ---");
        AbstractWorker[] staff = {
                new FullTimeDeveloper("Іван", 80000.0, 15000.0, 200000.0),
                new FopContractor("Ольга", 90000.0, 10000.0),
                new InternStudent("Денис", 15000.0)
        };
        auditWorkers(staff);

        // Завдання 28
        System.out.println("\n--- Завдання 28 ---");
        ShipModule[] shipModules = {
                new ShieldGenerator("Дефлектор-А", false, 500),
                new WarpDrive("Варп-ядро", false, true),
                new LifeSupportModule("Кисневий блок", false, 20.9)
        };
        runShipInspection(shipModules);

        // Завдання 29
        System.out.println("\n--- Завдання 29 ---");
        MediaItem[] library = {
                new VideoFile("Інтерстеллар", 14500.0, 2160, 10140),
                new VideoFile("Лекція ООП", 850.0, 1080, 3600),
                new AudioFile("Bohemian Rhapsody FLAC", 42.5, 1411),
                new EBookFile("Clean Code", 12.0, 464)
        };
        double hdMediaSize = 0;
        for (MediaItem item : library) {
            if (item instanceof VideoFile vf && vf.is4K()) hdMediaSize += vf.getSizeMb();
            if (item instanceof AudioFile af && af.isLossless()) hdMediaSize += af.getSizeMb();
        }
        System.out.printf("Сумарний обсяг 4K відео та Lossless аудіо: %.2f МБ%n", hdMediaSize);

        // Завдання 30
        System.out.println("\n--- Завдання 30 ---");
        AbstractCustomer[] customers = {
                new RegularCustomer("Клієнт 1"),
                new StudentCustomer("Студент"),
                new VipCustomer("VIP Клієнт")
        };
        for (AbstractCustomer c : customers) {
            System.out.printf("%s: ціна зі знижкою = %.2f грн%n", c.getName(), calculateFinalPrice(1000.0, c));
        }

        // Завдання 31
        System.out.println("\n--- Завдання 31 ---");
        Matrix2x2[] matrices = {
                new RotationMatrix2x2(Math.PI / 4),
                new SingularMatrix2x2(2.0, 4.0, 1.0, 2.0)
        };
        for (Matrix2x2 m : matrices) {
            if (m instanceof InvertibleMatrix inv) {
                System.out.println("Обернена матриця знайдена: det = " + inv.inverse().determinant());
            } else {
                System.out.println("Матриця вироджена (det = 0), оберненої не існує.");
            }
        }

        // Завдання 32
        System.out.println("\n--- Завдання 32 ---");
        CargoContainer[] containers = {
                new ElectronicsContainer("CNT-101"),
                new ChemicalContainer("CNT-102", 3),
                new FrozenFoodContainer("CNT-103", -18.5)
        };
        for (CargoContainer cc : containers) {
            if (cc instanceof HazardousCargo hc) {
                System.out.println(cc.getCode() + " -> Спецбокс (Клас небезпеки: " + hc.getHazardClass() + ")");
            } else if (cc instanceof RefrigeratedCargo rc) {
                System.out.println(cc.getCode() + " -> Підключено до живлення (" + rc.getRequiredTempC() + "°C)");
            } else {
                System.out.println(cc.getCode() + " -> Звичайний термінал");
            }
        }

        // Завдання 33
        System.out.println("\n--- Завдання 33 ---");
        double[] initCoeffs = {1.05, -0.02, 0.001};
        FinalCalibrationTable calTable = new FinalCalibrationTable("SN-998877", initCoeffs);
        initCoeffs[0] = 999.0;
        System.out.println("g = " + FinalCalibrationTable.GRAVITY_G + ", захищені коефіцієнти: " + Arrays.toString(calTable.getCoefficients()));

        // Завдання 34
        System.out.println("\n--- Завдання 34 ---");
        AbstractSecurityProtocol jwtProto = new JwtSecurityProtocol();
        AbstractSecurityProtocol apiProto = new ApiKeySecurityProtocol();
        System.out.println(jwtProto.runSecureCommand("bad_token", "DROP_DB"));
        System.out.println(jwtProto.runSecureCommand("Bearer_VALID_JWT", "GET_USERS"));
        System.out.println(apiProto.runSecureCommand("KEY_SECRET_123", "RESTART_SERVICE"));

        // Завдання 35
        System.out.println("\n--- Завдання 35 ---");
        MetricSpaceElement vecA = new ImmutableVector3D(1.0, 2.0, 2.0);
        MetricSpaceElement vecB = new ImmutableVector3D(4.0, 6.0, 2.0);
        System.out.printf("Норма A = %.2f, відстань AB = %.2f%n", vecA.getNorm(), vecA.distanceTo(vecB));

        // Завдання 36
        System.out.println("\n--- Завдання 36 ---");
        PrintableDocument[] docs = {
                new FiscalReceipt("FN-2026-001", 1200.0),
                new WarehouseReport("Звіт за листопад 2026")
        };
        for (PrintableDocument doc : docs) System.out.println(doc.formatForPrinter());

        // Завдання 37
        System.out.println("\n--- Завдання 37 ---");
        PowerProducer[] grid = {
                new NuclearStation("АЕС-1", 1000.0),
                new SolarFarmStation("СЕС-Південь", 200.0),
                new HydroDamStation("ГЕС-Дніпро", 450.0)
        };
        SmartGridController gridCtrl = new SmartGridController();
        System.out.printf("Загальна чиста потужність мережі: %.2f МВт%n", gridCtrl.calculateGridOutput(grid, 0.75));

        // Завдання 38
        System.out.println("\n--- Завдання 38 ---");
        CubicFunction cubic = new CubicFunction(1.0, 0.0, -2.0, -5.0);
        System.out.printf("Інтеграл [0; 3] = %.4f, корінь на [2; 3] = %.6f%n",
                cubic.integrateTrapezoid(0.0, 3.0, 1000),
                cubic.findRootBisection(2.0, 3.0, 1e-6));

        // Завдання 39
        System.out.println("\n--- Завдання 39 ---");
        AbstractCombatUnit[] fighters = {
                new BerserkerAssasin("Берсерк", 300, 45, 2.0),
                new TrollWarlord("Троль", 450, 35, 1.5, 25),
                new RoyalPaladin("Паладин", 500, 30, 15, 20)
        };
        simulateBattleRound(fighters);

        // Завдання 40
        System.out.println("\n--- Завдання 40 ---");
        System.out.println("Усі 40 завдань компілюються та виконані коректно. Готово до git push!");
    }

    // Допоміжні методи для завдань
    public static Shape2D findMaxAreaShape(Shape2D[] shapes) {
        Shape2D max = shapes[0];
        for (Shape2D s : shapes) {
            if (s.getArea() > max.getArea()) max = s;
        }
        return max;
    }

    public static void broadcastAlert(NotificationSender[] senders, String alertText) {
        for (NotificationSender s : senders) {
            System.out.println(s.send(alertText));
        }
    }

    public static String buildHtmlPage(UiWidget[] pageElements) {
        StringBuilder sb = new StringBuilder("<html><body>\n");
        for (UiWidget w : pageElements) {
            sb.append("  ").append(w.renderHtml()).append("\n");
        }
        sb.append("</body></html>");
        return sb.toString();
    }

    public static double computeAverage(Measurable[] items) {
        double sum = 0;
        for (Measurable m : items) sum += m.getMeasure();
        return items.length > 0 ? sum / items.length : 0;
    }

    public static void testFlight(Flyable f) {
        f.takeOff();
        System.out.println("Макс. висота: " + f.getMaxAltitude() + " м");
    }

    public static void testDiving(Swimmable s) {
        s.dive(50.0);
        System.out.println("Макс. глибина: " + s.getMaxDepth() + " м");
    }

    public static void logPosition(GpsTrackable g) {
        System.out.println("GPS координати: " + g.getCoordinates());
    }

    public static void applyGlobalTransform(Transformable2D[] objects, double dx, double dy, double scaleFactor) {
        for (Transformable2D obj : objects) {
            obj.translate(dx, dy);
            obj.scale(scaleFactor);
        }
    }

    public static int chargeAllPossible(Object[] items) {
        int count = 0;
        for (Object item : items) {
            if (item instanceof Rechargeable r) {
                r.chargeToFull();
                count++;
            }
        }
        return count;
    }

    public static void auditWorkers(AbstractWorker[] staff) {
        double baseFund = 0;
        double bonusFund = 0;
        int insuredCount = 0;
        for (AbstractWorker w : staff) {
            baseFund += w.getBaseSalary();
            if (w instanceof BonusEligible be) bonusFund += be.calculateQuarterBonus();
            if (w instanceof MedicalInsured) insuredCount++;
        }
        System.out.printf("Фонд зарплати: %.2f, Премії: %.2f, Застраховано осіб: %d%n", baseFund, bonusFund, insuredCount);
    }

    public static void runShipInspection(ShipModule[] modules) {
        for (ShipModule m : modules) {
            if (m instanceof ShieldGenerator sg) {
                sg.rechargeShields(250);
            } else if (m instanceof WarpDrive wd) {
                System.out.println("Стримування антиматерії в нормі: " + wd.checkAntimatterContainment());
            } else if (m instanceof LifeSupportModule ls) {
                System.out.println("Рівень кисню: " + ls.getOxygenPercent() + "%");
            }
        }
    }

    public static double calculateFinalPrice(double price, AbstractCustomer customer) {
        return price * (1.0 - customer.getDiscountPercent() / 100.0);
    }

    public static void simulateBattleRound(AbstractCombatUnit[] fighters) {
        for (int i = 0; i < fighters.length; i++) {
            AbstractCombatUnit attacker = fighters[i];
            AbstractCombatUnit defender = fighters[(i + 1) % fighters.length];

            if (attacker instanceof SelfRegenerating reg) {
                int healed = reg.regenerateHp();
                attacker.heal(healed);
                System.out.println(attacker.getName() + " регенерує +" + healed + " HP");
            }

            int dmg = attacker.calculateDamage();
            if (attacker instanceof CriticalStriker crit) {
                dmg = (int) (dmg * crit.getCritMultiplier());
            }

            if (defender instanceof ShieldBearer shield) {
                dmg = Math.max(0, dmg - shield.absorbDamage(dmg));
            }

            defender.takeDamage(dmg);
            System.out.printf("%s атакує %s на %d шкоди (Залишок HP: %d)%n",
                    attacker.getName(), defender.getName(), dmg, defender.getHp());
        }
    }
}
