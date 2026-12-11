Everybot mekanik olarak 5 ana alt sistemden (parça grubundan) oluşur:

1. Şasi ve Sürüş Sistemi (Drivetrain)

- KitBot / AndyMark AM14U Şasi: FRC takımlarına başlangıç kitinde verilen standart alüminyum 6 tekerlekli tank (differential drive) şasisidir.
- Sürüş Motorları ve Şanzımanlar: Genellikle her iki tarafta 2'şer adet olmak üzere toplam 4 adet CIM veya NEO motor ile bunlara bağlı Toughbox Mini dişli kutuları kullanılır.
- Tekerlekler: 6 inçlik HiGrip veya Colson tekerlekler (ortadaki tekerleklerin hafifçe aşağıda olduğu "drop-center" düzeniyle kolay dönüş sağlar).

2. Üst Yapı ve İskelet (Superstructure)

- Alüminyum Kutu Profiller (1x1 veya 2x1 inç): Mekanizmaları şasiye sabitlemek için kullanılan ana dikey ve çapraz destek kolonlarıdır.
- Bağlantı Elemanları: Köşe bentler (gusset), perçinler, cıvata-somun setleri ve temel ahşap (kontrplak) veya polikarbonat yan plakalar.

3. Oyun Parçası Mekanizmaları (Intake & Shooter / Arm)

Her sezonun oyun kurallarına göre şekillenen bu bölüm genellikle iki temel işlevi tek veya iki basit mekanizmada birleştirir:
- Toplama Mekanizması (Intake): Yerden oyun objelerini (top, halka, küp vb.) içeri çeken silikon/kauçuk tekerlekli veya mekanik silindirli dönen mil düzeneğidir. Genellikle 1 adet NEO 550 veya Bag/775pro motor ile tahrik edilir.
- Atıcı / Taşıyıcı Mekanizma (Launcher / Elevator / Arm): Toplanan oyun objesini hedefe fırlatan yüksek devirli tekerlekli (flywheel) atıcı veya hedef yüksekliğine kaldıran basit zincirli/ipli tek kademeli kol/asansör sistemidir.

4. Tırmanma Mekanizması (Climber)

- Kanca ve Makara Sistemi: Maç sonunda robotun kendini asabilmesi için tasarlanmış sabit veya teleskopik alüminyum kancalardır.
- Vinç (Winch) Motoru: Kancayı yukarı çekmek veya robotu halat/kayış yardımıyla yukarı kaldırmak için kullanılan yüksek torklu redüktörlü motor grubudur.

5. Elektronik ve Kontrol Bileşenleri

- Ana Kontrolcü ve Güç: roboRIO (1.0 veya 2.0), Güç Dağıtım Paneli (PDP / PDH), Voltaj Regülatörü (VRM) ve 12V 18Ah robot aküsü.
- Haberleşme ve Sürücüler: OpenMesh/Vivid-Hosting telsiz (radio), RSL sinyal lambası ve motorları kontrol eden Spark Max / Victor SPX motor sürücüleri.


## Shooter Subsystem

ShooterSubsystem, robotun oyun elemanlarını 
fırlatmak için kullanılan mekanizmasını kontrol eder.

### Donanım

- Motor: REV NEO Brushless
- Motor Kontrolcüsü: REV SPARK MAX
- Motor Sayısı: 1
- Motor Tipi: Brushless
- İletişim: CAN

### Çalışma Mantığı

Shooter mekanizmasında NEO motoru, Flywheel'i 
doğrudan döndürmektedir. Arada herhangi bir 
dişli veya kayış aktarımı bulunmamaktadır.

Bu nedenle motorun dönüş hızı ile Flywheel'in 
dönüş hızı birbirine eşittir.

### Encoder ve RPM Ölçümü

NEO motorunun dahili Encoder'ı kullanılarak 
motorun anlık dönüş hızı ölçülür.

REVLib aracılığıyla okunan hız değeri RPM 
(dakikadaki devir sayısı) cinsindendir.

### Hız Kontrolü

İlk aşamada motor, Open-Loop (açık çevrim) 
kontrol yöntemiyle çalıştırılmaktadır.

İlerleyen aşamalarda PID tabanlı Closed-Loop 
(kapalı çevrim) hız kontrolü eklenecektir.

Bu sistemde ölçülen RPM değeri ile hedef RPM 
değeri karşılaştırılarak motor çıkışı ayarlanacaktır.
