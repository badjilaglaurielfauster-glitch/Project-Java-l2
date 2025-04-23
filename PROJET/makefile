all: doc compilclasse compiltest exectest execMainTestares execMainTestdemeter execmain

doc:
	javadoc -d doc -sourcepath src -subpackages demeter
	javadoc -d doc -sourcepath src -subpackages util
	javadoc -d doc -sourcepath src -subpackages ares

compiltest:
	javac -classpath junit-console.jar:classes test/ares/*.java -d classes
	javac -classpath junit-console.jar:classes test/demeter/*.java -d classes
	javac -classpath junit-console.jar:classes test/util/*.java -d classes

execMainTestares :
	java -classpath classes util.GameTestA


execMainTestdemeter :
	java -classpath classes util.GameTestD

compilclasse:
	javac -sourcepath src src/util/*.java -d classes
	javac -sourcepath src src/ares/*.java -d classes
	javac -sourcepath src src/demeter/*.java -d classes

exectest:
	java -jar junit-console.jar -classpath test:classes -scan-classpath

execmaindemeter:
	java -classpath classes util.Livrable3demeter 10



execmainares :
	java -classpath classes util.Livrable3ares 10



Ares :
	jar cfe Ares.jar util.Ares -C classes/ .

Demeter :
	jar cfe Demeter.jar util.Demeter -C classes/ .



livrable2:
	javac -sourcepath src src/util/*.java -d classes
	javac -sourcepath src src/ares/*.java -d classes
	javac -sourcepath src src/demeter/*.java -d classes
	java -classpath classes util.Livrable2 10

