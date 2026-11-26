package frc.robot;

public final class Constants {
  public static final class DriveConstants {
    // Motor CAN ID numaraları
    public static final int kLeftLeaderID = 1;
    public static final int kLeftFollowerID = 2;
    public static final int kRightLeaderID = 3;
    public static final int kRightFollowerID = 4;

    // Motor yön ayarları (Tank şaside bir taraf genellikle ters çevrilir)
    public static final boolean kLeftInverted = false;
    public static final boolean kRightInverted = true;

    // Akım limiti (NEO motorlar için standart güvenli değer)
    public static final int kCurrentLimit = 40;
  }

  public static final class OperatorConstants {
    // Driver Station kumanda portu
    public static final int kDriverControllerPort = 0;
  }
}
