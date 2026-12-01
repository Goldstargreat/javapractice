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
        System.out.println("car2.company: " + car2.company);
        System.out.println("car2.model: " + car2.model);
        System.out.println("car2.color: " + car2.color);
        System.out.println();

        // 생성자3 호출
        Car car3 = new Car("랭글러", "국방색", 250);
        System.out.println("car3.company: " + car3.company);
        System.out.println("car3.model: " + car3.model);
        System.out.println("car3.color: " + car3.color);
        System.out.println("car3.maxSpeed: " + car3.maxSpeed);
        System.out.println();
    }
}
