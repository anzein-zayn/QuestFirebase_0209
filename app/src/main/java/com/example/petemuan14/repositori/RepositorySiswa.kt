package com.example.petemuan14.repositori

import com.example.petemuan14.modeldata.Siswa
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

interface RepositorySiswa {
    suspend fun getDataSiswa(): List<Siswa>
    suspend fun postDataSiswa(siswa: Siswa)
    suspend fun getSiswaById(id: Long): Siswa?
    suspend fun updateSiswa(siswa: Siswa)
    suspend fun deleteSiswa(id: Long)
}

class FirebaseRepositorySiswa : RepositorySiswa {
    private val db = FirebaseFirestore.getInstance()
    private val collection = db.collection("siswa")

    override suspend fun getDataSiswa(): List<Siswa> {
        return try {
            collection.get().await().documents.map { doc ->
                Siswa(
                    id = doc.getLong("id") ?: 0,
                    nama = doc.getString("nama") ?: "",
                    alamat = doc.getString("alamat") ?: "",
                    telpon = doc.getString("telpon") ?: ""
                )
            }
        } catch (e: Exception) {
            emptyList()
        }
    }

    override suspend fun postDataSiswa(siswa: Siswa) {
        val docRef = if (siswa.id == 0L) collection.document() else collection.document(siswa.id.toString())
        val data = hashMapOf(
            "id" to (siswa.id.takeIf { it != 0L } ?: docRef.id.hashCode().toLong()),
            "nama" to siswa.nama,
            "alamat" to siswa.alamat,
            "telpon" to siswa.telpon
        )
        docRef.set(data).await()
    }

    override suspend fun getSiswaById(id: Long): Siswa? {
        return try {
            val docs = collection.whereEqualTo("id", id).get().await().documents
            val doc = docs.firstOrNull() ?: return null
            Siswa(
                id = doc.getLong("id") ?: 0,
                nama = doc.getString("nama") ?: "",
                alamat = doc.getString("alamat") ?: "",
                telpon = doc.getString("telpon") ?: ""
            )
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun updateSiswa(siswa: Siswa) {
        try {
            val docs = collection.whereEqualTo("id", siswa.id).get().await().documents
            for (doc in docs) {
                val data = hashMapOf(
                    "id" to siswa.id,
                    "nama" to siswa.nama,
                    "alamat" to siswa.alamat,
                    "telpon" to siswa.telpon
                )
                collection.document(doc.id).set(data).await()
            }
        } catch (e: Exception) {
            // handle error
        }
    }

    override suspend fun deleteSiswa(id: Long) {
        try {
            val docs = collection.whereEqualTo("id", id).get().await().documents
            for (doc in docs) {
                collection.document(doc.id).delete().await()
            }
        } catch (e: Exception) {
            // handle error
        }
    }
}
