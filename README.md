# RecipeFinder

## 1. Descriere

RecipeFinder este o aplicație Java de tip CLI care permite utilizatorilor să găsească rețete pe baza ingredientelor
disponibile.

Aplicația oferă posibilitatea de a căuta rețete, de a le filtra după timpul de preparare, de a le sorta și de a
vizualiza detaliile acestora. De asemenea, poate analiza fișiere text care conțin rețete, utilizând expresii regulate
pentru extragerea informațiilor relevante.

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
- Analizarea fișierelor TXT și extragerea informațiilor cu ajutorul expresiilor regulate.

## 4. Expresii regulate utilizate

Aplicația utilizează șase expresii regulate pentru analiza textului:

1. **Cantități** – identifică valori numerice întregi și zecimale.
2. **Unități de măsură** – identifică unități precum g, kg, ml și lingurițe.
3. **Denumiri de ingrediente** – identifică ingredientele folosind un dicționar de termeni.
4. **Timp de preparare** – extrage durate exprimate în minute sau ore.
5. **Temperatură** – identifică temperaturi exprimate în grade Celsius.
6. **Număr de porții** – extrage numărul de porții dintr-o rețetă.

## 5. Instalare și rulare

### Cerințe preliminare

- Java Development Kit (JDK) 21 sau o versiune compatibilă.
- Apache Maven.
- Un IDE precum IntelliJ IDEA (opțional).

### Pași de rulare

1. Descarcă sau clonează proiectul.
2. Deschide proiectul în IntelliJ IDEA sau într-un terminal.
3. Asigură-te că Maven a descărcat dependențele din `pom.xml`.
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

Pentru analiza unui fișier TXT, acesta trebuie plasat în `src/main/resources`. De exemplu, utilizatorul poate introduce
`sample-recipe.txt`.

## 7. Date utilizate

Rețetele sunt stocate în fișierul `recipes.json`, care conține informații structurate despre titlu, ingrediente,
cantități, instrucțiuni, timpul de preparare, numărul de porții și categoria rețetei.

Fișierele TXT sunt utilizate separat pentru demonstrarea extragerii informațiilor din conținut textual neprelucrat.