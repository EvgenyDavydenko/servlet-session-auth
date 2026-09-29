## Простой пример авторизации на Java с использованием Servlet API и механизма сессий

### Описание проекта

Учебное веб-приложение, демонстрирующее базовую реализацию авторизации пользователей с использованием Jakarta Servlet API и механизма HTTP-сессий. Проект включает защищенные страницы, управление сессиями и обработку ошибок аутентификации.

### Функциональность

- **Авторизация пользователей** — вход по username и паролю
- **Управление сессиями** — хранение userId в HTTP-сессии
- **Защита страниц** — фильтр безопасности для проверки авторизации
- **Обработка ошибок** — сообщения об ошибках через сессию с редиректом
- **Logout** — завершение сессии и выход из системы

### Архитектура

#### Модель данных
- **User** — модель пользователя (id, username, email, password)

#### Сервисный слой
- **UserService** — хранилище пользователей в памяти (имитация БД)
  - Тестовые пользователи: `alice:pass123`, `bob:secret456`

#### Сервлеты
- **HomeServlet** (`/`) — отображает главную страницу с формой входа
- **LoginServlet** (`/login`) — обрабатывает POST-запрос авторизации
- **ProfileServlet** (`/profile`) — защищенная страница профиля пользователя
- **LogoutServlet** (`/logout`) — завершает сессию

#### Фильтры
- **AuthFilter** — проверяет наличие userId в сессии для URL `/profile/*`
  - При отсутствии авторизации редиректит на главную с сообщением об ошибке

#### View (JSP)
- **home.jsp** — форма входа и отображение ошибок
- **profile.jsp** — отображение данных авторизованного пользователя

### Логика работы

1. Пользователь открывает главную страницу (`/`)
2. Вводит username и password, отправляет форму на `/login` (POST)
3. `LoginServlet` проверяет credentials через `UserService`:
   - При успехе: сохраняет `userId` в сессию, редирект на `/profile`
   - При неудаче: сохраняет `errorMessage` в сессию, редирект на `/`
4. `AuthFilter` проверяет наличие `userId` для доступа к `/profile`
5. `ProfileServlet` загружает данные пользователя по `userId` из сессии
6. При logout (`/logout` POST) сессия уничтожается, редирект на `/`

### Особенности реализации

- **Безопасность**: в сессии хранится только ID пользователя, не весь объект
- **Обработка ошибок**: через сессию с одноразовым показом (паттерн Flash Messages)
- **Редиректы**: используются для изменения URL в браузере и предотвращения повторной отправки формы
- **Forward vs Redirect**: 
  - Forward — для передачи управления на JSP с данными в request
  - Redirect — для изменения URL после POST-запросов

### Технологии

- Java 8
- Jakarta Servlet API 6.1.0
- Maven (сборка WAR-файла)
- Apache Tomcat (контейнер сервлетов)
- JSP (представление)
- Docker (контейнеризация)

### Развертывание

* Создать проект из [архетипа Maven](https://mvnrepository.com/artifact/org.apache.maven.archetypes/maven-archetype-webapp/1.5)

    ```
    mkdir .m2
    docker compose up -d --build
    docker exec -it openjdk17-noble bash
    mvn archetype:generate -DarchetypeGroupId=org.apache.maven.archetypes -DarchetypeArtifactId=maven-archetype-webapp -DarchetypeVersion=1.5
    'groupId': com.example
    'artifactId': ./
    ```

* После развертывания проекта в файле pom.xml заменить:

	```
    <artifactId>servlet-session-auth</artifactId>
    
    <finalName>ROOT</finalName>
    ```

* В pom.xml добавим зависимость:
[Jakarta Servlet](https://mvnrepository.com/artifact/jakarta.servlet/jakarta.servlet-api/6.1.0)

* Для пересборки проекта использовать команду:

    ```
    mvn clean package
    cp ./target/ROOT.war /opt/tomcat/webapps
    ```

* Посмотреть логи контейнера

    ``` docker logs -f openjdk17-noble ```
