package com.oscarpino.domain

import com.oscarpino.common.BaseResponse
import com.oscarpino.data.model.Characters
import com.oscarpino.data.repository.RepositoryCharacter

class GetCharacterByIdUseCase(private val repositoryCharacter: RepositoryCharacter) {

    private var id:Int = -1

    fun with(id:Int): GetCharacterByIdUseCase{
        this.id = id
        return this@GetCharacterByIdUseCase
    }
    suspend fun execute(): BaseResponse<Characters>{
        return repositoryCharacter.getCharacterById(id)
    }
}