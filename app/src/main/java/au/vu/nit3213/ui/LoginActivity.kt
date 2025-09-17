package au.vu.nit3213.ui

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import au.vu.nit3213.databinding.ActivityLoginBinding
import kotlinx.coroutines.flow.collectLatest

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private val vm: LoginViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Set spinner entries from resources (capitalized labels)
        ArrayAdapter.createFromResource(
            this,
            au.vu.nit3213.R.array.campuses,
            android.R.layout.simple_spinner_item
        ).also { adapter ->
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            binding.spinnerCampus.adapter = adapter
        }

        binding.spinnerCampus.setSelection(0)

        binding.btnLogin.setOnClickListener {
            val user = binding.etUsername.text.toString().trim()
            val pass = binding.etPassword.text.toString().trim()
            val campusLabel = binding.spinnerCampus.selectedItem.toString()
            val campus = when (campusLabel.trim()) {
                "Footscray" -> "footscray"
                "Sydney" -> "sydney"
                "Brisbane" -> "br"
                else -> campusLabel.trim().lowercase()
            }
            if (user.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Enter username and password", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            binding.progress.visibility = View.VISIBLE
            vm.login(campus, user, pass)
        }

        lifecycleScope.launchWhenStarted {
            vm.state.collectLatest { st ->
                when (st) {
                    is LoginState.Loading -> binding.progress.visibility = View.VISIBLE
                    is LoginState.Error -> {
                        binding.progress.visibility = View.GONE
                        Toast.makeText(this@LoginActivity, st.message, Toast.LENGTH_LONG).show()
                    }
                    is LoginState.Success -> {
                        binding.progress.visibility = View.GONE
                        val i = Intent(this@LoginActivity, DashboardActivity::class.java)
                        i.putExtra("keypass", st.keypass)
                        startActivity(i)
                        finish()
                    }
                    else -> {}
                }
            }
        }
    }
}