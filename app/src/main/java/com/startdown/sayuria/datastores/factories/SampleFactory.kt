package com.startdown.sayuria.datastores.factories

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.startdown.sayuria.datastores.repositories.SampleRepository
import com.startdown.sayuria.datastores.viewmodels.SampleViewModel

class SampleFactory (
    private val setRepository: SampleRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel?> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(SampleViewModel::class.java))
            return SampleViewModel(setRepository) as T
        throw IllegalArgumentException()
    }
}