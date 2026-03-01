package com.example.counterapp

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class TeamsViewModel : ViewModel() {
    private var _teamAScore : MutableLiveData<Int> = MutableLiveData(0)
    val teamAScore = _teamAScore

    private var _teamBScore : MutableLiveData<Int> = MutableLiveData(0)
    val teamBScore = _teamBScore


    fun add1TeamA(){
        _teamAScore.value = (_teamAScore.value ?: 0) +1
    }

    fun add2TeamA(){
        _teamAScore.value = (_teamAScore.value ?: 0) +2
    }

    fun add1TeamB(){
        _teamBScore.value = (_teamBScore.value ?: 0) +1
    }

    fun add2TeamB(){
        _teamBScore.value = (_teamBScore.value ?: 0) +2
    }

    fun reset(){
        _teamAScore.value = 0
        _teamBScore.value = 0
    }
}