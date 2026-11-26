package frc.robot.subsystems;

import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;

import edu.wpi.first.wpilibj.drive.DifferentialDrive;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.DriveConstants;

public class DriveSubsystem extends SubsystemBase {
  // 4 adet Spark Max motor sürücüsü (Fırçasız NEO motorlar için kBrushless)
  private final SparkMax m_leftLeader = new SparkMax(DriveConstants.kLeftLeaderID, MotorType.kBrushless);
  private final SparkMax m_leftFollower = new SparkMax(DriveConstants.kLeftFollowerID, MotorType.kBrushless);
  private final SparkMax m_rightLeader = new SparkMax(DriveConstants.kRightLeaderID, MotorType.kBrushless);
  private final SparkMax m_rightFollower = new SparkMax(DriveConstants.kRightFollowerID, MotorType.kBrushless);

  // WPILib Tank/Arcade sürüş kontrolcüsü
  private final DifferentialDrive m_drive = new DifferentialDrive(m_leftLeader, m_rightLeader);

  public DriveSubsystem() {
    // Temel motor yapılandırmaları
    SparkMaxConfig globalConfig = new SparkMaxConfig();
    SparkMaxConfig rightLeaderConfig = new SparkMaxConfig();
    SparkMaxConfig leftFollowerConfig = new SparkMaxConfig();
    SparkMaxConfig rightFollowerConfig = new SparkMaxConfig();

    // Ortak ayarlar: Fren modu ve akım limiti
    globalConfig
        .smartCurrentLimit(DriveConstants.kCurrentLimit)
        .idleMode(IdleMode.kBrake);

    // Sağ lider motor yönünü ters çevir
    rightLeaderConfig
        .apply(globalConfig)
        .inverted(DriveConstants.kRightInverted);

    // Sol takipçi motorun sol lideri takip etmesini sağla
    leftFollowerConfig
        .apply(globalConfig)
        .follow(m_leftLeader);

    // Sağ takipçi motorun sağ lideri takip etmesini sağla
    rightFollowerConfig
        .apply(globalConfig)
        .follow(m_rightLeader);

    // Ayarları motor sürücülere kalıcı olarak kaydet
    m_leftLeader.configure(globalConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    m_leftFollower.configure(leftFollowerConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    m_rightLeader.configure(rightLeaderConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    m_rightFollower.configure(rightFollowerConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
  }

  /**
   * Tek analog çubuk veya çift çubukla (ileri/geri + sağ/sol) sürüş metodu.
   *
   * @param fwd İleri/geri hız değeri (-1.0 ile 1.0 arası)
   * @param rot Dönüş hız değeri (-1.0 ile 1.0 arası)
   */
  public void arcadeDrive(double fwd, double rot) {
    m_drive.arcadeDrive(fwd, rot);
  }

  /**
   * Robotu tamamen durdurur.
   */
  public void stop() {
    m_drive.stopMotor();
  }

  @Override
  public void periodic() {
    // Her 20ms'de bir çalışır (isteğe bağlı sensör verisi okuma yeri)
  }
}
