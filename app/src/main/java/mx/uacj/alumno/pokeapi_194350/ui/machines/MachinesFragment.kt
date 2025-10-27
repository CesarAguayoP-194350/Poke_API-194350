package mx.uacj.alumno.pokeapi_194350.ui.machines

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.pokeapi194350.R
import com.example.pokeapi194350.network.PokeApiService
import com.example.pokeapi194350.network.models.Machine
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.Collections.emptyList

class MachinesFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: MachinesAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_machines, container, false)
        recyclerView = view.findViewById(R.id.rvMachines)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        adapter = MachinesAdapter(emptyList())
        recyclerView.adapter = adapter

        loadMachines()
        return view
    }

    private fun loadMachines() {
        PokeApiService.create().getMachines().enqueue(object : Callback<List<Machine>> {
            override fun onResponse(call: Call<List<Machine>>, response: Response<List<Machine>>) {
                response.body()?.let {
                    adapter.updateData(it)
                }
            }

            override fun onFailure(call: Call<List<Machine>>, t: Throwable) {
                // Manejo de error
            }
        })
    }
}