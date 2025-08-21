package com.oscarpino.rickandmorty.characters.ui.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.oscarpino.common.Factory
import com.oscarpino.common.ResultResponse
import com.oscarpino.data.api.ApiService
import com.oscarpino.data.model.Characters
import com.oscarpino.data.repository.RepositoryImpl
import com.oscarpino.domain.GetAllCharactersUseCase
import com.oscarpino.domain.GetCharacterByIdUseCase
import com.oscarpino.rickandmorty.constants.Constants
import kotlinx.coroutines.launch

class CharactersViewModel : ViewModel() {

    val characters = MutableLiveData<List<Characters>>()

    val showEmpty = MutableLiveData<Boolean>()

    private val getAllCharactersUseCase = GetAllCharactersUseCase(
        RepositoryImpl(
            Factory.apiServiceFactory(
                baseUrl = Constants.BASE_URL,
                apiClass = ApiService::class.java
            )
        )
    )

    private val getCharacterByIdUseCase = GetCharacterByIdUseCase(
        RepositoryImpl(
            Factory.apiServiceFactory(
                baseUrl = Constants.BASE_URL,
                apiClass = ApiService::class.java
            )
        )
    )

    fun getAllCharacters() {
        viewModelScope.launch {
            val response = getAllCharactersUseCase.execute()

            when (response.result) {
                ResultResponse.SUCCESSFUL -> {
                    characters.postValue(response.payload ?: emptyList<Characters>())
                }

                else -> {
                    characters.postValue(emptyList<Characters>())
                }
            }
        }

    }

    fun getCharacterById(id: Int) {
        viewModelScope.launch {
            val response = getCharacterByIdUseCase.with(id).execute()

            when (response.result) {
                ResultResponse.SUCCESSFUL -> {
                    response.payload?.let { character ->

                        val newList = characters.value.let { list ->

                            list?.map {
                                if (it.id == character.id) {
                                    it.copy(visible = true)

                                } else {
                                    it.copy(visible = false)
                                }
                            }
                        }

                        newList.let {

                            if (it!!.none { it.visible == true }){
                                showEmpty.value =true
                            }else{
                                showEmpty.value =false
                                characters.value = it
                            }

                        }
                    }

                }

                ResultResponse.ERROR -> {

                }
            }
        }
    }
}
