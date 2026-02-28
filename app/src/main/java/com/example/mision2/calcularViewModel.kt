package com.example.mision2

import androidx.lifecycle.ViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData



class calcularViewModel: ViewModel (){
    private  val _temperatura= MutableLiveData("ingrese la temperatura del motor ")
    val temperatura: LiveData<String>get() = _temperatura
    fun calcular(temp : Double){
        if (temp>=80){
            _temperatura.value="sobrecalentamiento"
        }else{
            _temperatura.value="normal"
        }
   }

}