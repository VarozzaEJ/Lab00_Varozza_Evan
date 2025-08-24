import java.io.File;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.Scanner;

public class GridMonitor implements GridMonitorInterface {
    private int rows, columns;
    private double [][] gridData, surroundingSumGrid, surroundingAvgGrid, deltaGrid;
    private boolean [][] dangerGrid;
    private String gridString;

    public GridMonitor(String fileName) throws FileNotFoundException {
        File myFile = new File(fileName);
        Scanner scanner = new Scanner(myFile);
        //NOTE read first line to get # of rows and # of columns
        //NOTE Instantiate the arrays and assign to their props
        //NOTE Read the raw data in and store in the gridData array

        //Parse the string value as an integer and assign its value.
        this.rows = Integer.parseInt(scanner.next());
        this.columns = Integer.parseInt(scanner.next());

        this.gridData = new double[this.rows][this.columns];

        while(scanner.hasNext()) {
            for(int i = 0; i < this.gridData.length; i++) {
                for(int j = 0; j < this.gridData[i].length; j++) {
                    // System.out.print(scanner.next());
                    this.gridData[i][j] = Double.parseDouble(scanner.next());
                    System.out.println(this.gridData[i][j]);
                }
            }
        }
        System.out.println(Arrays.deepToString(this.gridData));
        


        scanner.close();
    }

    //NOTE Getter Methods

    public double [][] getBaseGrid() {
        return this.gridData;
    }


    public double [][] getSurroundingSumGrid() {
        return this.surroundingSumGrid;
    }

    public double [][] getSurroundingAvgGrid() {
        return this.surroundingAvgGrid;
    }

    public double [][] getDeltaGrid() {
        return this.deltaGrid;
    }

    public boolean[][] getDangerGrid() {
        return this.dangerGrid;
    }

    // public String toString() {
        
    // }
}
