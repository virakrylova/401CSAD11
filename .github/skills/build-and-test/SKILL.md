---
name: build-and-test
description: Налаштування складання Maven, тестової функції, юніт-тесту JUnit та скриптів ci.sh / ci.bat.
---

# Skill: build-and-test

## Коли застосовувати
Після project-scaffold, коли є `src/ua/lpnu/hello/App.java`, але немає системи складання або тестів.

## Вхідні дані
| Параметр | Приклад |
|---|---|
| `java_version` | `17` |
| `test_framework` | `junit:junit:4.13.2` |
| `main_class` | `ua.lpnu.hello.App` |
| `artifact_name` | `hello` |

## Підкоманди
1. **build-config** — `pom.xml`:
   - `<directory>build</directory>`, `<sourceDirectory>src</sourceDirectory>`, `<testSourceDirectory>tests</testSourceDirectory>`;
   - `<finalName>hello</finalName>`, `maven-jar-plugin` з `mainClass` → виконуваний `build/hello.jar`;
   - залежність JUnit зі scope `test`; версії плагінів зафіксовані.
2. **test-function** — метод `App.add(int a, int b)`.
3. **unit-test** — `tests/ua/lpnu/hello/AppTest.java` з тестами `BasicAddition` і `Greeting`.
4. **ci-scripts** — `ci.sh` (bash, `set -euo pipefail`) і `ci.bat` (ASCII, `|| exit /b 1` після кожної команди):
   перевірка інструментів → `call mvn ... || exit /b 1` → `java -jar build/hello.jar`.
   У `ci.bat` викликати `mvn` через `call`, зокрема `call mvn -v || exit /b 1` і `call mvn -B -ntp clean verify || exit /b 1`.

## Результат
`pom.xml`, `tests/ua/lpnu/hello/AppTest.java`, `ci.sh`, `ci.bat`; після запуску — `build/hello.jar`, `build/surefire-reports/`.

## Перевірка
```bash
mvn -B verify            # Tests run: 2, Failures: 0, Errors: 0
java -jar build/hello.jar  # Hello, World!
git check-ignore build     # build
```

## Приклад
Вхід: `java_version=17, artifact_name=hello`. Очікувано: `BUILD SUCCESS`, `build/hello.jar` існує.

## Типовий сценарій помилки
`Tests run: 0` — Surefire не знайшов тести, бо `testSourceDirectory` не вказано або клас не закінчується на `Test`.
Дія: виправити конфігурацію, **не** вимикати тести; повторити перевірку.
Друга типова помилка: `no main manifest attribute` у `java -jar` — бракує `mainClass` у `maven-jar-plugin`.
