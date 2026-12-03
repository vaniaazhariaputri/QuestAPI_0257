package com.example.praktikum12.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.praktikum12.modeldata.DetailSiswa
import com.example.praktikum12.modeldata.UIStateSiswa
import com.example.praktikum12.modeldata.toDataSiswa
import com.example.praktikum12.modeldata.toUiStateSiswa
import com.example.praktikum12.repositori.RepositoryDataSiswa
import com.example.praktikum12.uicontroller.DestinasiEdit
import kotlinx.coroutines.launch
import retrofit2.Response



