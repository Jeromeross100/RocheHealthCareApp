package com.android.rochehealthcareapp.roche

import kotlinx.coroutines.flow.Flow
class MedRepo(private val dao: MedDao){ fun meds(): Flow<List<Medication>> = dao.all() }