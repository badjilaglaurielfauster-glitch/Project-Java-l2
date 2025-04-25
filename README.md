# l2s4-projet-2025

Vous devez *forker* ce projet dans votre espace de travail Gitlab (bouton `Fork`) et vidéo sur le [portail](https://www.fil.univ-lille.fr/portail/index.php?dipl=L&sem=S4&ue=Projet&label=Documents)
Un unique fork doit être réalisé par équipe.

Une fois cela réalisé, supprimer ces premières lignes et remplissez les noms des membres de votre équipe.
N'oubliez pas d'ajouter les autres membres de votre équipe aux membres du projet, ainsi que votre enseignant·e (statut Maintainer).

# Equipe

- HUSSAIN Awshan
- DEVROUX Arthur
- BARRY Thierno Mamoudou
- BADJILA WANDJA LEGARA Glauriel Fosther 

# Sujet

[Le sujet 2025](https://www.fil.univ-lille.fr/~varre/portail/l2s4-projet/sujet2025.pdf)

# Livrables

Les paragraphes concernant les livrables doivent être rempli avant la date de rendu du livrable. A chaque fois on décrira l'état du projet par rapport aux objectifs du livrable. Il est attendu un texte de plusieurs lignes qui explique la modélisation choisie, et/ou les algorithmes choisis et/ou les modifications apportées à la modélisation du livrable précédent.

Un lien vers une image de l'UML doit être fourni (une photo d'un diagramme UML fait à la main est suffisant).

## Livrable 1

![Texte alternatif](./PROJET/pictures/D1.png) ![Texte alternatif](./PROJET/pictures/D2.png)!


### Atteinte des objectifs

Nous avons atteints les objectifs à savoir la création du board et des Ressources. Nous avons réussi à créer le board et à implementer des tuiles. Nous pouvons ainsi le verifier avec le Main qui crée un tableau aléatoire et qui respecte les règles du sujet. Pour les Tiles, nous avons crée une classe abstraite et un héritage afin de gérer chaque tuiles et chaque ressources qu'elles produisent. Pour ce qui est des ressources, nous avons fait le choix d'une classe Enum, car ce sont des entités qui ne sont pas modifiable et qui ne nécéssitent pas de méthode. La classe Island fait le lien entre les ressources et les Tiles. Les tests et la documentation de chaque classes présentés en diagramme UML sont faits.


### Difficultés restant à résoudre

Toutes les difficultés ont été résolu pour ce livrable. Les objectifs ont tous été atteints.


## Livrable 2

Voici les diagrammes UML des buildings :

![Texte alternatif](./PROJET/pictures/D3.png) ![Texte alternatif](./PROJET/pictures/D4.png)!

### Atteinte des objectifs

Nous avons atteints l'objectif du livrable 2 à savoir les buildings, pour ares et pour demeter. Nous avons choisis l'héritage afin de faire hériter chaque buildings des différents jeux d'une classe communes à savoir Building et le port qu'ils ont en communs. Les buildings seront ainsi modifié lors de la mise en oeuvre des règles et des actions du joueur.
Les Test sont effectué et la documentation également. Le Game manager a été modifié afin de créer les règles du jeu. On a modifié le Board afin de mieux visualiser le tableau pour le joueur. Cela se fera aux prochains livrables.
Le livrable2.java est à execécuter avec l'aide du makefile.

### Difficultés restant à résoudre

Les objectifs ont tous été atteints, cependant, il nous restera à résoudre les actions du joueur sur ces buildings, à voir lors du prochain livrable.

## Livrable 3

![Texte alternatif](./PROJET/pictures/D5.png) ![Texte alternatif](./PROJET/pictures/D6.png)

### Atteinte des objectifs

Nous avons atteints tous les objectifs, à savoir, les actions qu'on nous a demandés. Pour cela, nous avons fait une interface Action, où toutes les actions implementent l'interface Action.
Nous avons du modifier quelques méthodes dans les classes GameManager et Player également. Le Exchange3Ressources est une action qui se trouve dans util car elle est commune au deux modes de jeu, pour le reste des action, celles-ci se trouvent dans les dossier respectif : "actionAres" et "actionDemeter".
Pour les tests, nous avons fait des classes de test, mais nous avons surtout créé un MainAres et un MainDemeter afin de tester nos actions.
Nous avons créé une seule Exception afin de ne pas être embetté avec l'interface de la methode act().


Dans le Makefile nous avons differente commande pour executer les mains de tests et ceux attendu dans livrable
Le plus simple restant de faire all pour effectuer toute les commandes mais neanmoins je vous laisse les commandes ci besoin
Pour executer le main test de Ares : execMainTestares
Pour executer le main test de Demeter : execMainTestdemeter
Pour executer le main attendu pour le livrable 3 ares : execmainares
Pour executer le main attendu pour le livrable 3 demeter : execmaindemeter

### Difficultés restant à résoudre
Nous devons revoir nos tests et utiliser le listChooser, à modifier pour le livrable 4 et fin de projet.


## Livrable 4





### Atteinte des objectifs

Nous avons atteint les objectifs c'est a dire finir les deux jeux ares et demeter. Nous avons crée deux jar executables qui prend 3 arguments la longueur la largeur et le nombre de joueur comme indiqué dans le rendu. Cela permet de lancer plus rapidement le jeu.


Nous avons ajouté dans le Game Manager un attribut qui associe un identifiant à une liste d'ile (Ici une ile dans notre implementation actuelle represente une tuile).
Nous avons egalement realise l'algorithme qui detecte les iles sur le plateau.

Des messages clairs dans le terminal guident les joueurs tout au long de la partie pour que meme s'ils ne connaissent pas les regles et le jeu ils ne soient pas perdu.


Nous avons dans notre Game manager deux methodes qui permettent respectivement de jouer au jeu ares et demeter. Elles permettent de tester rapidement les mecaniques specifique à chaque variante.


Les dernieres regles du jeu Ares ont été ajouté ; notamment la mise en place des objectifs. Ici nous avons choisi de la modeliser comme une interface et nous avons 3 classes pour les 3 objectifs distincts su jeux. Le choix de l'interface repose sur le fait que les objectifs sont drastiquement differents et donc que l'implementation sera trop differente.


Nous avons modelises le jeu de telle sorte que les extensions soient possibles que ce soit pour l'ajout de nouvelles actions ou pour de nouveaux objectifs dans le jeu, l'ajout de nouveaux types de batiments etc.






### Difficultés restant à résoudre

Toutes les difficultés pour ce livrable ont été atteintes. Le jeu est a present fini et optimal.

# Journal de bord

Le journal de bord doit être rempli à la fin de chaque séance encadrée, et avant de quitter la salle. 

Pour chaque semaine on y trouvera :
- ce qui a été réalisé, les difficultés rencontrées et comment elles ont été surmontées (on attend du contenu, pas uniquement une phrase du type "tous les objectifs ont été atteints")
- la liste des objectifs à réaliser d'ici à la prochaine séance encadrée

## Semaine 1

### Ce qui a été réalisé

Nous avons réalisé notre plan pour pouvoir procéder à la création de nos dossiers, fichiers et classes.
Nous avons également effectué nos diagrammes UML pour nos classes. Nous avons coder les classes Enum. Et commencer à reflechir sur la création du plateau de jeu.

### Difficultés rencontrées

Nous rencontrons des difficultés sur la modélisation du plateau de jeu. Probleme de pourcentage de l'occupation de la mer et la dispositiojn des îles.

### Objectifs pour la semaine

L'objectif Semaine 2 serait de commencer le code de Board.

## Semaine 2

### Ce qui a été réalisé

Nous avons avancé sur notre classe Board, nous avons fini les classes et les tests des classes direction et tiles dont nous avons besoin pour la classe board. Mais aussi la classe Ressources et ses tests qui nous sont demandés pour le premier livrable. Les diagrammes UML sont mis au propre sur StarUML au fur et à mesure.

### Difficultés rencontrées

Nous rencontrons encore des difficultés sur le board au niveau de la fonction principale qui gère la création aléatoire du tableau.
![Texte alternatif](./PROJET/pictures/D3.png)

## Semaine 3

### Ce qui a été réalisé

Nous avons du modifier notre facon de concevoir notre plateau et nos tuiles. Nous avons changé cela en interface afin de leurs associer les ressources qu'elles pouvaient produire au joueur.  Nous avons modifié le nom de la classe Potential en Yield. Notre plateau est terminé. Les diagrammes UML pour le premier livrable sont pret. Nous avons commencé les diagrammes UML des Building et Player(prochain livrables).

### Difficultés rencontrées

La décision de changer le enum tile en interface. La compréhensoin des consignes et des règles du jeu au niveaux des Buildings.

### Objectifs pour la semaine

Il nous faut maintenant finir les tests, la documentation des classes et les paragraphes du premier livrable pour la semaine prochaine.

## Semaine 4

### Ce qui a été réalisé

Nous avons finaliser le livrable 1, avec un makefile. Nous avons créée les diagrammes UML de nos classes Building.

### Difficultés rencontrées

La réflexion sur les classes Building et sur la vision différentes des 2 mode de jeux. 

### Objectifs pour la semaine

Finir les diagrammes UML et commencer le code, les test et la doc pour la partie Building.
![Texte alternatif](./PROJET/pictures/D3.png)

Nous avons continuer la conception des buildings avec le choix de faire un héritage d'une classe abstraite. Nous avons également changé la méthode display du board afin d'améliorer visuellement le plateau et de voir les buildings présent sur chaque tuiles.

### Difficultés rencontrées

Le choix d'une interface, d'un héritage et la comprehension des consignes de Building.

### Objectifs pour la semaine

Terminer les buildings, pour avoir faire les tests et la docuementation avant de partir en vacances pour le prochain livrable à rendre semaine 7.

## Semaine 6

### Ce qui a été réalisé

Nous avons modifié notre diagramme UML pour y mettre les modifications de la classe abstraite Building ses attributs et ses methodes ainsi que celles de ses heritiers.Nous avons egalement ajouter les cardinalités associés à chaque classes.
Nous avons notament modifié le main pour qu'il laisse une trace d'execution plus au moins semblable à celle demander pour ce livrable.

### Difficultés rencontrées
La modelisation des recoltes par batiment a été au debut un probleme majeur mais que nous avons pu regler en fin de seance, ainsi que l'affichage des informations propres aux batiments sur des iles.

### Objectifs pour la semaine
Pour la semaine prochaine nous chercherons a afficher sur le terminal les informations des tui![Texte alternatif](./PROJET/pictures/D3.png)
### Ce qui a été réalisé

Nous avons avancé sur les différents port, sur l'affichage au niveau du Board. La documentation et les tests seront bientôt terminé en vu du livrable 2.

### Difficultés rencontrées
La modélisation des Ports et des buildings.

### Objectifs pour la semaine
Terminer livrable 2 et commencer le livrable 3 sur les Actions.

## Semaine 8


### Ce qui a été réalisé

Nous avons commencé par reglé les differents problemes évoqués pour la realisation du livrable 2, notamment celui du diagramme UML complet et en pdf, celui de la compilation et l'execution des tests et les details sur l'affichage du plateau.
Nous avons ensuite crée deux methodes dans player notamment pour verifier si le joueur a assez de ressources pour l'action et ensuite pour depenser ses ressources pour faire l'action choisie.
Nous avons enfin commencé la modelisation des Actions. Pour cela nous avons créer une interface Action avec une methode act et une methode renvoyant le nom de l'action choisie. Nous avons choisi de modeliser l'action comme Interface car nous n'avons pas besoin de beaucoup d'element pour les actions juste de ses deux methodes donc pas de necessité de creer une classe Abstraite. Nous avons ensuite creer differentes classes selon le jeu choisie qui implementes les methodes de l'interface

### Difficultés rencontrées
![Texte alternatif](./PROJET/pictures/D3.png)

Finir la methode principale des actions et pouvoir ensuite gerer la relation player action et plateau. Gerer l'affichage  de tous les elements necessaire et avancer sur le livrable 3

## Semaine 9

### Ce qui a été réalisé

Nous avons commencé l'implementation des differentes classes qui implementent de l'interface action. Nous avons ajouté a ses classes un attribut pour pouvoir acceder au joueur en fonction du joueur et du jeu.

### Difficultés rencontrées

Les difficultés que nous avons rencontré proviennent de l'action pour le jeu Demeter notamment dans l'action consistant a utiliser le voleur. Nous avons egalemment eu du mal a géré les differentes excepetions propre au classes qui pertubaient l'interface.

### Objectifs pour la semaine

Pour la semaine prochaine nous voulons finir les differentes implmentations pour toutes les actions du jeu. Nous voulons egalement terminer les tests pour les classes qui implementent l'interface Action

## Semaine 10

### Ce qui a été réalisé

Nous avons finalisé la creation des classes modelisant les differentes action dans les deux jeux. Nous avons egalement commencé a écrire les tests dans un main pour gerer l'interaction avec le joueur. Le diagramme a été mis a jour selon les differentes actions et les liens entre elles et l'interface.

### Difficultés rencontrées

La methode pour tester les differentes actions due au fait qu'elles necessitent une interaction direct avec le terminal.

### Objectifs pour la semaine

Finir le livrable 3 notamment avec la realisation des differents mains dans les jeux. Egalament commencer a prendre en main la notion de listChooser pour la suite du project

## Semaine 11

### Ce qui a été réalisé
Nous avons fait les digramme UML du livrable 3, nous avons fait les tests et finis les classes et la doc pour le livrable 3.

### Difficultés rencontrées

La classe AttackNeigthbour nous a posé des problèmes avec les différentes tuiles, etc.

### Objectifs pour la semaine

Commencer les nouveaux tests, et commencer à mettre en place une bonne synergie entre l'utilisateur et le jeu pour que le jeu soit le plus agréable possible.
Notamment avec la mise en place de la structure listChooser pour un mode de jeu aleatoire et un mode interactif avec le joueur qui n'auras qu'à choisir parmi plusieurs options ainsi le coté scanner et interaction sera gerer hors des methodes et par consequent plus propement.

## Semaine 12

### Ce qui a été réalisé

Nous avons mis a jour le Board pour qu'a la creation des valeurs soit saisie directement depuis le terminal pour avoir ainsi un tableau de taille voulue par l'utilisateur. Nous avons egalement mis en place la stucture ListChooser. Pour cela nous avons deux modes un mode interactif et un mode aleatoire (random), pour le jeu nous avons preféré utiliser le mode interactif pour que le joueur puisse faire ses propres choix. Nous avons egalement modifie les actions des deux jeux pour qu'a la place du scanner une listChooser soit utilisé et ainsi les tests ont pu commencer a etre mis en place avec ses structures (celle en mode aleatoire pour les tests des actions).
Nous avons egalement modifié le jeux de telle sorte qu'a chaque tour le joueur recolte les ressources sur les iles ou il est present.

### Difficultés rencontrées

La principale difficulté rencontré était de modifier le board pour un affichage un peu plus clair les couleurs par rapport aux joueurs. 

### Objectifs pour finaliser le projet

Pour finaliser nous allons tester les derniers points telle que gerer les points des joueurs dans Demeter et la destruction des camps dans Ares.
Nous allons egalment mettre a jour le fait qu'une ile peut avoir plusieurs Building (2 au max)