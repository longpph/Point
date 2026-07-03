class Point2D {
    private float x = 0.0f;
    private float y = 0.0f;

    public Point2D() {
    }

    public Point2D(float x, float y) {
        this.x = x;
        this.y = y;
    }

    public float getX(){
        return x;
    }

    public float getY(){
        return y;
    }

    public void setX(float x) {
        this.x = x;
    }

    public void setY(float y) {
        this.y = y;
    }

    public void setXY(float x, float y) {
        this.x = x;
        this.y = y;
    }

    public float[] getXY() {
        return new float[] {x, y};
    }

    @Override
    public String toString() {
        return "(" + getX() + ", " + getY() + ")";
    }
}

class Point3D extends Point2D {
    private float z = 0.0f;

    public Point3D() {
    }

    public Point3D(float x, float y, float z) {
        super(x, y);
        this.z = z;
    }

    public float getZ() {
        return z;
    }

    public void setZ(float z) {
        this.z = z;
    }

    public float[] getXYZ() {
        return new float[] {getX(), getY(), z};
    }

    public void setXYZ(float x, float y, float z) {
        setXY(x, y);
        this.z = z;
    }

    @Override
    public String toString() {
         return "(" + getX() + ", " + getY() + ", " + getZ() + ")";
    }
}


public class Point {
    public static void main(String[] args) {

        Point2D p1 = new Point2D();

        System.out.println(p1);

        p1.setX(2.5f);
        p1.setY(4.5f);

        System.out.println(p1);

        p1.setXY(10.5f, 20.5f);

        System.out.println("X = " + p1.getX());
        System.out.println("Y = " + p1.getY());

        float[] xy = p1.getXY();

        System.out.println("Array:");
        System.out.println(xy[0] + " " + xy[1]);

        System.out.println(p1);

        Point3D p2 = new Point3D();

        System.out.println(p2);

        p2.setXYZ(1.5f, 2.5f, 3.5f);

        System.out.println(p2);

        System.out.println("X = " + p2.getX());
        System.out.println("Y = " + p2.getY());
        System.out.println("Z = " + p2.getZ());

        float[] xyz = p2.getXYZ();

        System.out.println("Array:");

        for (float value : xyz) {
            System.out.print(value + " ");
        }

        System.out.println();
        System.out.println(p2);
    }
}
