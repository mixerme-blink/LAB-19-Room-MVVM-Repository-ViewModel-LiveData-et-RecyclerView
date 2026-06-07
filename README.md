# RoomMVVMDemo

Ce lab met en place une petite application de notes en Java avec Room, MVVM,
LiveData et RecyclerView. L'objectif etait de partir d'une interface simple
pour voir comment les donnees circulent proprement entre l'ecran, le ViewModel,
le Repository et la base locale.

L'application permet d'ajouter une note avec un titre et une description, de
voir toutes les notes dans une liste, de supprimer une note avec un clic long et
de vider toute la base. Les notes restent presentes apres fermeture de
l'application, car elles sont stockees localement avec Room.

## Ce qui a ete fait

La partie persistance est dans `data/local`. `Note` represente la table, `NoteDao`
contient les operations SQL et `NoteDatabase` cree l'instance Room. Le DAO expose
la liste des notes avec `LiveData<List<Note>>`, donc l'interface est notifiee
automatiquement quand la base change.

Le `NoteRepository` sert d'intermediaire entre Room et le ViewModel. Les
insertions et suppressions passent par un `ExecutorService`, ce qui evite de
bloquer le thread principal avec des operations de base de donnees.

Le `NoteViewModel` garde la logique de presentation hors de l'Activity. Il
survit aux rotations et expose simplement les methodes dont l'ecran a besoin :
ajouter, supprimer, tout supprimer et observer les notes.

Dans `ui`, `MainActivity` gere les champs, les boutons et l'observation du
ViewModel. `NoteAdapter` affiche la liste dans un RecyclerView avec une carte
pour chaque note.

## Tests realises ou a refaire

- Ajouter plusieurs notes et verifier qu'elles apparaissent directement.
- Tourner l'ecran : la liste reste affichee normalement.
- Faire un clic long sur une note : elle disparait.
- Fermer puis rouvrir l'application : les notes sont toujours la.
- Cliquer sur le bouton de suppression globale : la liste devient vide.

## Ce que j'ai retenu

Room donne une maniere plus propre de travailler avec SQLite, sans ecrire tout
le code bas niveau a la main. LiveData evite de recharger la liste manuellement
apres chaque insertion, parce que Room renvoie une nouvelle valeur des que les
donnees changent.

MVVM rend aussi le projet plus lisible. L'Activity reste concentree sur
l'interface, le ViewModel garde l'etat de l'ecran, le Repository cache l'acces
aux donnees et le DAO reste responsable des requetes.

Il faut quand meme garder en tete que ViewModel n'est pas une solution complete
pour toutes les pertes d'etat. Il aide surtout pendant les changements de
configuration, comme la rotation. Pour un vrai process death, il faut ajouter
une gestion d'etat sauvegarde, par exemple avec SavedStateHandle.

## Versions utilisees

- Room `2.8.4`
- Lifecycle `2.9.3`
- RecyclerView `1.4.0`
- CardView `1.0.0`
- Min SDK `24`
- Compile SDK `35`
