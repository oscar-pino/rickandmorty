package com.oscarpino.data.api

import com.oscarpino.data.model.Characters
import com.oscarpino.data.model.CharactersResponse
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {

   @GET("api/character")
   suspend fun getAllCharacters(): CharactersResponse

   @GET("api/character/{id}")
   suspend fun getCharacterById(@Path("id") id:Int): Characters
}


