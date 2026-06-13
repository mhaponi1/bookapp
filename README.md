# BookApp — projekt semestralny

Prosta aplikacja webowa do katalogowania książek, inspirowana serwisami typu LubimyCzytać.

## Zespół
- Mykola Haponiuk (nr indeksu: 77550) — backend (model, baza danych, logika, REST/kontrolery, wdrożenie)
- Ihor Bezzubenko (nr indeksu: 77441) — frontend (widoki Thymeleaf, formularze, style CSS)

## Technologie
- Java 17, Spring Boot 3
- Spring Data JPA
- Thymeleaf (widoki HTML)
- Baza danych H2 (plik na dysku)

## Funkcje (pierwszy etap)
- Dodawanie książki (formularz)
- Wyświetlanie listy książek
- Wyświetlanie szczegółów książki
- Edycja i usuwanie książki
- Wyszukiwanie po tytule

## Model danych
Książka (Book): tytuł, autor, opis, URL okładki, data dodania.

## Uruchomienie lokalne
Wymagania: Java 17, Maven.
```
mvn spring-boot:run
```
Aplikacja dostępna pod adresem http://localhost:8080

## Hosting
Aplikacja wdrożona na własnym serwerze VPS (Ubuntu + nginx) jako usługa systemd.
