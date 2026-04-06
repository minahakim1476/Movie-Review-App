package com.droidmaster.moviereviewapp.features.watchlist

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.SetOptions
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

data class WatchlistMovie(
    val id: Int = 0,
    val title: String = "",
    val posterPath: String = "",
    val backdropPath: String = "",
    val voteAverage: Double = 0.0,
    val releaseDate: String = "",
    val overview: String = "",
    val addedAt: Long = System.currentTimeMillis()
)

class WatchlistRepository {
    private val db = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()

    private fun watchlistCollection(userId: String) =
        db.collection("users")
            .document(userId)
            .collection("watchlist")

    // Real-time stream of watchlist movie IDs
    fun watchlistIdsFlow(): Flow<Set<Int>> = callbackFlow {
        val userId = auth.currentUser?.uid
        if (userId == null) {
            trySend(emptySet())
            close()
            return@callbackFlow
        }

        val listener = watchlistCollection(userId)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    trySend(emptySet())
                    return@addSnapshotListener
                }
                val ids = snapshot?.documents?.mapNotNull {
                    it.getLong("id")?.toInt()
                }?.toSet() ?: emptySet()
                trySend(ids)
            }

        awaitClose { listener.remove() }
    }

    // Real-time stream of full watchlist movies
    fun watchlistMoviesFlow(): Flow<List<WatchlistMovie>> = callbackFlow {
        val userId = auth.currentUser?.uid
        if (userId == null) {
            trySend(emptyList())
            close()
            return@callbackFlow
        }

        val listener = watchlistCollection(userId)
            .orderBy("addedAt", com.google.firebase.firestore.Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    trySend(emptyList())
                    return@addSnapshotListener
                }
                val movies = snapshot?.documents?.mapNotNull { doc ->
                    try {
                        WatchlistMovie(
                            id          = doc.getLong("id")?.toInt() ?: return@mapNotNull null,
                            title       = doc.getString("title") ?: "",
                            posterPath  = doc.getString("posterPath") ?: "",
                            backdropPath = doc.getString("backdropPath") ?: "",
                            voteAverage = doc.getDouble("voteAverage") ?: 0.0,
                            releaseDate = doc.getString("releaseDate") ?: "",
                            overview    = doc.getString("overview") ?: "",
                            addedAt     = doc.getLong("addedAt") ?: 0L
                        )
                    } catch (e: Exception) { null }
                } ?: emptyList()
                trySend(movies)
            }

        awaitClose { listener.remove() }
    }

    suspend fun addToWatchlist(movie: WatchlistMovie): Result<Unit> {
        return try {
            val userId = auth.currentUser?.uid
                ?: return Result.failure(Exception("Not logged in"))

            val data = mapOf(
                "id"           to movie.id,
                "title"        to movie.title,
                "posterPath"   to movie.posterPath,
                "backdropPath" to movie.backdropPath,
                "voteAverage"  to movie.voteAverage,
                "releaseDate"  to movie.releaseDate,
                "overview"     to movie.overview,
                "addedAt"      to movie.addedAt
            )

            watchlistCollection(userId)
                .document(movie.id.toString())
                .set(data, SetOptions.merge())
                .await()

            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun removeFromWatchlist(movieId: Int): Result<Unit> {
        return try {
            val userId = auth.currentUser?.uid
                ?: return Result.failure(Exception("Not logged in"))

            watchlistCollection(userId)
                .document(movieId.toString())
                .delete()
                .await()

            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun getWatchlistCount(userId: String): Flow<Int> = callbackFlow {
        val listener = watchlistCollection(userId)
            .addSnapshotListener { snapshot, _ ->
                trySend(snapshot?.size() ?: 0)
            }
        awaitClose { listener.remove() }
    }
}