package com.android.rochehealthcareapp.ui

import androidx.compose.runtime.*
import androidx.compose.material3.*
import androidx.compose.foundation.lazy.*
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.wear.compose.material3.AppScaffold
import com.android.rochehealthcareapp.roche.MedVm
import com.jerome.core.ui.AppScaffold
import com.jerome.roche.MedVm
@Composable fun MedicationScreen(vm: MedVm = hiltViewModel()){
    AppScaffold("Medication Schedule"){
        val meds = vm.meds.collectAsState()
        LazyColumn{ items(meds.value){ m -> ListItem(headlineText={ Text(m.name) }, supportingText={ Text("${m.dosage} • ${m.timesPerDay}x/day") }) } }
    }
}