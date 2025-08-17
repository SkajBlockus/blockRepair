# 📌 blockRepair
Prosty plugin na komendę `/repair`, który pozwala naprawiać itemy w ręce lub cały ekwipunek.  

## ⚙️ Komendy
- **hand** *(domyślnie)* → naprawia tylko item w ręce.  
- **all** → naprawia cały ekwipunek (armor, inventory i offhand).  
- **[gracz]** *(opcjonalnie)* → jeżeli podasz nick, naprawa wykona się na tym graczu.  
  Jeśli nie → naprawa działa na osobie, która wpisała komendę.  

## 🔒 Permisje
- Wymagana do użycia `/repair`.  
- Bez niej wyświetla się komunikat: *"Nie masz uprawnień do tej komendy!"*.  

## ⚠️ Sprawdzenia
- Brak itemu w ręce przy `hand` → *"Gracz nie ma żadnego itemu w ręce!"*.  
- Brak itemów w eq przy `all` → *"Gracz nie ma żadnych itemów w ekwipunku!"*.  
- Item nie był uszkodzony → *"Item nie wymaga naprawy!"* / *"Żadne itemy nie wymagały naprawy!"*.  
- Podany gracz offline → *"Gracz nie jest online!"*.  