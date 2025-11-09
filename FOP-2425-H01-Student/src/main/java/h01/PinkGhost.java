package h01;

import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

import fopbot.Robot;
import h01.template.Families;
import h01.template.Ghost;
import h01.template.TickBased;
import h01.template.Util;

/**
 * The {@link PinkGhost} is a {@link Robot} that looks like a pink ghost.
 * It tries to move in a random direction.
 */
public class PinkGhost extends Robot implements Ghost, TickBased {
    /**
     * Creates a new {@link PinkGhost} at the given position.
     *
     * @param x the x-coordinate
     * @param y the y-coordinate
     */
    public PinkGhost(int x, int y) {
        super(x, y, Families.GHOST_PINK);
    }

    /**
     * Finds in how many directions the ghost can move and then turns a random
     * amount of times to the left.
     * The ghost then moves forward or turns to the left until it can move forward.
     */
    @Override
    @StudentImplementationRequired("H2.2")
    public void doMove() {
        int clear_wall=0;
        for (int i=0;i<4;i++){
          if (this.isFrontClear()) {
              clear_wall++;
          }
          this.turnLeft();
        }
        int r=Util.getRandomInteger(1, clear_wall );
        int j =0;
        for (int i=0;i<4;i++){
            if (this.isFrontClear()) {
                j++;
                if (j==r){
                    this.move();
                    break;
                }
            }
            this.turnLeft();

        }


    }


}


