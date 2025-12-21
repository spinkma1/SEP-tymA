# Flight Log – Uživatelská příručka

## Přehled
Flight Log je webová aplikace pro evidenci letů kluzáků a vlečných letounů. Umožňuje zaznamenávat vzlety, sledovat aktuálně probíhající lety a generovat letové reporty.

## Začínáme
1. Spusťte aplikaci (backend server).
2. Otevřete aplikaci ve webovém prohlížeči.
3. Pro přístup k jednotlivým funkcím použijte navigační menu.

## Funkce

### 1. Aktuální lety (Lety)
Zobrazení všech letů, které jsou momentálně ve vzduchu:
- Zobrazení času vzletu, imatrikulace letadla, typu, pilota a úlohy.
- **Přistát nyní**: Zaznamená přistání s aktuálním časem.
- **Vybrat čas přistání**: Umožňuje zvolit konkrétní čas přistání.

### 2. Nový let
Záznam nového vzletu. Formulář se skládá z následujících sekcí:

#### Základní informace
- **Čas vzletu**: Vyberte datum a čas odletu pomocí voliče data a času.
- **Úloha**: Zadejte účel letu nebo misi (např. výcvik, soutěž, vyhlídkový let).

#### Vlečná (Povinné)
Sekce vlečného letounu je povinná pro všechny záznamy:

**Výběr letadla:**
- **Typ**: Zvolte mezi:
  - **Klubové**: Vyberte ze seznamu registrovaných klubových letadel.
  - **Soukromé** (Host): Ručně zadejte údaje o hostujícím letadle:
    - **Imatrikulace**: Registrační značka (např. „OK-ABC“).
    - **Typ**: Model/typ letadla (např. „Cessna 172“).

**Posádka:**
- **Pilot**: 
  - **Člen klubu**: Vyberte ze seznamu členů klubu.
  - **Host**: Zadejte údaje o hostujícím pilotovi:
    - Jméno
    - Příjmení
    - Adresa: Ulice, Město, PSČ, Země.
- **Kopilot**: 
  - Vyberte ze seznamu členů klubu nebo zvolte možnost „Bez kopilota“.
- **Poznámka**: Volitelné textové pole pro doplňující informace k letu.

#### Kluzák (Volitelné)
Sekce kluzáku je nepovinná (lze ponechat prázdnou u samostatných letů vlečné):

**Výběr letadla:**
- **Typ**: Zvolte mezi:
  - **Klubové**: Vyberte z registrovaných klubových kluzáků.
  - **Soukromé** (Host): Zadejte údaje o hostujícím kluzáku.
  - **Žádné**: Ponechá sekci kluzáku prázdnou.
- Možnosti posádky a poznámek jsou stejné jako u vlečné.

Kliknutím na tlačítko **Start** zaznamenáte vzlet. Dojde k vytvoření a propojení záznamů pro vlečnou i kluzák.

### 3. Report
Zobrazení historie letů:
- Přehled všech dokončených letů s daty, letadly, posádkou a dobou letu.
- Lety jsou seskupeny do dvojic vlečná–kluzák.
- **Stáhnout CSV**: Export letových dat do souboru formátu CSV.

## Tipy
- Lety kluzáků jsou automaticky propojeny s příslušnými lety vlečných letounů.
- Lety můžete ukončit okamžitě, nebo specifikovat vlastní čas přistání.
- Doba letu je automaticky vypočítána jako rozdíl mezi časem vzletu a přistání.
