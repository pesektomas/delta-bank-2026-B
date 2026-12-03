# Ukol do 10. 12.


## Úročení

1. Chceme spustit jednou za minutu (příklad, ať nečekáme)
   výpočet úročení na spořících účtech
2. Vytvoříme novou service (NS) která bude vstupní brána do úročení
3. Tato nová service (NS) si zjistí všechny účty (použije AccountService)
   a vybere z nich je spořící
4. Vznikne další služba pro výpočet samotného úroku pro spořící účet
   - vypočítá výši úroku
   - vypočítá daň z úroku
   - vrátí kolik se má připsat na účet
5. NS pomocí MoneyTransferService připíše úrok na účet
   - jsou zachovány všechny dřívější funkce
   - logování
   - zápis vkladů/výběrů
6. Úlohu vyřešíme pomocí while (true) na konci metody run ve třídě App
7. Vyzkoušíme knihovnu https://github.com/Coreoz/Wisp


