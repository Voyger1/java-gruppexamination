
# Verktygsuthyrning

## Om projektet
Detta projekt är ett Java-baserat konsolprogram för uthyrning av verktyg. Programmet gör det möjligt att visa, söka efter och hantera verktyg i ett verktygsregister.

Projektet är utvecklat som en gruppuppgift i Java.

## Funktioner
Programmet innehåller följande funktioner:

- Visa alla verktyg.
- Söka efter verktyg med namn.
- Söka efter verktyg med fritext.
- Lägga till nya verktyg.
- Ändra dygnspris på verktyg.
- Ta bort verktyg.
- Logga in som kund eller administratör.
- Hantera olika behörigheter beroende på användarroll.
- Hantera felaktig inmatning.

## Klassstruktur

- **Verktyg:** Abstrakt basklass med gemensamma egenskaper och metoder för verktyg.
- **ElVerktyg:** Subklass för elektriska verktyg.
- **ManuelltVerktyg:** Subklass för manuella verktyg.
- **VerktygsRegister:** Hanterar listan med verktyg och funktioner för att lägga till, söka, ändra och ta bort verktyg.
- **Inloggning:** Hanterar inloggning och användarnas roller.
- **Main:** Programmets startpunkt och meny.

## Arbetsfördelning

Gruppmedlemmarna har ansvarat för olika delar av projektet:

- **Martin:** Utvecklade subklassen ElVerktyg och klassen VerktygsRegister.
- **Thapa:** Utvecklade den abstrakta superklassen Verktyg och klassen Inloggning.
- **Emelia:** Utvecklade subklassen ManuelltVerktyg och programmets meny i Main.

Alla gruppmedlemmar har även samarbetat med att testa och utveckla programmet.

## Användning av AI – Sökfunktion

Vi använde AI som hjälp när vi började arbeta med sökfunktionen i `VerktygsRegister.java`.

Den första versionen var ganska enkel och gjorde det möjligt att hitta ett verktyg genom att skriva hela namnet. Senare ville vi utveckla funktionen så att det även gick att söka på delar av ett namn och på volt.

Vi arbetade alla tre tillsammans med sökfunktionen. Vi gick igenom koden, gjorde ändringar och testade olika sökningar för att se att resultatet blev som vi ville.

### Exempel på sökningar

Användaren kan till exempel söka på:

- `Hammare` för att hitta verktyget Hammare.
- `mare` för att hitta Hammare genom en del av namnet.
- `18` för att hitta elverktyg med 18 volt.
- `xyz` om det inte finns något verktyg som matchar sökningen.

### Vad vi lärde oss av att använda AI

Vi lärde oss att AI kan vara ett bra hjälpmedel, men att förslagen inte alltid fungerar precis som man tänkt sig.

Vi behövde därför testa koden, ställa följdfrågor och ibland ändra den själva. Vi märkte också att det är viktigt att be om förklaringar när koden känns svår att förstå.

Genom arbetet lärde vi oss mer om hur sökfunktionen fungerar och varför det är viktigt att förstå och kunna förklara koden man använder.

## Teknik
- Programmeringsspråk: Java
- Utvecklingsmiljö: IntelliJ IDEA
- Versionshantering: Git och GitHub

## Så startar du programmet

1. Klona eller ladda ner repositoryt.
2. Öppna projektet i IntelliJ IDEA.
3. Öppna `Main.java`.
4. Kör programmets `main`-metod.

## Testning

Programmet testas genom att prova menyvalen, sökfunktionerna, verktygshanteringen, inloggningen och felaktig inmatning.


