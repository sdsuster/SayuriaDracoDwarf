package com.startdown.sayuria.factories

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.startdown.sayuria.repositories.SampleRepository
import com.startdown.sayuria.viewmodels.SampleViewModel

class SampleFactory (
    private val setRepository: SampleRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel?> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(SampleViewModel::class.java))
            return SampleViewModel(setRepository) as T
        throw IllegalArgumentException()
    }
}