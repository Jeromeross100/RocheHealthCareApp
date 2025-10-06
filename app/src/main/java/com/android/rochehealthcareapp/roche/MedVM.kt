package com.android.rochehealthcareapp.roche

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import androidx.lifecycle.viewModelScope
@HiltViewModel class MedVm @Inject constructor(repo: MedRepo): ViewModel(){
    val meds = repo.meds().stateIn(viewModelScope, SharingStarted.Lazily, emptyList())
}