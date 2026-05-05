# PasswordManagerGUI 🛡️🔑

Menedżer haseł to aplikacja desktopowa napisana w języku **Java**, która pozwala na bezpieczne przechowywanie danych logowania w zaszyfrowanych plikach lokalnych.

## ✨ Główne Funkcje

*   **Zaszyfrowany Magazyn**: Dane są zapisywane w plikach `.csv`, szyfrowanych autorskim algorytmem przesunięcia (shift cipher), którego klucz zależy od długości Twojego hasła głównego.
*   **Hasło Główne (Master Password)**: Dostęp do bazy chroniony jest skrótem kryptograficznym **SHA-256**. Aplikacja nie przechowuje Twojego hasła w czystym tekście, a jedynie jego hash do weryfikacji.
*   **Zarządzanie Kategoriami**: Możliwość pełnej personalizacji bazy poprzez dodawanie i usuwanie kategorii.
*   **Pełny cykl CRUD**: 
    *   **Dodawanie**: Nowe wpisy z loginem i adresem serwisu.
    *   **Edycja**: Szybka edycja istniejących danych poprzez **podwójne kliknięcie** na wiersz w tabeli.
    *   **Usuwanie**: Możliwość usuwania pojedynczych haseł lub całych kategorii haseł.
*   **Generator Haseł**: Wbudowane narzędzie do generowania losowych, 12-znakowych haseł.
*   **Sortowanie i Wyszukiwanie**: 
    *   Wyszukiwanie haseł przefiltrowanych przez konkretną kategorię.
    *   Sortowanie wielopoziomowe (np. wg nazwy, a następnie kategorii).
*   **Timestamp Odszyfrowania**: Aplikacja rejestruje i wyświetla dokładną datę i godzinę ostatniego poprawnego odszyfrowania pliku.

## 🛠️ Technologie

*   **Język**: Java
*   **Interfejs**: Java Swing (JFrame, JTable, JMenuBar, JDialog)
*   **Bezpieczeństwo**: 
    *   `MessageDigest` (SHA-256) do autoryzacji.
    *   `Base64` do kodowania hasha.
    *   Symetryczne szyfrowanie znaków oparte na przesunięciu (char shift).
*   **Format danych**: CSV

## 🚀 Jak zacząć?

### Wymagania
*   Zainstalowane środowisko **JDK 8** lub nowsze.

### Instalacja i uruchomienie

 1. Sklonuj repozytorium: git clone https://github.com/Pisak13/PasswordManagerGUI.git
   
 2.Skompiluj projekt:
javac Main.java

 3.Uruchom aplikację:
java Main

## 📖 Instrukcja Obsługi
1.Start: Przy uruchomieniu wybierz "Utwórz nowy plik" (jeśli zaczynasz) lub "Otwórz istniejący plik".

2.Hasło Główne: Ustal silne hasło główne. Będzie ono potrzebne przy każdym otwarciu bazy.

3.Zapisywanie: Po dodaniu lub edycji haseł, pamiętaj o wybraniu opcji Plik -> Zapisz, aby zaktualizować zaszyfrowany plik na dysku 
