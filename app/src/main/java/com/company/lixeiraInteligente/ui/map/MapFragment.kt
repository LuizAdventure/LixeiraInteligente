package com.company.lixeiraInteligente.ui.map

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.company.lixeiraInteligente.R
import com.company.lixeiraInteligente.data.model.Lixeira
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions

class MapFragment : Fragment(), OnMapReadyCallback {

    private val viewModel: MapViewModel by viewModels()
    private lateinit var googleMap: GoogleMap

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_map, container, false)

        val mapFragment = childFragmentManager.findFragmentById(R.id.mapView) as SupportMapFragment
        mapFragment.getMapAsync(this)

        return view
    }

    override fun onMapReady(map: GoogleMap) {
        googleMap = map
        googleMap.uiSettings.isZoomControlsEnabled = true

        // Observa os dados do Firebase
        viewModel.lixeiras.observe(viewLifecycleOwner) { lista ->
            googleMap.clear() // limpa marcadores antigos

            if (lista.isEmpty()) {
                Log.d("MapFragment", "Nenhuma lixeira encontrada!")
            }

            lista.forEach { lixeira ->
                adicionarMarcador(lixeira)
            }
        }

        // Zoom inicial
        googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(LatLng(-23.5505, -46.6333), 13f))

        // Carrega lixeiras
        viewModel.carregarLixeiras()
    }

    private fun adicionarMarcador(lixeira: Lixeira) {
        val posicao = LatLng(lixeira.latitude, lixeira.longitude)
        val cor = when {
            lixeira.nivel >= 80 -> BitmapDescriptorFactory.HUE_RED
            lixeira.nivel >= 50 -> BitmapDescriptorFactory.HUE_ORANGE
            else -> BitmapDescriptorFactory.HUE_GREEN
        }

        googleMap.addMarker(
            MarkerOptions()
                .position(posicao)
                .title(lixeira.nome)
                .snippet("Tipo: ${lixeira.tipo}\nNível: ${lixeira.nivel}%")
                .icon(BitmapDescriptorFactory.defaultMarker(cor))
        )
    }
}
