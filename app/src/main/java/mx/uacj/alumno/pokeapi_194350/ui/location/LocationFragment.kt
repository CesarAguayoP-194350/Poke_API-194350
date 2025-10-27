package mx.uacj.alumno.pokeapi_194350.ui.location

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.pokeapi194350.R
import com.example.pokeapi194350.network.PokeApiService
import com.example.pokeapi194350.network.models.Location
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class LocationFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: LocationAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_location, container, false)
        recyclerView = view.findViewById(R.id.rvLocations)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        adapter = LocationAdapter(emptyList())
        recyclerView.adapter = adapter

        loadLocations()
        return view
    }

    private fun loadLocations() {
        PokeApiService.create().getLocations().enqueue(object : Callback<List<Location>> {
            override fun onResponse(call: Call<List<Location>>, response: Response<List<Location>>) {
                response.body()?.let {
                    adapter.updateData(it)
                }
            }

            override fun onFailure(call: Call<List<Location>>, t: Throwable) {
                // Manejo de error
            }
        })
    }
}