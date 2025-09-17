package au.vu.nit3213.ui

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import au.vu.nit3213.databinding.ActivityDashboardBinding
import kotlinx.coroutines.flow.collectLatest

class DashboardActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDashboardBinding
    private val vm: DashboardViewModel by viewModels()
    private lateinit var adapter: EntitiesAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = EntitiesAdapter { entity ->
            val i = Intent(this, DetailActivity::class.java)
            i.putExtra("entity", entity.toString())
            startActivity(i)
        }
        binding.rvEntities.layoutManager = LinearLayoutManager(this)
        binding.rvEntities.adapter = adapter

        val keypass = intent.getStringExtra("keypass") ?: "food"
        vm.load(keypass)

        lifecycleScope.launchWhenStarted {
            vm.state.collectLatest { st ->
                when (st) {
                    is DashState.Loading -> binding.progress.visibility = View.VISIBLE
                    is DashState.Error -> {
                        binding.progress.visibility = View.GONE
                        Toast.makeText(this@DashboardActivity, st.message, Toast.LENGTH_LONG).show()
                    }
                    is DashState.Data -> {
                        binding.progress.visibility = View.GONE
                        adapter.submit(st.entities)
                    }
                }
            }
        }
    }
}