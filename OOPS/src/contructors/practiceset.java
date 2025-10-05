package contructors;

import org.w3c.dom.css.Rect;

//Problem 1
class Cyclinder {
    private int radius;
    private int height;

    public Cyclinder(int radius, int height) {
        this.radius = radius;
        this.height = height;
    }

    public int getRadius() {
        return radius;
    }

    public void setRadius(int radius) {
        this.radius = radius;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public double surfaceArea() {
        return 2 * Math.PI * radius * radius * height;
    }
}

    class Rect {
        private int length;
        private int breadth;

        public Rect() {
            this.length = 4;
            this.breadth = 5;
        }

        public int getLength() {
            return length;
        }

        public int getBreadth() {
            return breadth;
        }
    }
        public Rect(int length, int breadth) {
            this.length = length;
            this.breadth = breadth;
        }



public class practiceset {
    public static void main(String[] args) {
//        Cyclinder c = new Cyclinder(9,12);
//        c.setHeight(12);
//        System.out.println(c.getHeight());
//        c.setRadius(4);
//        System.out.println(c.getRadius());
        //Problem 2
//        System.out.println(c.surfaceArea());
        Rect r=new Rect();
        System.out.println(r.);
        System.out.println(r.getLength);
    }
}
