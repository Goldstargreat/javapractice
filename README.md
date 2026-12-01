# ☕ Java 연습 저장소

자바 문법과 객체지향 개념을 **챕터별로 직접 따라 치고 실행해 보며** 익히는 연습 공간입니다.
예제는 `chXX.secXX.examXX` 패키지 구조로 정리합니다.

## 📁 폴더 구조

```
src/
└── chXX/                  # 챕터
    └── secXX/             # 절(섹션)
        └── examXX/        # 예제
            ├── ...java
            └── ...Example.java   # main 메서드가 있는 실행 클래스
```

## 📚 학습 기록

| 챕터 | 섹션 | 주제 | 예제 |
|------|------|------|------|
| ch06 클래스 | sec07 | 생성자 선언과 호출, 필드 초기화 (`this`), 생성자 오버로딩, 다른 생성자 호출 (`this()`) | exam01 ~ exam05 |
| ch07 상속 | sec03 | 부모 생성자 호출 (`super`) | exam01, exam02 |

> 새로운 예제를 추가할 때마다 이 표에 한 줄씩 추가합니다.

---

## ch06 클래스

### sec07 - 생성자 선언과 호출

`new` 연산자로 객체를 만들 때 **생성자가 호출되어 필드를 초기화하는 원리**와
`this`, 생성자 오버로딩, `this()`의 사용법을 익히는 예제입니다.

#### 📌 핵심 개념

- 생성자를 하나라도 직접 선언하면 컴파일러가 **기본 생성자를 자동으로 추가하지 않습니다.**
- 필드를 따로 초기화하지 않으면 기본값이 들어갑니다. (`String` 같은 참조 타입은 `null`, `int`는 `0`)
- 매개변수 이름이 필드 이름과 같으면, 필드 앞에 `this.`를 붙여 구분합니다.
- **생성자 오버로딩**: 매개변수가 다른 생성자를 여러 개 선언할 수 있고, `new` 할 때 넘긴 값의 개수·타입에 맞는 생성자가 호출됩니다.
- `this(...)`로 같은 클래스의 다른 생성자를 호출해 중복 코드를 줄입니다. 반드시 생성자의 **첫 줄**에 써야 합니다.

#### exam01 - 생성자 선언과 호출

| 파일 | 역할 |
|------|------|
| `Car.java` | 매개변수 생성자 `Car(String model, String color, int maxSpeed)`만 선언 |
| `CarExample.java` | 실행 클래스. 생성자에 값을 넘겨 객체 생성 |

```java
Car myCar = new Car("그랜져", "검정", 250);
// Car myCar = new Car(); // 기본 생성자 호출 못함 (컴파일 에러)
```

실행 결과
```
Car 생성자 호출: 그랜져, 검정, 250
```

#### exam02 - 생성자로 필드 초기화

| 파일 | 역할 |
|------|------|
| `Korean.java` | 필드 `nation`(초기값 `"대한민국"`), `name`, `ssn`과 생성자 `Korean(String n, String s)` |
| `KoreanExample.java` | 실행 클래스. `Korean` 객체 두 개를 생성 후 필드 출력 |

```java
public Korean(String n, String s) {
    name = n;
    ssn = s;
}
```

실행 결과
```
k1.nation: 대한민국
k1.name: 박자바
k1.ssn: 011225-1234567

k2.nation: 대한민국
k2.name: 김자바
k2.ssn: 020525-0654321
```

#### exam03 - this를 이용한 필드 초기화

| 파일 | 역할 |
|------|------|
| `Korean.java` | 매개변수 이름을 필드 이름과 같게 하고 `this.`로 필드를 구분 |

```java
public Korean(String name, String ssn) {
    this.name = name;   // this.name은 필드, name은 매개변수
    this.ssn = ssn;
}
```

> 이 예제에는 아직 실행 클래스(`...Example.java`)가 없습니다.

#### exam04 - 생성자 오버로딩

| 파일 | 역할 |
|------|------|
| `Car.java` | 매개변수 개수가 다른 생성자 4개 선언 (`Car()`, `Car(model)`, `Car(model, color)`, `Car(model, color, maxSpeed)`) |
| `CarExample.java` | 실행 클래스. 각 생성자로 객체 4개를 생성 후 필드 출력 |

```java
Car car1 = new Car();
Car car2 = new Car("랭글러");
Car car3 = new Car("랭글러", "국방색");
Car car4 = new Car("랭글러", "국방색", 200);
```

실행 결과
```
car1.company: Jeep

car2.company: Jeep
car2.model: 랭글러

car3.company: Jeep
car3.model: 랭글러
car3.color: 국방색

car4.company: Jeep
car4.model: 랭글러
car4.color: 국방색
car4.maxSpeed: 200
```

> 💡 모두 `new Car()`로 생성하면 `Car()`가 필드를 초기화하지 않기 때문에
> `model`, `color`는 `null`, `maxSpeed`는 `0`으로 출력됩니다.

#### exam05 - 다른 생성자 호출 (this())

| 파일 | 역할 |
|------|------|
| `Car.java` | 생성자 1, 2가 `this(...)`로 생성자 3을 호출해 필드 초기화를 한 곳에 모음 |
| `CarExample.java` | 실행 클래스. 생성자 1~3으로 객체를 생성 후 필드 출력 |

```java
Car(String model) {
    this(model, "은색", 250);     // 생성자 3 호출
}
Car(String model, String color) {
    this(model, color, 250);      // 생성자 3 호출
}
public Car(String model, String color, int maxSpeed) {
    this.model = model;
    this.color = color;
    this.maxSpeed = maxSpeed;
}
```

실행 결과
```
car1.company: Jeep
car1.model: 랭글러

car2.company: Jeep
car2.model: 랭글러
car2.color: 국방색

car3.company: Jeep
car3.model: 랭글러
car3.color: 국방색
car3.maxSpeed: 250
```

#### 🔍 필드 초기화 방법 비교

| 구분 | exam02 | exam03 | exam05 |
|------|--------|--------|--------|
| 매개변수 이름 | 필드와 다름 (`n`, `s`) | 필드와 같음 | 필드와 같음 |
| 필드 지정 방법 | `name = n;` | `this.name = name;` | `this.name = name;` |
| 생성자 간 중복 코드 | - | - | `this(...)`로 제거 |

---

## ch07 상속

### sec03 - 부모 생성자 호출 (super)

자식 객체를 생성할 때 **부모 생성자가 먼저 호출되는 원리**와
`super()` / `super(매개값)`의 사용법을 익히는 예제입니다.

#### 📌 핵심 개념

- 자식 객체를 만들면 **부모 객체가 먼저 생성**되고, 그 다음 자식 객체가 생성됩니다.
- 부모 생성자는 자식 생성자의 **맨 첫 줄**에서 `super(...)`로 호출합니다.
- `super()`를 생략하면 컴파일러가 자동으로 `super();`(부모의 기본 생성자 호출)를 넣어 줍니다.
- 부모에 **기본 생성자가 없고** 매개변수 생성자만 있으면, 자식 생성자에서 반드시
  `super(매개값, ...)`을 직접 써야 합니다. 쓰지 않으면 컴파일 에러가 발생합니다.

#### exam01 - 부모의 기본 생성자 호출

| 파일 | 역할 |
|------|------|
| `Phone.java` | 부모 클래스. 필드 `model`, `color`와 기본 생성자 `Phone()` |
| `SmartPhone.java` | 자식 클래스. `super();` 호출 후 상속받은 필드에 값 대입 |
| `SmartPhoneExample.java` | 실행 클래스. `SmartPhone` 객체 생성 후 필드 출력 |

```java
public SmartPhone(String model, String color) {
    super();              // 부모 기본 생성자 호출 (생략 가능)
    this.model = model;
    this.color = color;
    System.out.println("SmartPhone(String model, String color) 생성자 실행됨");
}
```

실행 결과
```
Phone() 생성자 실행
SmartPhone(String model, String color) 생성자 실행됨
모델: 갤럭시
색상: 은색
```

#### exam02 - 부모의 매개변수 생성자 호출

| 파일 | 역할 |
|------|------|
| `Phone.java` | 부모 클래스. 기본 생성자 없이 `Phone(String model, String color)`만 선언 |
| `SmartPhone.java` | 자식 클래스. `super(model, color);`로 부모 생성자에 값 전달 |
| `SmartPhoneExample.java` | 실행 클래스. `SmartPhone` 객체 생성 후 필드 출력 |

```java
public SmartPhone(String model, String color) {
    super(model, color);  // 부모 매개변수 생성자 호출 (생략 불가)
    System.out.println("SmartPhone(String model, String color) 생성자 실행됨");
}
```

실행 결과
```
Phone(String model, String color) 생성자 실행
SmartPhone(String model, String color) 생성자 실행됨
모델: 갤럭시
색상: 은색
```

> ⚠️ 현재 `exam02/SmartPhoneExample.java` 10번째 줄이 `myPhone.model`로 되어 있어
> **색상이 `갤럭시`로 출력**됩니다. `myPhone.color`로 고치면 `은색`이 출력됩니다.

#### 🔍 exam01 vs exam02

| 구분 | exam01 | exam02 |
|------|--------|--------|
| 부모 생성자 | 기본 생성자 `Phone()` | 매개변수 생성자 `Phone(model, color)` |
| 자식에서 호출 | `super();` | `super(model, color);` |
| `super` 생략 가능 여부 | 가능 (컴파일러가 자동 추가) | 불가능 (컴파일 에러) |
| 필드 초기화 위치 | 자식 생성자 | 부모 생성자 |

---

## ▶️ 실행 방법

**IDE (이클립스 / 인텔리제이)**
실행하려는 `...Example.java` 파일을 열고 Run 합니다.

**터미널**
```bash
# src 폴더에서
javac chXX/secXX/examXX/*.java
java chXX.secXX.examXX.클래스이름

# 예시
javac ch07/sec03/exam01/*.java
java ch07.sec03.exam01.SmartPhoneExample
```

## 🛠 개발 환경

- Language: Java
- IDE: IntelliJ IDEA
- JDK: 17
