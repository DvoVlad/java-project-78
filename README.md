# Валидатор данных (Java)
![Build](https://github.com/Dvovlad/java-project-78/actions/workflows/main.yml/badge.svg) \
[![hexlet-check](https://github.com/DvoVlad/java-project-78/actions/workflows/hexlet-check.yml/badge.svg)](https://github.com/DvoVlad/java-project-78/actions)

Библиотека для валидации строк чисел и Map содержащей строки и числа а так же вложенные Map.

Учебный проект Хекслета: https://ru.hexlet.io/programs/java
Как это должно работать: https://asciinema.org/a/NtQ6xBownxYFN2H8WEffvtcS1

## Стек

- Java

## Установка

<!-- Опишите установку: клонирование, зависимости, переменные окружения -->

```bash
git clone https://github.com/DvoVlad/java-project-78.git
cd java-project-78
```

## Использование

<!-- Добавьте примеры запуска и запись asciinema — именно это смотрит работодатель -->
Примеры запуска
```java
import hexlet.code.*;

var validator = new Validator();
var v = validator.string();
    v.isValid("") //true;
    v.isValid(null)//true;
    v.isValid("Hello World")//true;
var v2 = validator.string().required();
    v2.isValid("") //false;
    v2.isValid(null)//false;
    v2.isValid("Hello World")//true;
var v3 = validator.string().contains("World");
    v3.isValid("Hello World");//true
var v4 = validator.string().minLength(3);
    v4.isValid("Hello");//false
    v4.isValid("Hi");//true
```
```java
import hexlet.code.*;

var validator = new Validator();
var v = validator.number();
    v.isValid(null)//true;
    v.isValid(5)//true;
var v2 = validator.number().required();
    v2.isValid(null)//false;
    v2.isValid(5)//true;
var v3 = validator.number().positive();
    v3.isValid(5);//true
    v3.isValid(-5);//false
var v4 = validator.number().range(3, 6);
    v4.isValid(5);//true
    v4.isValid(7);//false
```
```java
import hexlet.code.*;
import java.util.HashMap;
import java.util.Map;

var validator = new Validator();
var v = validator.map();
    v.isValid(null)//true;
    v.isValid(new HashMap<String, String>())//true
var v2 = validator.map().required();
    v2.isValid(null)//false;
    v2.isValid(new HashMap<String, String>())//true
var v3 = validator.map().sizeof(2);
    v3.isValid(new HashMap<String, String>())//false
var validMap = new HashMap<String, String>();
    validMap.put("test", "1");
    validMap.put("test2", "2");
    v3.isValid(validMap)//true
Map<String, BaseSchema<String>> schemas = new HashMap<>();
schemas.put("firstName", validator.string().required());
schemas.put("lastName", validator.string().required().minLength(2));
var v4 = validator.map().shape(schemas);
var validMap = new HashMap<String, String>();
    validMap.put("firstName", "1");
    validMap.put("lastName", "22");
    v4.isValid(validMap);//true
var notValidMap = new HashMap<String, String>();
    notValidMap.put("firstName", "1");
    notValidMap.put("lastName", "2");
    v4.isValid(notValidMap);//false
```
---

<details>
<summary>Автоматические тесты Хекслета</summary>

Тесты запускаются на каждый коммит. За запуск отвечает файл `.github/workflows/hexlet-check.yml` — не удаляйте и не переименовывайте ни его, ни репозиторий.

</details>

## О Хекслете

[Хекслет](https://ru.hexlet.io/) — школа программирования: авторские программы обучения с практикой, поддержкой наставников и реальными проектами, которые остаются в резюме. Этот репозиторий — один из таких проектов.
