package Opps;

class Height {
    int feet;
    int inches;

    Height(int feet, int inches) {
        this.feet = feet;
        this.inches = inches;
    }

    int toInches() {
        return feet * 12 + inches;
    }

    static Height minHeight(Height[] arr) {
        Height min = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i].toInches() < min.toInches()) {
                min = arr[i];
            }
        }
        return min;
    }

    static Height maxHeight(Height[] arr) {
        Height max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i].toInches() > max.toInches()) {
                max = arr[i];
            }
        }
        return max;
    }

    static int difference(Height h1, Height h2) {
        return Math.abs(h1.toInches() - h2.toInches());
    }

    void display() {
        System.out.println(feet + "'" + inches + "''");
    }
}
public class Main {
    public static void main(String[] args) {

        Height[] heights = {
                new Height(6, 2),
                new Height(5, 9),
                new Height(5, 11)
        };

        Height min = Height.minHeight(heights);
        Height max = Height.maxHeight(heights);

        System.out.print("Minimum Height: ");
        min.display();

        System.out.print("Maximum Height: ");
        max.display();

        int diff = Height.difference(heights[0], heights[1]);
        System.out.println("Difference (in inches): " + diff);
    }
}
