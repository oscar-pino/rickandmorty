package com.oscarpino.rickandmorty

import android.os.Bundle
import android.view.View
import android.widget.SearchView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.oscarpino.common.replaceZero
import com.oscarpino.rickandmorty.characters.ui.view.adapter.CharacterAdapter
import com.oscarpino.rickandmorty.characters.ui.viewmodel.CharactersViewModel
import com.oscarpino.rickandmorty.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    val viewModel = CharactersViewModel()

    private val adapter = CharacterAdapter()

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

    }

    override fun onResume() {
        super.onResume()

        initRecyclerView()
        initSearchView()
        observer()
        viewModel.getAllCharacters()
    }

    fun observer() {
        viewModel.characters.observe(this, { list ->
            adapter.loadCharacters(list)

        })

        viewModel.showEmpty.observe(this,{ bool ->
            if (bool){
                binding.emptyLayout.container.visibility = View.VISIBLE
            }else{
                binding.emptyLayout.container.visibility = View.GONE
            }
        })
    }

    fun initRecyclerView() {

        binding.rcvCharacters.apply {
            adapter = this@MainActivity.adapter
            layoutManager =
                LinearLayoutManager(this@MainActivity, LinearLayoutManager.VERTICAL, false)
        }
    }

    fun initSearchView() {

        binding.browser.queryHint = "Ingrese ID"

        binding.browser.setOnQueryTextListener(object: SearchView.OnQueryTextListener{

            override fun onQueryTextSubmit(query: String?): Boolean {
                return false
            }

            override fun onQueryTextChange(newText: String): Boolean {
                if (newText.trim().isNotEmpty()){

                    if (newText != newText.trim().replaceZero()){
                        binding.browser.setQuery(newText.trim().replaceZero(),false)
                    }else{
                        viewModel.getCharacterById(newText.trim().replaceZero().toInt())
                    }

                }else{
                    viewModel.getAllCharacters()
                }
                return true
            }
        })
    }
}
