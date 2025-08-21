package com.oscarpino.data.repository

import com.oscarpino.common.BaseResponse
import com.oscarpino.data.model.Characters

interface RepositoryCharacter {

   suspend fun getCharacters(): BaseResponse<List<Characters>>

   suspend fun getCharacterById(id:Int):BaseResponse<Characters>

}