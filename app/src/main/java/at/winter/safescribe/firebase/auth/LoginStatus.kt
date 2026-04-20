package at.winter.safescribe.firebase.auth

enum class LoginStatus {
    autoLoginRunning,
    autoLoginSuccess,
    autoLoginFailed,
    manualLoginRunning,
    manualLoginSuccess,
    manualLoginFailed,
    anonymousLoginRunning,
    anonymousLoginSuccess,
    anonymousLoginFailed;


    val isSuccessful: Boolean
        get() {
            return when (this) {
                in successfulStatus -> true
                else -> false
            }
        }

    companion object {
        val successfulStatus = listOf(autoLoginSuccess, manualLoginSuccess, anonymousLoginSuccess)
        val runningStatus = listOf(autoLoginRunning, manualLoginRunning, anonymousLoginRunning)
    }
}