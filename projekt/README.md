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
* **Profile artystów i ekip:** Zarządzanie składem zespołów, obsługą techniczną, mediami oraz przesyłaniem riderów technicznych.
* **Dynamiczne strefy dostępu:** Generowanie identyfikatorów (kodów QR) powiązanych z konkretnymi strefami (np. `STAGE`, `FOH`, `BACKSTAGE`, `PHOTO_PIT`, `PRESS`, `VIP`), ramami czasowymi oraz limitami pojemności strefy.
* **Mobilny skaner bramkowy:** Responsywny widok dla pracowników ochrony umożliwiający skanowanie kodów QR aparatem w telefonie, weryfikację uprawnień w czasie rzeczywistym i zapis logów wejść.

### 3. Role w systemie
* **Koordynator Line-upu** — konfiguracja festiwalu, scen, stref oraz układanie harmonogramu i obsługa opóźnień.
* **Manager Artysty** — uzupełnianie składu zespołu, przesyłanie ridera technicznego i listy ekipy, podgląd slotów oraz własnej akredytacji QR.
* **Obsługa techniczna sceny** *(dźwiękowcy, realizatorzy, stagehandzi)* — podgląd harmonogramu sceny (z buforami *soundcheck/changeover*), przeglądanie riderów technicznych oraz wyświetlanie własnej akredytacji QR (np. dostęp do stref `STAGE`, `FOH`, `BACKSTAGE`).
* **Fotograf / Media** — podgląd harmonogramu występów oraz wyświetlanie własnej akredytacji QR uprawniającej do wejścia na scenę lub do fosy (`STAGE`, `PHOTO_PIT`, `PRESS`) w wyznaczonych ramach czasowych.
* **Koordynator Akredytacji** — wystawianie i unieważnianie identyfikatorów, przypisywanie uprawnień do stref oraz podgląd logów wejść i obłożenia stref.
* **Pracownik Ochrony** — skanowanie i weryfikacja akredytacji na bramkach stref.

---

## 🛠️ Stos technologiczny

| Warstwa | Technologia |
| :--- | :--- |
| **Backend** | Java 27, Spring Boot 4.2 (Spring Web, Spring Data JPA, Spring Security, Validation) |
| **Frontend** | HTML5, Thymeleaf, Tailwind CSS, JavaScript (obsługa skanera QR) |
| **Baza danych** | PostgreSQL 16 (uruchamiana w kontenerze Docker) |
| **Narzędzia** | Maven, Docker Compose, Cloudflare Tunnel (testy mobilne HTTPS) |

---

## 📋 Wymagania wstępne

Przed uruchomieniem projektu upewnij się, że masz zainstalowane:
* **Java JDK 27** (zgodnie z `pom.xml`)
* **Docker Desktop** (uruchomiony w tle)
* **Git**
* *(Opcjonalnie)* **cloudflared** — do testowania skanera QR na smartfonie przez HTTPS

---

## 🚀 Uruchomienie lokalne

### 1. Sklonuj repozytorium
```bash
git clone https://github.com/TWOJ_NICK/festival-manager.git
cd festival-manager
```

### 2. Uruchom bazę danych PostgreSQL w Dockerze
```bash
docker compose up -d
```
Sprawdź, czy kontener `festival-postgres` działa poprawnie:
```bash
docker ps
```

### 3. Uruchom aplikację Spring Boot
Możesz uruchomić klasę `FestivalManagerApplication` bezpośrednio z IntelliJ IDEA lub z terminala:

**macOS / Linux:**
```bash
./mvnw spring-boot:run
```

**Windows (PowerShell / CMD):**
```powershell
mvnw.cmd spring-boot:run
```

### 4. Otwórz aplikację w przeglądarce
Wejdź pod adres:
```text
http://localhost:8080
```
> **Logowanie (Spring Security):** Domyślne dane logowania deweloperskie ustawione w `src/main/resources/application.properties` to login `admin` i hasło `admin`. (Jeśli usuniesz je z konfiguracji, Spring wygeneruje jednorazowe hasło dla użytkownika `user` w logach konsoli.)

### 5. Uruchom testy automatyczne
Przy uruchomionym kontenerze PostgreSQL (`docker compose up -d`):

**macOS / Linux:**
```bash
./mvnw test
```

**Windows (PowerShell / CMD):**
```powershell
mvnw.cmd test
```

Opcjonalnie możesz sprawdzić połączenie z bazą bezpośrednio w kontenerze:
```bash
docker exec -it festival-postgres psql -U festival_user -d festival_db -c "\dt"
```

---

## 📱 Testowanie na telefonie (HTTPS przez Cloudflare Tunnel)

Przeglądarki mobilne wymagają połączenia `HTTPS`, aby udostępnić aparat telefonu do skanowania kodów QR. Aby wystawić lokalnie działającą aplikację do internetu bez publicznego adresu IP:

1. Upewnij się, że aplikacja działa lokalnie na porcie `8080`.
2. Uruchom tunel w osobnym oknie terminala:
   ```bash
   cloudflared tunnel --url http://localhost:8080
   ```
3. Otwórz wygenerowany adres `https://*.trycloudflare.com` na smartfonie.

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

- [x] Inicjalizacja projektu (Spring Boot, Thymeleaf, Tailwind CSS, Docker + PostgreSQL)
- [ ] Model domenowy i encje JPA (festiwal, sceny, sloty, artyści, osoby, akredytacje, strefy)
- [ ] Silnik harmonogramu i walidacja konfliktów czasowych
- [ ] Konfiguracja ról użytkowników (Spring Security)
- [ ] Moduł generowania akredytacji i przypisywania stref dostępu
- [ ] Mobilny widok skanera QR na bramkach i logi wejść

---

## 👥 Autorzy

* **Kamil Kwiatkowski** ([@Ethett](https://github.com/Ethett))
* **Mateusz Szymkiewicz** ([@Gniewusik](https://github.com/Gniewusik))
