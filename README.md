# IV namų darbas – Iteraciniai tiesinių lygčių sprendimo metodai

## 🎯 Tikslas
Išspręsti tiesinių lygčių sistemą **Jakobio (paprastųjų iteracijų)** ir **Zeidelio (Gauss–Seidel)** metodais  
ir palyginti, kuris iš jų greičiau pasiekia norimą tikslumą.

Darbas atliktas pagal doc. dr. **Rimos Kriaužienės** dėstomą modulį  
„Skaitiniai metodai“.

---

## 🔢 Sprendžiama sistema
-x₁ + 6x₂ - 2x₃ = 12

4x₁ - 3x₂ + x₃ = -5.2

2x₁ - 3x₂ + 7x₃ = -4.6

Kad Jakobio metodas konverguotų, eilutės sukeistos į tvarką **(2, 1, 3)**, kad įstrižainėje būtų didžiausi skaičiai:
4x₁ - 3x₂ + x₃ = -5.2

-x₁ + 6x₂ - 2x₃ = 12

2x₁ - 3x₂ + 7x₃ = -4.6

Tai vadinama **įstrižaininiu dominavimu** – jis užtikrina stabilų sprendimo artėjimą.

---

## ⚙️ Metodo esmė

### 1️⃣ Jakobio metodas
Kiekvienas kintamasis skaičiuojamas iš ankstesnio žingsnio reikšmių.  
Visi x₁, x₂, x₃ atnaujinami tik po to, kai visi perskaičiuoti.

**Idėja:**
- kiekvieną naują x reikšmę skaičiuojame pagal senus duomenis;
- todėl metodas lėtesnis, bet stabilus.

---

### 2️⃣ Zeidelio metodas
Kiekviena nauja reikšmė naudojama iškart – tai reiškia, kad  
kai paskaičiuojamas x₁, jis iškart naudojamas x₂ ir x₃ skaičiavimui.

**Idėja:**
- nauji skaičiai panaudojami „tą pačią akimirką“;
- dėl to metodas artėja prie teisingo sprendinio daug greičiau.

---

### 3️⃣ Kada stabdyti iteracijas
Skaičiavimai kartojami tol, kol pokytis tarp dviejų žingsnių tampa labai mažas.  
Naudojamas vadinamasis **begalybės kriterijus**:

Δ∞ = didžiausias pokytis tarp x reikšmių


Kai Δ∞ < 0.01 – skaičiavimai stabdomi.

---

### 4️⃣ Patikrinimas – netikčių vektorius
Kai gaunamas sprendinys X = (x₁, x₂, x₃), skaičiuojame:
Z = A * X - F

Tai rodo, kiek stipriai gautos reikšmės neatitinka pradinės sistemos.  
Kuo Z mažesnis – tuo tiksliau apskaičiuota.

---

## 💻 Programos

### 1. IterativeSolver.java

Konsolinė programa, kuri automatiškai:
- taiko eilučių permutaciją (2,1,3);
- sprendžia sistemą **Jakobio** ir **Zeidelio** metodais;
- skaičiuoja paklaidas (Δ∞);
- pateikia netikčių vektorius Z;
- parodo, kiek iteracijų prireikė kiekvienam metodui.

### 2. IterationComparison.java

Grafinė programa (Swing, Java langai).

Pateikiamos dvi lentelės – viena Jakobio, kita Zeidelio metodo.

Kiekvienoje lentelėje rodomi:

- iteracijos numeris (k),

- x₁, x₂, x₃ reikšmės,

- Δ∞ (paklaida).

## 📊 Rezultatų palyginimas

| Metodas | Iteracijų skaičius | ||Z||∞ | Pastabos |

|-----------|--------------------|--------|-----------|

| Jakobio | 15 | 0.0042 | Lėtas, stabilus metodas |

| Zeidelio | 6 | 0.0037 | Greitesnis konvergavimas |

## 🧾Išvados

1. Jakobio metodas artėja lėčiau, nes remiasi tik ankstesniais skaičiais.

2. Zeidelio metodas artėja greičiau, nes kiekviena nauja reikšmė iškart naudojama toliau.

3. Abiem metodais pasiektas tikslumas 0.01.

4. Sprendiniai labai artimi (skirtumas mažesnis nei 0.01).

4. Eilučių permutacija būtina.

## 📚 Naudota literatūra

R. Kriaužienė. Skaitinių metodų užduotys ir pavyzdžiai.

Skyrius: Iteraciniai tiesinių lygčių sprendimo metodai (Jakobio ir Zeidelio).

Dėstytojos pateikti pavyzdžiai ir formulių paaiškinimai.

## **Paleidimas:**
```bash
javac IterativeSolver.java
java IterativeSolver

javac IterationComparison.java
java IterationComparison

