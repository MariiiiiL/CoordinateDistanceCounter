import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Runner {
    public static void main(String[]args){

        List<LengthAndCount> coordinats = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader("in.txt"))){
            String line;
            while ((line = reader.readLine())!=null){

                String[]parts = line.split("\\s*\\)\\s*\\(\\s*|\\s*\\(\\s*|\\s*\\)\\s*");
                if(parts.length<3) continue;

                String[] point1 = parts[1].split(";");
                String[] point2 = parts[2].split(";");

                double x1 = Double.parseDouble(point1[0].trim());
                double y1 = Double.parseDouble(point1[1].trim());
                double x2 = Double.parseDouble(point2[0].trim());
                double y2 = Double.parseDouble(point2[1].trim());

                double dx = x1 - x2;
                double dy = y1 - y2;
                int length = (int) Math.round(Math.sqrt(dx * dx + dy * dy));

                LengthAndCount key = new LengthAndCount(length);
                int index = Collections.binarySearch(coordinats,key);
                if(index >=0){
                    coordinats.get(index).incrementCount();
                } else {
                    coordinats.add(-index-1,key);
                }

            }
        } catch (FileNotFoundException e) {
            System.err.println("File not found");
        } catch (IOException e) {
            System.err.println("Error reading file" +e.getMessage());
        }
        coordinats.sort((a,b) -> Integer.compare(b.getCount(),a.getCount()));

        for(LengthAndCount lengthAndCount: coordinats){
            System.out.println(lengthAndCount.getLength() +";"+lengthAndCount.getCount());
        }
    }
}
