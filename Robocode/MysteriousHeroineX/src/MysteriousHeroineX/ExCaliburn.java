package MysteriousHeroineX;

import robocode.*;

public class ExCaliburn extends AdvancedRobot {

    double distancia = 0;

    public void run() {
        andar();
        setTurnRadarRight(60);
        execute();
    }

    public void andar() {
        setAhead(distancia);
        distancia = 0;
    }

    public void onHitWall() {
        setTurnLeft(180);
        setAhead(100);
        execute();
    }

    public void onHitByBullet() {
        setBack(100);
        execute();
    }

    public void onScannedRobot() {
        double absoluteBearing = getHeading() + e.getBearing();
    }
}
