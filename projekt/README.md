# 🎪 Festival Manager — System Zarządzania Wydarzeniem Festiwalowym

Aplikacja webowa wspierająca organizację festiwali muzycznych i wieloscenowych. System łączy **planowanie równoległych harmonogramów scen** (z automatycznym wykrywaniem konfliktów czasowych) z **zarządzaniem akredytacjami i kontrolą dostępu do stref**.

---

## ✨ Główne funkcjonalności

### 1. Moduł Line-upu i Scen
* **Równoległy harmonogram scen:** Widok osi czasu prezentujący występy na wszystkich scenach jednocześnie z uwzględnieniem buforów technicznych (*soundcheck* i *changeover*).
* **Wykrywanie konfliktów czasowych:**
  * blokowanie nakładających się występów na tej samej scenie,
  * wykrywanie kolizji dla artystów oraz muzyków występujących w kilku projektach na różnych scenach (z uwzględnieniem czasu na przejście).
* **Zarządzanie opóźnieniami na żywo:** Zmiana statusu występu (`DRAFT`, `CONFIRMED`, `DELAYED`, `CANCELLED`) i sygnalizowanie kaskadowych przesunięć na scenie.

### 2. Moduł Akredytacji i Kontroli Dostępu
* **Profile artystów i ekip:** Zarządzanie składem zespołów, obsługą techniczną, mediami oraz riderami technicznymi.
* **Dynamiczne strefy dostępu:** Generowanie identyfikatorów (tokenów / kodów QR) powiązanych z konkretnymi strefami (`STAGE`, `FOH`, `BACKSTAGE`, `PHOTO_PIT`, `PRESS`, `VIP`), ramami czasowymi oraz limitami pojemności strefy.
* **Widok bramkowy ochrony:** Weryfikacja akredytacji na wybranej strefie w czasie rzeczywistym i zapis logów wejść.

### 3. Role w systemie
* **Koordynator Line-upu** — konfiguracja festiwalu, scen, stref oraz układanie harmonogramu i obsługa opóźnień.
* **Manager Artysty** — uzupełnianie składu zespołu, ridera technicznego, podgląd slotów oraz własnej akredytacji.
* **Obsługa techniczna sceny** *(dźwiękowcy, realizatorzy, stagehandzi)* — podgląd harmonogramu sceny (z buforami *soundcheck/changeover*), przeglądanie riderów technicznych oraz wyświetlanie własnej akredytacji.
* **Fotograf / Media** — podgląd harmonogramu występów oraz wyświetlanie własnej akredytacji z dostępem czasowym do stref (`STAGE`, `PHOTO_PIT`, `PRESS`).
* **Koordynator Akredytacji** — wystawianie i unieważnianie identyfikatorów, przypisywanie uprawnień do stref oraz podgląd logów wejść i obłożenia stref.
* **Pracownik Ochrony** — weryfikacja akredytacji na bramkach stref.

---

## 🛠️ Stos technologiczny

| Warstwa | Technologia |
| :--- | :--- |
| **Backend** | Java 27, Spring Boot 4.2 (tylko Spring Web MVC + Thymeleaf) |
| **Dane** | Repozytoria w pamięci (`InMemoryRepository` na `Map<Long, T>`) — bez zewnętrznej bazy danych |
| **Frontend** | HTML5, Thymeleaf, Tailwind CSS |
| **Testy i budowanie** | JUnit 5, Maven |

---

## 📋 Wymagania wstępne

* **Java JDK 27** (zgodnie z `pom.xml`)
* **Git**

*(Nie jest wymagany Docker ani żadna zewnętrzna baza danych — dane startowe ładują się automatycznie do pamięci przy uruchomieniu aplikacji.)*

---

## 🚀 Uruchomienie lokalne

### 1. Sklonuj repozytorium
```bash
git clone https://github.com/TWOJ_NICK/festival-manager.git
cd festival-manager
```

### 2. Uruchom aplikację
Możesz uruchomić klasę `FestivalManagerApplication` bezpośrednio z IntelliJ IDEA lub z terminala:

**macOS / Linux:**
```bash
./mvnw spring-boot:run
```

**Windows (PowerShell / CMD):**
```powershell
mvnw.cmd spring-boot:run
```

### 3. Otwórz aplikację w przeglądarce
Wejdź pod adres:
```text
http://localhost:8080
```

### 4. Uruchom testy automatyczne
**macOS / Linux:**
```bash
./mvnw test
```

**Windows (PowerShell / CMD):**
```powershell
mvnw.cmd test
```

---

## 🤝 Zasady pracy w zespole (Git Workflow)

1. Nie wprowadzaj zmian bezpośrednio na gałęzi `main`.
2. Przed rozpoczęciem nowego zadania pobierz aktualny stan i utwórz własną gałąź:
   ```bash
   git checkout main
   git pull
   git checkout -b feature/nazwa-funkcjonalnosci
   ```
3. Po zakończeniu pracy wypchnij gałąź i otwórz **Pull Request** do `main`:
   ```bash
   git add .
   git commit -m "Krótki opis zmian"
   git push -u origin feature/nazwa-funkcjonalnosci
   ```

---

## 🗺️ Plan realizacji (Roadmap)

- [x] Inicjalizacja projektu (odchudzony Spring Boot + Thymeleaf + Tailwind CSS)
- [x] Model domenowy (czysta Java) i repozytoria `InMemory` z danymi startowymi
- [ ] Proste przełączanie roli / logowanie w sesji HTTP (`AuthService`)
- [ ] Silnik harmonogramu i walidacja konfliktów czasowych (`ScheduleService`) + widoki line-upu
- [ ] Moduł akredytacji (`AccreditationService`) i weryfikacji na bramkach (`AccessControlService`) + widoki ochrony
- [ ] Testy jednostkowe dla serwisów i finalna integracja

---

## 👥 Autorzy

* **Kamil Kwiatkowski** ([@Ethett](https://github.com/Ethett))
* **Mateusz Szymkiewicz** ([@Gniewusik](https://github.com/Gniewusik))
