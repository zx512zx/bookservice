# Book Service

Простой Spring Boot сервис для управления книгами с PostgreSQL и Flyway.

---

## Быстрый старт

1. **Установите PostgreSQL** на компьютере и создайте базу данных `book_service`.  
   Например, через командную строку PostgreSQL:

```sql
CREATE DATABASE book_service;
CREATE USER postgres WITH PASSWORD 'postgres';
GRANT ALL PRIVILEGES ON DATABASE book_service TO postgres;
```

2. **Соберите и запустите приложение**:

```
mvn clean install
mvn spring-boot:run
```

Приложение будет доступно по адресу: http://localhost:8080

### Использование

/ — главная страница / поиск книги

/books — список всех книг

/books/add — форма добавления книги

/books/edit/{id} — редактирование книги

/books/delete/{id} — удаление книги

Таблицы будут созданы автоматически при старте приложения с помощью Flyway.