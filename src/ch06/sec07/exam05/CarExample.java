package ch06.sec07.exam05;

public class CarExample
{
    public static void main(String[] args)
    {
        // 생성자 1 호출
        Car car1 = new Car("랭글러");
        System.out.println("car1.company: " + car1.company);
        System.out.println("car1.model: " + car1.model);
        System.out.println();

        // 생성자2 호출
        Car car2 = new Car("랭글러", "국방색");
        System.out.println("car1.company: " + car1.company);
        System.out.println("car1.model: " + car1.model);
        System.out.println("car1.color: " + car1.color);
        System.out.println();

        // 생성자3 호출
        Car car3 = new Car("랭글러", "국방색", 250);
        System.out.println("car1.company: " + car1.company);
        System.out.println("car1.model: " + car1.model);
        System.out.println("car1.color: " + car1.color);
        System.out.println("car1.maxSpeed: " + car1.maxSpeed);
        System.out.println();
    }
}
