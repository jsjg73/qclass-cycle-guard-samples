# qclass-cycle-guard-samples

QueryDSL Q-class 순환 참조 감지 플러그인 튜토리얼용 샘플 프로젝트.

## 샘플 구성

| 디렉토리 | 빌드 도구 | 플러그인 |
|----------|----------|----------|
| `gradle-sample/` | Gradle | [qclass-cycle-guard-plugin](https://github.com/jsjg73/qclass-cycle-guard-plugin) |
| `maven-sample/` | Maven | [qclass-cycle-guard-maven-plugin](https://github.com/jsjg73/qclass-cycle-guard-maven-plugin) |

## 시나리오

`Order`와 `Customer` 엔티티가 서로 `@ManyToOne`으로 참조합니다.

```
Order.customer   → Customer  →  QOrder ← QCustomer
Customer.latestOrder → Order  →  QCustomer ← QOrder
```

QueryDSL이 생성한 `QOrder` ↔ `QCustomer` 간 순환 참조를 빌드 시점에 감지합니다.

## 실행

### Gradle

```bash
cd gradle-sample
./gradlew build
```

빌드 로그에서 다음을 확인할 수 있습니다:

```
Q-class 2개 스캔, 의존 관계 2개 발견
Q-class 순환 감지: QCustomer <-> QOrder
리소스 생성됨: build/.../META-INF/cyclic-qclasses.txt
```

생성된 리소스 확인:

```bash
cat build/generated/resources/qclass-cycle-guard/META-INF/cyclic-qclasses.txt
# com.example.QCustomer
# com.example.QOrder
```

### Maven

```bash
cd maven-sample
./mvnw package
```

빌드 로그에서 다음을 확인할 수 있습니다:

```
[INFO] Q-class 2개 스캔, 의존 관계 2개 발견
[WARNING] Q-class 순환 감지: QCustomer <-> QOrder
[INFO] 리소스 생성됨: target/classes/META-INF/cyclic-qclasses.txt
```

생성된 리소스 확인:

```bash
cat target/classes/META-INF/cyclic-qclasses.txt
# com.example.QCustomer
# com.example.QOrder
```

## 관련 레포지토리

- [qclass-cycle-guard-core](https://github.com/jsjg73/qclass-cycle-guard-core) — 핵심 알고리즘 (build-tool 독립)
- [qclass-cycle-guard-plugin](https://github.com/jsjg73/qclass-cycle-guard-plugin) — Gradle 플러그인
- [qclass-cycle-guard-maven-plugin](https://github.com/jsjg73/qclass-cycle-guard-maven-plugin) — Maven 플러그인
