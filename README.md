## 1. Hur man kör programmet?
Man kör filen main genom att trycka på den gröna pilen. 
```
Bil ABC123 står på en vanlig plats
Motorcykel XYZ789 står på en mc-plats
Elbil EL1234 står vid en laddplats
Kan inte sätta antalet timmar till 0.
Timmar efter stopp: 2
1 tim för XYZ789: 15.0 kr
2 tim för XYZ789: 30.0 kr
3 tim för XYZ789: 45.0 kr
Antal parkeringar: 3   
```

## 2. Ett fel jag stötte på?
Råkade skriva en parentes för mycket i en av mina getters. Löste det genom att läsa felmeddelendat i terminalen och förstod problemet.

## 3. Hjälpmedel?
Använde studiematerialet i kombination med Claude. Claude skapade en mängd övningsuppgifter och ständiga frågeställningar till mig för att förbereda mig för den muntliga redovisningen.

## 4. Ny sort?
Jag lade till två rader i Main:
```
Elbil el = new Elbil("EL1234");
visaPlats(el);
```

visaPlats tar emot en Parkering, inte en Bil eller Motorcykel. Elbil är också en Parkering eftersom den har extends Parkering i klasshuvudet. Varje sort har sin egen skrivUtPlats() så när metoden anropas körs elbilens version automatiskt. 
