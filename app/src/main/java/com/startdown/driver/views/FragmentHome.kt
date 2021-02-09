package com.startdown.driver.views

import android.graphics.drawable.Drawable
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.swiperefreshlayout.widget.CircularProgressDrawable
import com.bumptech.glide.Glide
import com.google.android.gms.location.*
import com.google.android.gms.maps.*
import com.startdown.driver.repositories.DriverRepository
import com.startdown.driver.R
import com.startdown.driver.databinding.FragmentHomeBinding
import com.startdown.driver.viewmodels.HomeViewFactory
import com.startdown.driver.viewmodels.HomeViewModel
import com.startdown.driver.viewmodels.HomeViewState
import kotlinx.android.synthetic.main.fragment_home.*


class FragmentHome: Fragment(){
    private lateinit var fusedLocationClient: FusedLocationProviderClient
    lateinit var vm: HomeViewModel
    lateinit var binding: FragmentHomeBinding
    lateinit var progressDrawable: CircularProgressDrawable
    val callback = object : Drawable.Callback {
        override fun unscheduleDrawable(who: Drawable, what: Runnable) {
        }

        override fun invalidateDrawable(who: Drawable) {
            powerButton.invalidate()
        }

        override fun scheduleDrawable(who: Drawable, what: Runnable, `when`: Long) {
        }
    }


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_home, container, false)
        val v = binding.root
        return v
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(requireActivity())

        vm = ViewModelProvider(this, HomeViewFactory(DriverRepository.instance))
            .get(HomeViewModel::class.java)
            .apply {
                viewState.observe(this@FragmentHome, this@FragmentHome::handleState)
            }

        binding.lifecycleOwner = this
        binding.vm = vm
        initView()
    }

    fun handleState(homeViewState: HomeViewState){
        if(homeViewState.loading){
            powerButton.icon = progressDrawable
            progressDrawable.callback = callback
            progressDrawable.start()
        }else{
            powerButton.setIconResource(R.drawable.ic_baseline_power_settings_new_24)
            progressDrawable.stop()
        }
        Glide.with(this).load(homeViewState.driver?.photoUrl).into(photo)
    }

    fun initView(){
        progressDrawable = CircularProgressDrawable(requireContext()).apply {
            // let's use large style just to better see one issue
            setStyle(CircularProgressDrawable.LARGE)

            setColorSchemeColors(ContextCompat.getColor(requireContext(), R.color.colorPrimary))

            //bounds definition is required to show drawable correctly
            val size = (centerRadius + strokeWidth).toInt() * 2
            setBounds(0, 0, size, size)
        }

        history.setOnClickListener {
            val navController = findNavController()
            navController.navigate(R.id.action_fragmentHome_to_fragmentHistory)
        }

    }

//    fun initMap(){
//        if (ActivityCompat.checkSelfPermission(
//                requireContext(),
//                Manifest.permission.ACCESS_FINE_LOCATION
//            ) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(
//                requireContext(),
//                Manifest.permission.ACCESS_COARSE_LOCATION
//            ) != PackageManager.PERMISSION_GRANTED
//        ) {
//            ActivityCompat.requestPermissions(
//                requireActivity(),
//                arrayOf(
//                    Manifest.permission.ACCESS_FINE_LOCATION,
//                    Manifest.permission.ACCESS_COARSE_LOCATION
//                ),
//                PERMISSIONS_REQUEST_ACCESS_FINE_LOCATION
//            )
//            return
//        }
//        updateLastLocation()
//
//    }
//    override fun onRequestPermissionsResult(
//        requestCode: Int,
//        permissions: Array<out String>,
//        grantResults: IntArray
//    ) {
//        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
//        if(requestCode == PERMISSIONS_REQUEST_ACCESS_FINE_LOCATION){
//            if(grantResults[0] == PackageManager.PERMISSION_GRANTED)
//                updateLastLocation()
//        }
//    }
//    @SuppressLint("MissingPermission")
//    fun updateLastLocation(){
//        mMap.isMyLocationEnabled = true
//        fusedLocationClient.lastLocation
//            .addOnSuccessListener { location: Location? ->
//                val latLng = location?.latitude?.let {
//                    LatLng(
//                        it, location?.longitude
//                    )
//                }
//                latLng?.let {
//                    mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(it, 15f))
////                    mMap.setOnCameraIdleListener {
////                        vm.reverseGeocoding(mMap.cameraPosition.target)
////                    }
//                }
//            }
//    }

    override fun onResume() {
        super.onResume()
//        map.onResume()
        vm.getDriver()
    }

    override fun onDestroyView() {
        super.onDestroyView()
//        map.onDestroy()
    }

//    override fun onMapReady(googleMap: GoogleMap) {
//        mMap = googleMap
//
//        initMap()
//    }
}