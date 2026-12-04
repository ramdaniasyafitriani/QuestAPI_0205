package com.example.questapi1.repositori

import com.example.questapi1.apiservice.ServiceApiSiswa
import com.example.questapi1.modeldata.DataSiswa
import retrofit2.Response

interface RepositoryDataSiswa {
    suspend fun getDataSiswa() : List<DataSiswa>
    suspend fun postDataSiswa(dataSiswa: DataSiswa) : retrofit2.Response<Void>

    suspend fun getSatuSiswa(id:Int) : DataSiswa

    suspend fun editSatuSiswa(id:Int,datasiswa: DataSiswa):retrofit2.Response<Void>

    suspend fun hapusSatuSiswa(id:Int):retrofit2.Response<Void>
}

class JaringanRepositoryDataSiswa(
    private val serviceApiSiswa: ServiceApiSiswa
) : RepositoryDataSiswa {

}
