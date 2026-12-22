# University Information System — UML Lab

## Структура проекта
- `model/` — исходные UML-диаграммы Visual Paradigm (.vpp)
- `src/` — сгенерированный и дополненный Java-код
- `diagrams/` — экспортированные PNG диаграмм
- `screens/` — скриншоты компиляции и выполнения

## Классы
- Employee (abstract): ssNo, name, email, counter
  - AdministrativeEmployee
  - ResearchAssociate: fieldOfStudy
    - Lecturer
- Faculty: name
- Institute: name, address
- Course: id, name, hours
- Project: name, start, end
- Participation: hours (ассоциативный класс)

## Отношения
- Employee 1 — leads ► 0..1 Faculty (ассоциация, роль dean)
- ResearchAssociate 1..* — 1..* Institute (ассоциация)
- ResearchAssociate 0..* — 0..* Project через Participation (ассоциативный класс)
- Lecturer 1..* — 1..* Course (ассоциация, роль teaches)
- Lecturer ▷ ResearchAssociate ▷ Employee, AdministrativeEmployee ▷ Employee (обобщение)
cd src
javac *.java
java Main
