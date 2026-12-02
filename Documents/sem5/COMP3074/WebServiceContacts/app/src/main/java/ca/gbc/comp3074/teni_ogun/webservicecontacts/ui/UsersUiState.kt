package ca.gbc.comp3074.teni_ogun.webservicecontacts.ui

import ca.gbc.comp3074.teni_ogun.webservicecontacts.model.User

sealed interface UsersUiState {
    data object Loading : UsersUiState
    data class Success(val users: List<User>) : UsersUiState
    data class Error(val message: String) : UsersUiState
}