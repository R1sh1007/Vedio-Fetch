package com.example.myapplication

import io.reactivex.Scheduler
import io.reactivex.android.schedulers.AndroidSchedulers
import io.reactivex.disposables.CompositeDisposable
import io.reactivex.schedulers.Schedulers

class MvpRx (  private val view: ListContract.View,
               private val elementsProvider: ElementProvider,
){
    private val compositeDisposable=CompositeDisposable()

    fun loadElements(){
        view.showLoading()

        val disposable=elementsProvider.loadElements()
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .subscribe(
                { element ->
                    if (element.isNotEmpty()) {
                        view.setElements(element)
                    } else {
                        view.showError()
                    }
                },
                    {
                        view.showError()
                    }
            )
        compositeDisposable.add(disposable)
    }

    fun clearDisposal(){
        compositeDisposable.clear()
    }

}