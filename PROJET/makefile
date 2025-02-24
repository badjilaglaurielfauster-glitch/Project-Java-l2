all: doc compiltest compilclasse exectest execmain

doc:
	javadoc -d doc -sourcepath src -subpackages demeter
	javadoc -d doc -sourcepath src -subpackages util
	javadoc -d doc -sourcepath src -subpackages ares

compiltest:
	javac -classpath junit-console.jar:classes test/ares/*.java -d classes
	javac -classpath junit-console.jar:classes test/demeter/*.java -d classes
	javac -classpath junit-console.jar:classes test/util/*.java -d classes

	
compilclasse:
	javac -sourcepath src src/util/*.java -d classes
	javac -sourcepath src src/ares/*.java -d classes
	javac -sourcepath src src/demeter/*.java -d classes

exectest:
	java -jar junit-console.jar -classpath test:classes -scan-classpath

execmain:
	java -classpath classes util.GameMain


## Pour executer le programme on utilise la commande :

### java -classpath classes ~.~

### L'exécution du ~.jar : 

# java -jar ~.jar

### La création du JAR au main de  : 

### jar cvfe ~.jar ~.~ -C classes 
