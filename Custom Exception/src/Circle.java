public class Circle {
    private double radius;
    private static int numberOfObjects;

    public Circle()throws InvalidRadiusException{// throws is to declare exception
        setRadius(1.0);
        numberOfObjects++;
    }
    public Circle()throws InvalidRadiusException{
        setRadius(radius);
        numberOfObjects++;
    }
    public void setRadius(double radius)throws InvalidRadiusException{
        if(radius >=0){
            this.radius = radius;

        }
        else{
            throw new InvalidRadiusException(radius)
        }
        public static int getNumberOfObjects(){
            return numberOfObjecs;
        }

    }
}
