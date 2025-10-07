package com.example.coffeapp.ViewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.coffeapp.Domain.BannerModel
import com.example.coffeapp.Domain.CategoryModel
import com.example.coffeapp.Domain.ItemsModel
import com.example.coffeapp.Repository.MainRepository

class MainViewModel : ViewModel(){
    private  val repository= MainRepository()

    fun loadBanner(): LiveData<MutableList<BannerModel>>{
        return repository.loadBanner()
    }

    fun loadCategory(): LiveData<MutableList<CategoryModel>>{
        return repository.loadCategory()
    }

    fun loadPopular() : LiveData<MutableList<ItemsModel>>{
        return repository.loadPopular()
    }

    fun loadItems(categoryId: String):LiveData<MutableList<ItemsModel>>{
        return repository.loadItemCategory(categoryId)
    }

}