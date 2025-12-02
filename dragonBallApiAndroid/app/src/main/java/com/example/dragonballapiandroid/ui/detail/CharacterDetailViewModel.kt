package com.example.dragonballapiandroid.ui.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject
import androidx.navigation.toRoute
import com.example.dragonballapiandroid.ui.navegation.Route
import androidx.lifecycle.viewModelScope
import com.example.dragonballapiandroid.data.model.Character
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch


