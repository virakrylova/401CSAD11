---
agent: build-engineer
description: Перевірити структуру, конфігурацію, складання, тести та YAML workflow. Нічого не змінює.
---

# /check

Діяти як агент `build-engineer`. **Ця команда не змінює жодного файлу.**

**Передумови:** немає (команда повідомляє, чого бракує).
У Windows PowerShell читати файли з `Get-Content -Raw -Encoding UTF8`.

**Перевірки (кожна → PASS/FAIL):**
| # | Перевірка | Команда |
|---|---|---|
| 1 | Manifest агента | `test -f .github/agents/build-engineer.agent.md` і містить «Роль», «Заборонені дії», «Критерії» |
| 2 | 3 skills з розділами «Вхідні дані», «Результат», «Перевірка» | `grep` по `.github/skills/*/SKILL.md` |
| 3 | 6 commands | `ls .github/prompts/*.prompt.md` (git-init, create-project, create-build, create-actions, check, init) |
| 4 | Структура проєкту | `src/ua/lpnu/hello/App.java`, `tests/ua/lpnu/hello/AppTest.java`, `pom.xml`, `ci.sh`, `ci.bat` |
| 5 | Складання + тести | `mvn -B verify` → код 0, `Tests run: 2, Failures: 0, Errors: 0` |
| 6 | Виконуваний файл | `java -jar build/hello.jar` → `Hello, World!` |
| 7 | Тест BasicAddition | `build/surefire-reports/*.xml` містить `testcase name="BasicAddition"` без `failure` |
| 8 | Workflow | YAML валідний, matrix = 3 ОС, кроки викликають `ci.sh`/`ci.bat` |
| 9 | Git-гігієна | `git check-ignore -q build` ; `git ls-files build` порожній; немає `.env`, `*.key` у `git ls-files` |

**Результат:** таблиця PASS/FAIL і підсумок `CHECK PASSED` або `CHECK FAILED: <номери перевірок>`.
При будь-якому FAIL — код помилки, без спроб «виправити» результат.
