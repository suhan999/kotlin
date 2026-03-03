package com.example.c37c.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.c37c.model.UserModel
import com.example.c37c.repository.UserRepository
import com.google.firebase.auth.FirebaseUser

class UserViewModel(private val repo: UserRepository) : ViewModel() {
    private val _user = MutableLiveData<UserModel?>()
    val user: LiveData<UserModel?> get() = _user

    fun login(email: String, password: String, callback: (Boolean, String) -> Unit) =
        repo.login(email, password, callback)

    fun register(email: String, password: String, callback: (Boolean, String, String) -> Unit) =
        repo.register(email, password, callback)

    fun addUserToDatabase(userId: String, model: UserModel, callback: (Boolean, String) -> Unit) =
        repo.addUserToDatabase(userId, model, callback)

    fun updateProfile(userId: String, data: MutableMap<String, Any?>, callback: (Boolean, String) -> Unit) =
        repo.updateProfile(userId, data, callback)

    fun forgetPassword(email: String, callback: (Boolean, String) -> Unit) =
        repo.forgetPassword(email, callback)

    fun getCurrentUser(): FirebaseUser? = repo.getCurrentUser()

    fun getUserById(userId: String) {
        repo.getUserById(userId) { user, success, _ ->
            if (success) _user.postValue(user)
        }
    }

    fun logout(callback: (Boolean, String) -> Unit) = repo.logout(callback)
}
