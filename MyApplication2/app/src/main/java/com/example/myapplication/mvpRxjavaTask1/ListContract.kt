package com.example.myapplication

interface ListContract {
    interface View {
        fun setElements(elements: List<Element>)
        fun showLoading()
        fun hideLoading()
        fun showError()
    }
}