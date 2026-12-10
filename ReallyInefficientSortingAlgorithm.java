import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class ReallyInefficientSortingAlgorithm {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int length = in.nextInt();
        int runs = in.nextInt();
        double totalSumTime = 0;
        int[] array = new int[length];
        SortVisualizer vis = new SortVisualizer(array);
        for(int i = 0; i<runs; i++){
            ArrayList<Integer> index = new ArrayList<>();
            for(int j = 0; j < length; j++){
                //index.add((int) ((j+1)*1000+Math.random()*1000));
                index.add(j+1);
            }

            for(int j = 0; j < length; j++){
                int indexNum = (int) (Math.random()*index.size());
                array[j] = index.remove(indexNum);
            }

            vis.reset(); 
            double startTime = System.nanoTime();
            long totalChecks = 0;
            long totalSwaps = 0;
            int lastSmall = Integer.MIN_VALUE;
            for(int j = 0; j < length; j++){
                int lastLarge=Integer.MAX_VALUE;
                int min = Integer.MAX_VALUE;
                int minIndex = 0;
                for(int k = 0; k < length; k++){
                    if(array[k] > lastSmall && array[k] < min){
                        min = array[k];
                        minIndex = k;
                    }
                    totalChecks++;
                }
                for(int k = 0; k < length; k++){
                    int max = Integer.MIN_VALUE;
                    int maxIndex = 0;
                    for(int l = 0; l < length; l++){
                        if(array[l] < lastLarge && array[l] > max){
                            max = array[l];
                            maxIndex = l;
                        }
                        totalChecks++;
                    }

                    lastLarge = max;
                    if(lastLarge <= min)
                        break;
                    if(minIndex > maxIndex){
                        vis.update(maxIndex, minIndex, 10000000);
                        array[maxIndex] = min;
                        array[minIndex] = max;
                        vis.update(maxIndex, minIndex, 10000000);
                        minIndex = maxIndex;
                        totalSwaps++;
                    }
                }
                lastSmall = min;
            }
            double endTime = System.nanoTime();
            double totalTime = endTime - startTime;
            totalSumTime += totalTime;
            println(Arrays.toString(array));
            println(totalChecks);
            println(totalSwaps);
            System.out.printf("%.0f ns%n", totalTime);
            System.out.printf("%.2f ms%n", totalTime / 1000000.0);
            System.out.printf("%.4f s%n", totalTime / 1000000000.0);
        }
        
        System.out.printf("%.0f ns%n", (totalSumTime / runs));
        System.out.printf("%.2f ms%n", (totalSumTime / runs) / 1000000.0);
        System.out.printf("%.4f s%n", (totalSumTime / runs) / 1000000000.0);

        in.close();
    }

    //region Print Helpers
    private static void println() { System.out.println(); }
    private static void println(Object obj) { System.out.println(obj); }
    private static void print(Object obj) { System.out.print(obj); }
    //endregion

}
