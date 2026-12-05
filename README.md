# RecipeFinder

## 1. Descriere

RecipeFinder este o aplicație Java de tip CLI care permite căutarea rețetelor pe baza ingredientelor disponibile.

Aplicația oferă funcționalități de căutare, filtrare după timpul de preparare, sortare și vizualizare a detaliilor
rețetelor. De asemenea, include un parser care analizează fișiere TXT și extrage informații despre rețete folosind
expresii regulate.

## 2. Tehnologii utilizate

- Java 21
- Maven
- Jackson Databind
- Regular Expressions (Regex)

## 3. Funcționalități

- Căutarea rețetelor care conțin cel puțin unul dintre ingredientele introduse.
- Căutarea rețetelor care conțin toate ingredientele introduse.
- Afișarea tuturor rețetelor disponibile.
- Filtrarea rețetelor după timpul maxim de preparare.
- Sortarea rețetelor în funcție de timpul de preparare.
- Vizualizarea detaliilor unei rețete.
- Analizarea unuia sau mai multor rețete dintr-un fișier TXT.

## 4. Expresii regulate utilizate

Aplicația utilizează șase expresii regulate pentru extragerea informațiilor din text:

1. **Cantități** – identifică valori numerice întregi și zecimale.
2. **Unități de măsură** – identifică unități precum g, kg, ml și lingurițe.
3. **Denumiri de ingrediente** – identifică ingredientele folosind un dicționar de termeni.
4. **Timp de preparare** – extrage durate exprimate în minute sau ore.
5. **Temperatură** – identifică temperaturi exprimate în grade Celsius.
6. **Număr de porții** – extrage numărul de porții dintr-o rețetă.

## 5. Instalare și rulare

### Cerințe preliminare

- Java Development Kit (JDK) 21.
- Apache Maven.
- Un IDE precum IntelliJ IDEA (opțional).

### Pași de rulare

1. Descarcă sau clonează proiectul.
2. Deschide proiectul în IntelliJ IDEA sau într-un terminal.
3. Așteaptă descărcarea dependențelor Maven din `pom.xml`.
4. Rulează clasa `Main.java`.

## 6. Utilizare

După pornirea aplicației, utilizatorul poate selecta una dintre opțiunile meniului:

```text
===== RECIPE FINDER =====
1. Search recipes by ingredients
2. Browse all recipes
3. Filter recipes by preparation time
4. Sort recipes by preparation time
5. View recipe details
6. Analyze recipe from TXT file
0. Exit
```

Pentru analiza textului, fișierul TXT trebuie plasat în `src/main/resources`. Acesta poate conține una sau mai multe
rețete, separate printr-o linie care conține `---`.

Exemplu: `recipes.txt`.

## 7. Date utilizate

Rețetele utilizate de funcționalitățile principale ale aplicației sunt stocate în `recipes.json`. Fișierul conține
informații structurate despre titlu, ingrediente, cantități, instrucțiuni, timpul de preparare, numărul de porții și
categoria rețetei.

Fișierele TXT sunt utilizate separat pentru demonstrarea extragerii informațiilor din text folosind expresii regulate.