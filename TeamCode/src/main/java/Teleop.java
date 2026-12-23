import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

@TeleOp(name = "Teleop", group = "Teleop")
public class Teleop extends LinearOpMode {
    Robot robot = new Robot();

    @Override
    public void runOpMode(){
        telemetry.addData("Status", "Initialized");
        telemetry.update();
        robot.init(hardwareMap);

        robot.frontLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        robot.frontRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        robot.backRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        robot.backLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        waitForStart();
        resetRuntime();

        while (opModeIsActive()) {
            handleGamePad1();
        }
    }
    void handleGamePad1() {
      double y = -gamepad1.left_stick_y;
      double x = gamepad1.left_stick_x;
      double lx = -gamepad1.right_stick_x;

      double denominator = Math.max(Math.abs(y) + Math.abs(x) + Math.abs(lx), 1);

      double frontLeftPower = y+x-lx/denominator;
      double frontRightPower = y-x-lx/denominator;
      double backLeftPower = y-x+lx/denominator;
      double backRightPower = y+x+lx/denominator;

      robot.frontLeft.setPower(frontLeftPower);
      robot.frontRight.setPower(frontRightPower);
      robot.backLeft.setPower(backLeftPower);
      robot.backRight.setPower(backRightPower);
    }
}
