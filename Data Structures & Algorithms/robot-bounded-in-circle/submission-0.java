class Solution {
    public boolean isRobotBounded(String instructions) {
        int direction = 0;
        int[] origin = {0, 0};

        for (int i = 0; i < instructions.length(); i++) {
            char curr = instructions.charAt(i);

            // lets handle direction:
            if (curr == 'R') {
                if (direction == 3) {
                    direction = 0;
                }
                else {
                    direction++;
                }
            } else if (curr == 'L') {
                if (direction == 0) {
                    direction = 3;
                }
                else {
                    direction--;
                }
            }
            // this covers movement:
            else if (curr == 'G' && direction == 0) {
                origin[0] = origin[0] + 1;
            } else if (curr == 'G' && direction == 1) {
                origin[1] = origin[1] + 1;
            } else if (curr == 'G' && direction == 3) {
                origin[1] = origin[1] - 1;
            } else {
                // for direction S when curr is G
                origin[0] = origin[0] - 1;
            }
        }

        // now there are four possibilities:
        // if final origin == 0,0 then return true:
        if (origin[0] == 0 && origin[1] == 0) {
            return true;
        }
        // if final origin != 0,0 and direction == N then return false:
        else if ((origin[0] != 0 || origin[1] != 0) && direction == 0) {
            return false;
        } else {
            // if final origin != 0,0 and direction != N then return true.
            return true;
        }
    }
}

// input = "GR"

// (0,0)

// curr direction = 'N'

// G -> (1,0)
// current direction still north.

// R -> (1,0)
// current direction right but still standing at (1,0)
// curr direction R

// G -> (1, 1)
// curr direction R

// R -> (1,1)
// curr direction S

// G -> (0,1)
// curr direction S

// R -> (0,1)
// curr direction Left L

// G -> (0,0)