# Журнал взаємодії з AI

AI-інструменти:
- **Claude (Anthropic)**, режим агента — створення файлів агента, проєкту, CI і документації (запити 1–6);
- **GitHub Copilot (Copilot Free, режим Agent) у VS Code** — запуск агента `build-engineer`, перевірка та виправлення (запити 7–11).

Дата: 12.12.2026.

## Етап 1. Створення агента і проєкту (Claude)

| # | Запит | Важлива відповідь / дія AI | Рішення |
|---|---|---|---|
| 1 | Проаналізувати методичку ЛР1 і визначити варіант (№11 у списку) | Таблиця має 6 варіантів → 11 − 6 = 5: Java + Maven + JUnit | Прийнято |
| 2 | Створити manifest агента, 3 skills, 6 commands | Створено `.github/agents`, `.github/skills`, `.github/prompts` у форматі Copilot | Переглянуто, прийнято |
| 3 | Створити Hello World, тест `BasicAddition`, `pom.xml` | Каталоги `src/`, `tests/`, `build/` замість стандартних `src/main/java` і `target/`, щоб відповідати структурі з методички | Прийнято |
| 4 | Створити `ci.sh`, `ci.bat`, `ci.yml` | `ci.yml` лише викликає скрипти; matrix з 3 ОС | Прийнято |
| 5 | Перевірити складання | Скомпільовано `javac`, JUnit: `OK (2 tests)` | Повна збірка Maven — у GitHub Actions і локально |
| 6 | Налаштувати CI для гілки `main` | Тригери доповнено гілкою `main`; CI #1 — Success на 3 ОС | Прийнято |

## Етап 2. Запуск агента в GitHub Copilot (VS Code, режим Agent)

| # | Запит до Copilot | Відповідь Copilot | Рішення |
|---|---|---|---|
| 7 | `/check` | Прочитав skill build-and-test, попросив дозвіл на `& .\ci.bat` (Allow Once). Підсумок: Java 17 і Maven 3.10.3, 2 тести, 0 failures, JAR зібрано, `Hello, World!` | Перевірку виконано **не повністю** — лише пункти 5–6 |
| 8 | «Виконай усі 9 перевірок з check.prompt.md… таблицею PASS/FAIL» | 15 кроків, таблиця з 9 пунктів, усі PASS, **CHECK PASSED** | Прийнято |
| 9 | «Заміни застарілий `mode: agent` у 6 prompt-файлах на `agent: build-engineer`» | Змінено 6 файлів (+6 −6) | Diff переглянуто, Keep; коміт `fix(prompts): replace deprecated mode with agent key` |
| 10 | «Заміни `a + b` на `a - b`, запусти ci.bat, покажи падіння; поверни і перевір» | `BasicAddition`: очікувалось 5, отримано −1, Failures: 1, CI failed. Після повернення: 2 тести, 0 failures, `CI OK` | Перевірка працює; `App.java` збігається з репозиторієм |
| 11 | Локальний запуск `.\ci.bat` у терміналі VS Code (Windows 11, JDK 17.0.21, Maven 3.10.3) | `Tests run: 2, Failures: 0`, `BUILD SUCCESS`, `Hello, World!`, `CI OK` | Локальна збірка на Windows підтверджена |

## Помилки та їх виправлення

1. **Кирилиця в `ci.bat`.** Перша версія мала українські коментарі та `echo`; `cmd.exe` читає UTF-8 файл в OEM-кодуванні.
   Виправлення: `ci.bat` переписано в ASCII; правило додано в manifest і skill build-and-test.
2. **CI не запускався для гілки `main`.** Тригери містили лише `develop`/`master`, а GitHub створив репозиторій з гілкою `main`.
   Виправлення: `main` додано до `push` і `pull_request`.
3. **Неповна перевірка `/check` у Copilot.** Агент запустив лише `ci.bat` і оголосив «CI check passed», пропустивши перевірки manifest, skills, commands, YAML і Git.
   Виправлення: повторний запит з вимогою виконати всі 9 пунктів — отримано повну таблицю і `CHECK PASSED`. Висновок: звіт агента треба звіряти з інструкцією.
4. **Застарілий ключ `mode: agent`.** VS Code повідомив: «6 workspace customizations need an update».
   Виправлення: через Copilot ключ замінено на `agent: build-engineer` в усіх 6 prompt-файлах.
5. **Відмова 403 під час push до репозиторію на університетському акаунті.** Після перенесення репозиторію на акаунт `virakrylova` (університетська пошта, Copilot Student) `git push` повернув «Permission to virakrylova/401CSAD11.git denied to ViraKrylovaKi2023 … 403»: менеджер облікових даних Windows підставляв збережений вхід попереднього акаунта.
   Виправлення: `cmdkey /delete:git:https://github.com`, повторний вхід у браузері як `virakrylova`, push пройшов; CI #2 — Success на 3 ОС.
