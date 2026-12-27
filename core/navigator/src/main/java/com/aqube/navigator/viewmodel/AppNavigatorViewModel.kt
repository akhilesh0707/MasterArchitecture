package com.aqube.navigator.viewmodel

import androidx.lifecycle.ViewModel
import com.aqube.navigator.code.AppNavigator
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class AppNavigatorViewModel @Inject constructor(
  private val appNavigator: AppNavigator
) : ViewModel(), AppNavigator by appNavigator 
