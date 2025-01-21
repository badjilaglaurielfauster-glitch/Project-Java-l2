## Commandes utilisés: 
On se dirige vers le répertoire pour executer toutes les classes 

## Compilation des classes :
```
javac -sourcepath src src/*.java -d classes 
```

## Pour executer le programme on utilise la commande :
```
 java -classpath classes ~.~
 ```

## Pour générer le dossier doc qui contient la documentation des methodes on utilise la commande :
```
javadoc -d doc -sourcepath src -subpackages ~
```
### La création du JAR au main de MarketMain : 
```
jar cvfe ~.jar ~.~ -C classes market

``` 
### L'exécution du ~.jar : 
```
java -jar ~.jar
```

### La compilation des tests : 
```
javac -classpath junit-console.jar:classes test/*.java -d classes 

```
### L'exécution des tests : 
```
java -jar junit-console.jar -classpath test:classes -scan-classpath

```



## Récapitulatif de notre travail:
* Documentation est faite .
* Les tests sont fais

## difficultés :
Dans l'ensemble, le TP a été réalisé sans rencontrer de grandes difficultés.
