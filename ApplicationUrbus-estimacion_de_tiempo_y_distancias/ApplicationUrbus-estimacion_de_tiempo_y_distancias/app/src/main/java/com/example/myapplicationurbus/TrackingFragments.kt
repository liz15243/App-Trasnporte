package com.example.myapplicationurbus

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.example.myapplicationurbus.codigo_en_kotlin.data_access.RemoteDataAccess
import com.example.myapplicationurbus.codigo_en_kotlin.propiedades_distancia.InfoGeneral
import com.example.myapplicationurbus.codigo_en_kotlin.utils.MapUtils
import com.example.myapplicationurbus.codigo_en_kotlin.utils.constantes



import com.example.myapplicationurbus.databinding.FragmentTracking2Binding

//import com.example.myapplicationurbus.databinding.ActivityMainBinding

import com.google.android.material.transition.MaterialFadeThrough
import com.google.android.material.transition.MaterialSharedAxis
import kotlinx.coroutines.launch

class TrackingFragments : Fragment() {


  //  private var _binding: FragmentTracking2Binding? = null
    private var _binding: FragmentTracking2Binding? = null
    private val binding get() = _binding!!



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enterTransition = MaterialSharedAxis(MaterialSharedAxis.X, true)
        returnTransition = MaterialSharedAxis(MaterialSharedAxis.X, false)
        exitTransition = MaterialFadeThrough()

    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View {

        _binding = FragmentTracking2Binding.inflate(LayoutInflater.from(context))

        //_binding = FragmentTracking2Binding.inflate(LayoutInflater.from(context))
        return binding.root
        //var button = requireActivity().supportFragmentManager.findFragmentById(R.id.btDatos)

    }

    override fun onDestroy() {

        super.onDestroy()
        _binding = null
    }
    private fun setButtons(){
        binding.btDatos.setOnClickListener(){
            getEstimate()
        }}

    fun getEstimate() {
        lifecycleScope.launch {
            val remoteDataAccess = RemoteDataAccess()
            val origen = MapUtils.getOrigen()
            val destino = MapUtils.getDestitation()

            val result = remoteDataAccess.getMedidas(
                "metric","${origen.latitude},${origen.longitude}",
                "${destino.latitude},${destino.longitude}",constantes.KEY_DISTANCE_MATRIX)

            // Log.i("getMedidas"," $result")
            setInfoGeneral(result) }

    }
      /**  private fun calcRealDistance(location: LatLng) {
            val distance: Double =
                SphericalUtil.computeDistanceBetween(location, MapUtils.getDestitationDelivery())
            binding.tvDistance.setText(
                getString(
                    R.string.tracking_distance,
                    MapUtils.formatDistance(distance)
                )
            )
            binding.btnFinish.setEnabled(distance < 60)
        }*/
    private  fun  setInfoGeneral (info: InfoGeneral){

         with(binding){

             tvTiempo.setText(info.rows[0].elements[0].duration.text)
             tvOrigen.setText(getString(R.string.origen,info.origins[0]))
             tvDestination.setText(getString(R.string.destino,info.destinations[0]))
             tvTotalDistance.setText(getString(R.string.total_distancia, info.rows[0].elements[0].distance.text)) }

    }


}

