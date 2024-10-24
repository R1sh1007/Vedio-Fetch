package com.example.myapplication

import io.reactivex.Single

interface ElementProvider {
    fun loadElements():Single<List<Element>>
}