# MovieFinder

Application Android développée en Java et XML avec `ViewBinding` (`ml.univ.moviefinder`).

## Fonctionnalités
- Recherche de films via l'API **OMDb** (`Retrofit` + `Gson`).
- Affichage en grille adaptée à l'orientation (`RecyclerView` + `GridLayoutManager`) et chargement des affiches avec **Glide**.
- Écran de détail avec informations du film et gestion des favoris.
- Persistance locale des favoris via **Room** (`AppDatabase`, `FavoriteDao`).
- Architecture avec `ViewModel`, `LiveData` et `Repository`.

## Configuration
Ajouter la clé OMDb dans `local.properties` :

```properties
OMDB_API_KEY=http://www.omdbapi.com/?i=tt3896198&apikey=327066a