import java.util.Comparator;

//Класс для хранения пары (длина, количество)
public class LengthAndCount implements Comparable<LengthAndCount>{
    private int length; //длинна отрезка не должна меняться полсе создания объекта
    private int count;

    public LengthAndCount(int length){
        this.length=length;
        this.count=1;
    }

    public int getLength(){
        return length;
    }

    public int getCount(){
        return count;
    }

    public void incrementCount(){
        count++;
    }


    @Override
            public int compareTo(LengthAndCount o) { //сравнение двух объектов по  length
        return  Integer.compare(this.length, o.length); // compare - статический метод для сравнения целых чисел класса Integer
    }
}

