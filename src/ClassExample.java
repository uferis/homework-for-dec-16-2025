public class ClassExample {



    public static void main(String[] args) {
        String[] students = new String[12];
        students[0] = "Hanaka";
        students[1] = "Asuka";
        students[2] = "Todoroki";
        students[3] = "Ken";
        students[4] = "Shinji";
        students[5] = "Makoto";
        students[6] = "Takayama";
        students[7] = "Totoro";
        students[8] = "Zoro";
        students[9] = "Eren";
        students[10] = "Ichigo";
        students[11] = "Hiro";
        boolean isFound = false;

        for (int i = 0; i <= 10; i++) {
            System.out.println(students[i]);
        }
        for (int i = 0; i < students.length; i++){
            if (students[i].equals("Alice")){
                System.out.println(students[i]);
                isFound = true;
                break;
            }
        }
        if (!isFound){
            System.out.println("Student not found. Please don't cry");
        }
        // -----------------------

        int[][] grade = {
                {10, 10, 9, 10, 9},
                {6, 2, 9, 2, 6},
                {4, 5, 6, 2, 6},
                {4, 5, 9, 2, 6},
                {7, 5, 8, 2, 9},
                {4, 5, 9, 0, 9},
                {4, 1, 9, 2, 6},
                {4, 5, 9, 2, 6},
                {4, 5, 3, 2, 6},
                {4, 5, 9, 2, 6},
                {3, 5, 9, 1, 6},
                {10, 9, 7, 7, 10},
        };

        int sum = 0;
        int avg;
        //int temporaryAverage = 0;

        int[] avgerageTopThree = new int[3];
        avgerageTopThree[0] = -1;
        avgerageTopThree[1] = -1;
        avgerageTopThree[2] = -1;

        String[] namesTopThree = new String[3];
        namesTopThree[0] = "";
        namesTopThree[1] = "";
        namesTopThree[2] = "";

        for (int i = 0; i < grade.length; i++){
            //System.out.println(grade.length);
            for (int j = 0; j < grade[i].length; j++) {
                sum += grade[i][j];
            }

            avg = sum/grade[i].length;
            System.out.println(students[i] + " " + avg);
            sum = 0;

            if (avg > avgerageTopThree[0]){ // first place
                // moves the former top students down without removing their values
                avgerageTopThree[2] = avgerageTopThree[1];
                namesTopThree[2] = namesTopThree[1];

                avgerageTopThree[1] = avgerageTopThree[0];
                namesTopThree[1] = namesTopThree[0];

                avgerageTopThree[0] = avg;
                namesTopThree[0] = students[i];
            }else if (avg > avgerageTopThree[1]) { // second place
                avgerageTopThree[2] = avgerageTopThree[1];
                namesTopThree[2] = namesTopThree[1];

                avgerageTopThree[1] = avg;
                namesTopThree[1] = students[i];

            } else if (avg > avgerageTopThree[2]) { // third place
                avgerageTopThree[2] = avg;
                namesTopThree[2] = students[i];
            }
        }

        System.out.println("");
        for (int i = 0; i < avgerageTopThree.length; i++){
            System.out.println(i+1 + " " + namesTopThree[i] + " " + avgerageTopThree[i]);
        }

        //System.out.println(grade[0].length);

        //if (count != students.length-1) System.out.println("Student not found. Please don't cry :)");

    }
}