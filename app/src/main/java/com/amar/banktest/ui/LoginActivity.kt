package com.amar.banktest.ui

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts.StartActivityForResult
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.amar.banktest.R
import com.amar.banktest.databinding.ActivityLoginBinding
import com.amar.banktest.repository.DataRepository
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInClient
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.gms.common.api.ApiException
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class LoginActivity : AppCompatActivity() {

    @Inject
    lateinit var dataRepository: DataRepository

    lateinit var binding: ActivityLoginBinding
    private var mAuth: FirebaseAuth? = null
    var mGoogleSignInClient: GoogleSignInClient? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        mAuth = FirebaseAuth.getInstance()

        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestIdToken(getString(R.string.default_web_client_id))
            .requestEmail()
            .requestProfile()
            .build()

        mGoogleSignInClient = GoogleSignIn.getClient(this@LoginActivity, gso)

        mGoogleSignInClient?.revokeAccess()

        binding.buttonGoogle.setOnClickListener {
            val signInIntent = mGoogleSignInClient?.getSignInIntent()
            signInIntent?.let { intent ->
                mLauncher.launch(intent)
            }
        }

        binding.buttonEmail.setOnClickListener {
            Toast.makeText(applicationContext, "Please use Google", Toast.LENGTH_SHORT).show()
        }

        if (dataRepository.getUserLogged()) {
            openMainScreen()
            finishAffinity()
        }

    }

    private val mLauncher = registerForActivityResult(StartActivityForResult()) { result ->
        if (result.resultCode == RESULT_OK) {
            val task = GoogleSignIn.getSignedInAccountFromIntent(result.data)
            try {
                // Google Sign In was successful, authenticate with Firebase
                val account = task.getResult(ApiException::class.java)
                account?.idToken?.let { token ->
                    Log.e("BankTest", "ID Token not null")
                    firebaseAuthWithGoogle(token)
                } ?: run {
                    Log.e("BankTest", "ID Token is null")
                }
            } catch (e: ApiException) {
                // Error code 10 often means SHA-1/SHA-256 mismatch in Firebase
                Log.e("BankTest", "Google Sign-In failed: ${e.statusCode}")
                e.printStackTrace()
            }
        } else {
            Log.e("BankTest", "Google Sign-In Canceled")
        }

    }

    private fun firebaseAuthWithGoogle(idToken: String?) {
        val credential = GoogleAuthProvider.getCredential(idToken, null)

        mAuth?.signInWithCredential(credential)
            ?.addOnCompleteListener(this@LoginActivity) { task ->
                Log.d("BankTest", "Firebase Auth: done")
                if (task.isSuccessful) {
                    Log.d("BankTest", "Firebase Auth: Success")
                    val user = mAuth?.currentUser
                    dataRepository.setUserLogged(true)
                    openMainScreen()
                } else {
                    val error = task.exception?.message ?: "Auth Failed"
                    Log.e("BankTest", "Firebase Auth Failed: $error")
                }
            }
    }

    fun openMainScreen() {
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
    }
}