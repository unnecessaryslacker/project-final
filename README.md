## [REST API](http://localhost:8080/doc)

## Концепция:

- Spring Modulith
    - [Spring Modulith: достигли ли мы зрелости модульности](https://habr.com/ru/post/701984/)
    - [Introducing Spring Modulith](https://spring.io/blog/2022/10/21/introducing-spring-modulith)
    - [Spring Modulith - Reference documentation](https://docs.spring.io/spring-modulith/docs/current-SNAPSHOT/reference/html/)

```
  url: jdbc:postgresql://localhost:5432/jira
  username: jira
  password: JiraRush
```

- Есть 2 общие таблицы, на которых не fk
    - _Reference_ - справочник. Связь делаем по _code_ (по id нельзя, тк id привязано к окружению-конкретной базе)
    - _UserBelong_ - привязка юзеров с типом (owner, lead, ...) к объекту (таска, проект, спринт, ...). FK вручную будем
      проверять

## Аналоги

- https://java-source.net/open-source/issue-trackers

## Тестирование

- https://habr.com/ru/articles/259055/

Список выполненных задач:
...


- [x] Винесено конфіденційні налаштування в `application-prod.yml` з читанням із ENV.
- [x] Видалено соцмережі `vk` та `yandex` зі словників (Liquibase changeset).
- [x] Додано профіль `test` з in-memory БД H2 для юніт-тестів.
- [x] Рефакторинг `FileUtil#upload` на сучасний NIO (атомарний запис).
- [x] Написано тести для публічних методів `ProfileRestController` (успіх/неуспіх).
- [x] Підготовлено `Dockerfile` (multi-stage) для збірки та запуску застосунку.
- [x] Додано локалізацію (RU/UK) для стартової сторінки та листів.  
##