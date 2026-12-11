


import greenfoot.*;
import java.util.List;

public class SecurityDrone extends Actor {

    private int patrolSpeed = 2;
    private int chaseSpeed = 4;
    private int direction = -1;
    private int detectionRange = 400;

    public void act() {

        StaticShiftWorld world = (StaticShiftWorld) getWorld();

        if (world.isGameOver()) {
            return;
        }

        List<Robot> robots = world.getObjects(Robot.class);

        if (robots.isEmpty()) {
            return;
        }

        Robot player = robots.get(0);

        int distance = Math.abs(player.getX() - getX());

        // Chase the player when close enough
        if (distance <= detectionRange) {

            if (player.getX() > getX()) {
                setLocation(getX() + chaseSpeed, getY());
            } else if (player.getX() < getX()) {
                setLocation(getX() - chaseSpeed, getY());
            }

        } else {

            // Patrol when the player is far away
            setLocation(getX() + patrolSpeed * direction, getY());

            if (getX() >= 800) {
                direction = -1;
            }

            if (getX() <= 200) {
                direction = 1;
            }
        }
    }
}


