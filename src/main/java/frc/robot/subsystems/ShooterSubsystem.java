
package frc.robot.subsystems;

import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.RelativeEncoder;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

import frc.robot.Constants.ShooterConstants;

public class ShooterSubsystem extends SubsystemBase {

    // Shooter motoru
    private final SparkMax m_shooterMotor =
        new SparkMax(ShooterConstants.kMotorID, MotorType.kBrushless);

    // NEO motorunun dahili encoder'ı
    private final RelativeEncoder m_shooterEncoder =
        m_shooterMotor.getEncoder();

    // Shooter'ın mevcut RPM değerini döndürür
    public double getShooterRPM() {
        return m_shooterEncoder.getVelocity();
    }

    public ShooterSubsystem() {

        // Motor konfigürasyonu
        SparkMaxConfig shooterConfig = new SparkMaxConfig();

        shooterConfig
            .smartCurrentLimit(ShooterConstants.kCurrentLimit)
            .idleMode(IdleMode.kCoast)
            .inverted(ShooterConstants.kMotorInverted);

        // Konfigürasyonu motora uygula
        m_shooterMotor.configure(
            shooterConfig,
            ResetMode.kResetSafeParameters,
            PersistMode.kPersistParameters
        );
    }

    // Açık çevrim motor kontrolü
    public void runShooter(double output) {

        // Motor çıkışını -1 ile 1 arasında sınırla
        double safeOutput = MathUtil.clamp(output, -1.0, 1.0);

        m_shooterMotor.setThrottle(safeOutput);
    }

    // Shooter motorunu durdur
    public void stop() {
        m_shooterMotor.stopMotor();
    }
}
