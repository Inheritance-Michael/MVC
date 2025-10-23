package com.example.mvc


import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

class NewViewModel: ViewModel() {
    private val _count = mutableStateOf(0)

    var count : State<Int> = _count

    fun Upvote(){
        _count.value++
    }

    fun Downvote(){
        _count.value--
    }
}