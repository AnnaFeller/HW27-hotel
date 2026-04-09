import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class BufferedReaderSumNumbers {
    public static void main(String[] args) {
        try(BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
while (true){
    System.out.println("enter numbers separate by space or type exit");
    String line = br.readLine();
    if(line==null|| line.equalsIgnoreCase("exit"))
        break;
    if(line.isBlank()){
        System.out.println("enter numbers please");
        continue;
    }
    String[]numbers = line.trim().split("\\D+");
    int sum = Arrays.stream(numbers)
            .filter(s->!s.isEmpty())
            .mapToInt(Integer::parseInt)
            .sum();
    System.out.println("sum = "+sum);
}
        }catch(IOException e){
e.printStackTrace();
        }
    }

}
