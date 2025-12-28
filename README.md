# GameHub (Minimal, 1 студент)

Проект под регламент: Spring Boot + Spring Security + DTO (Request/Response) + MapStruct + Liquibase + Unit tests (JUnit + Mockito) + Postman + README.

## 1) Сущности (ровно 5)
1. `User` — пользователь системы  
2. `Permission` — роль (ROLE_ADMIN / ROLE_USER / ROLE_REVIEWER)  
3. `Game` — игра  
4. `Genre` — жанр  
5. `Rating` — отзыв/оценка (user + game + score + rank)

> Таблица связки Many-to-Many (`t_users_roles`) не считается сущностью.

## 2) Роли и доступ
- **ROLE_ADMIN**: управление пользователями + создание игр/жанров + просмотр/удаление рейтингов  
- **ROLE_REVIEWER**: создание рейтингов  
- **ROLE_USER**: просмотр каталога и рейтингов

## 3) API (основные)
### Users
- `POST /api/users/register` — регистрация
- `POST /api/users/admin-create?role=ROLE_USER|ROLE_REVIEWER|ROLE_ADMIN` — создание пользователя админом
- `PUT /api/users/{id}/profile?fullName=...` — редактирование профиля
- `PUT /api/users/{id}/change-password?oldPass=...&newPass=...` — смена пароля
- `PUT /api/users/{id}/block?blocked=true|false` — блокировка/разблокировка
- `DELETE /api/users/{id}` — удаление (ADMIN)

### Games
- `POST /api/games` — создать (ADMIN)
- `GET /api/games` — список

### Genres
- `POST /api/genres` — создать (ADMIN)
- `GET /api/genres` — список

### Ratings
- `POST /api/ratings` — создать рейтинг (REVIEWER/ADMIN)
- `GET /api/ratings/game/{gameId}` — рейтинги по игре
- `GET /api/ratings/user/{userId}` — рейтинги пользователя
- `GET /api/ratings` — все рейтинги (ADMIN)
- `DELETE /api/ratings/{id}` — удалить (ADMIN)

## 4) Тестовые аккаунты (Liquibase)
Пароль везде: `1234`
- `admin@gamehub.kz` (ROLE_ADMIN)
- `reviewer@gamehub.kz` (ROLE_REVIEWER)
- `user@gamehub.kz` (ROLE_USER)

## 5) Запуск
1. Подними PostgreSQL (можно через `docker-compose.yml`)
2. Запусти приложение:
```bash
./gradlew bootRun
```
3. При старте применятся миграции Liquibase.

## 6) Postman
Импортируй: `postman/GameHub_Minimal.postman_collection.json`

Для запросов с ролями используй Basic Auth (email + password).
