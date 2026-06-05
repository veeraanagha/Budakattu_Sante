package com.budakattusante.presentation.supplylog

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.budakattusante.data.local.entity.SupplyLogEntity
import com.budakattusante.data.local.dao.SupplyLogDao
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SupplyLogViewModel @Inject constructor(
    private val supplyLogDao: SupplyLogDao
) : ViewModel() {

    private val _logs = MutableStateFlow<List<SupplyLogEntity>>(emptyList())
    val logs: StateFlow<List<SupplyLogEntity>> = _logs

    fun loadLogs(orderId: String) {
        viewModelScope.launch {
            supplyLogDao.getSupplyLogsByOrder(orderId).collect { logList ->
                _logs.value = logList
            }
        }
    }
}
