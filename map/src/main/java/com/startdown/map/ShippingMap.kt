package com.startdown.map

import android.Manifest
import android.annotation.SuppressLint
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.location.Location
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.app.ActivityCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.MapView
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.model.*
import com.startdown.generalnetwork.model.Transaction
import com.startdown.map.vm.ShippingMapViewModel
import kotlinx.android.synthetic.main.fragment_home.*
import kotlinx.android.synthetic.main.fragment_shipping_map.*


class ShippingMap : Fragment(), OnMapReadyCallback {
    private val PERMISSIONS_REQUEST_ACCESS_FINE_LOCATION = 2
    private lateinit var fusedLocationClient: FusedLocationProviderClient
    internal val shippingMapViewModel: ShippingMapViewModel by activityViewModels()
    private lateinit var  merchantMarker: Marker
    private lateinit var destMarker: Marker

    lateinit var mMap: GoogleMap
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_shipping_map, container, false)

        val mapView = view.findViewById<MapView>(R.id.map)
        mapView.onCreate(savedInstanceState)
        mapView.getMapAsync(this)

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(requireActivity())
        return view
    }
    @SuppressLint("MissingPermission")
    fun getLastLocation() = fusedLocationClient.lastLocation
    @SuppressLint("MissingPermission")
    fun handleTransaction(transaction: Transaction?){
        val shippingDetail = transaction?.shippingDetail
        shippingDetail?.let { sd ->
            val merchantPos = sd.origin
            val merchantLatLng =  LatLng(merchantPos.lat, merchantPos.lng)
            val destPos = sd.destination
            val destLatLng =  LatLng(destPos.lat, destPos.lng)
            destMarker.apply {
                position = destLatLng
                isVisible = true
                when(transaction.shippingDetail?.status){
                    null -> {
                        alpha = 0.2F
                    }
                    Transaction.ShippingDetail.Status.GOING_TO_MERCHANT -> {
                        alpha = 0.2F
                    }
                    Transaction.ShippingDetail.Status.WAITING_ORDERS -> {
                        alpha = 0.2F
                    }
                    Transaction.ShippingDetail.Status.DELIVERY -> {
                        alpha = 1F
                    }
                    else -> {
                        alpha = 1F
                    }
                }
            }
            merchantMarker.apply {
                position = merchantLatLng
                isVisible = true
                when(transaction.shippingDetail?.status){
                    null -> {
                        alpha = 1F
                    }
                    Transaction.ShippingDetail.Status.GOING_TO_MERCHANT -> {
                        alpha = 1F
                    }
                    Transaction.ShippingDetail.Status.WAITING_ORDERS -> {
                        alpha = 1F
                    }
                    Transaction.ShippingDetail.Status.DELIVERY -> {
                        alpha = 0.2F
                    }
                    else -> {
                        alpha = 0.2F
                    }
                }
            }
            when(transaction.shippingDetail?.status){
                null -> {
                    route.setOnClickListener { route(merchantLatLng) }
                }
                Transaction.ShippingDetail.Status.GOING_TO_MERCHANT -> {
                    route.setOnClickListener { route(merchantLatLng) }
                }
                Transaction.ShippingDetail.Status.WAITING_ORDERS -> {
                    route.setOnClickListener { route(merchantLatLng) }
                }
                Transaction.ShippingDetail.Status.DELIVERY -> {
                    route.setOnClickListener { route(destLatLng) }
                }
                else -> {
                    route.setOnClickListener { route(destLatLng) }
                }
            }

            this.fusedLocationClient.lastLocation?.addOnCompleteListener {
                val myLock = it.result
                var maxEast = .0
                var maxWest = .0
                var maxNorth = .0
                var maxSouth = .0
                maxNorth = if(merchantLatLng.latitude > destLatLng.latitude && merchantLatLng.latitude > myLock.latitude)
                    merchantLatLng.latitude
                else if(destLatLng.latitude > myLock.latitude)
                    destLatLng.latitude
                else myLock.latitude
                maxSouth = if(merchantLatLng.latitude < destLatLng.latitude && merchantLatLng.latitude < myLock.latitude)
                    merchantLatLng.latitude
                else if(destLatLng.latitude < myLock.latitude)
                    destLatLng.latitude
                else myLock.latitude

                maxEast = if(merchantLatLng.longitude > destLatLng.longitude && merchantLatLng.longitude > myLock.longitude)
                    merchantLatLng.longitude
                else if(destLatLng.longitude > myLock.longitude)
                    destLatLng.longitude
                else myLock.longitude
                maxWest = if(merchantLatLng.longitude < destLatLng.longitude && merchantLatLng.longitude < myLock.longitude)
                    merchantLatLng.longitude
                else if(destLatLng.longitude < myLock.longitude)
                    destLatLng.longitude
                else myLock.longitude

                mMap.moveCamera(
                    CameraUpdateFactory.newLatLngBounds(
                        LatLngBounds(
                            LatLng(
                                maxSouth,
                                maxWest
                            ), LatLng(maxNorth, maxEast)
                        ), 100
                    )
                )
            }
        }
    }
    fun route(latLng: LatLng){
        val gmmIntentUri: Uri =
            Uri.parse("google.navigation:q=${latLng?.latitude},${latLng?.longitude}")
        val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri)
        mapIntent.setPackage("com.google.android.apps.maps")
        startActivity(mapIntent)

    }
    fun initMap(){
        if (ActivityCompat.checkSelfPermission(
                requireContext(),
                Manifest.permission.ACCESS_FINE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(
                requireContext(),
                Manifest.permission.ACCESS_COARSE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            ActivityCompat.requestPermissions(
                requireActivity(),
                arrayOf(
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                ),
                PERMISSIONS_REQUEST_ACCESS_FINE_LOCATION
            )
            return
        }
        val bitmap = BitmapFactory.decodeResource(resources, R.drawable.merchant_pos_marker)
        val scaledBitmap = Bitmap.createScaledBitmap(
            bitmap, 82,
            ((bitmap.height / bitmap.width.toFloat()) * 82.0).toInt(), false
        )


        merchantMarker = mMap.addMarker(
            MarkerOptions()
                .position(LatLng(0.0, 0.0))
                .icon(BitmapDescriptorFactory.fromBitmap(scaledBitmap))
        )
        destMarker = mMap.addMarker(MarkerOptions().position(LatLng(0.0, 0.0)))

        updateLastLocation()
        shippingMapViewModel.transaction.observe(
            this@ShippingMap,
            this@ShippingMap::handleTransaction
        )

    }
    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if(requestCode == PERMISSIONS_REQUEST_ACCESS_FINE_LOCATION){
            if(grantResults[0] == PackageManager.PERMISSION_GRANTED)
                updateLastLocation()
        }
    }
    @SuppressLint("MissingPermission")
    fun updateLastLocation(){
        mMap.isMyLocationEnabled = true
        fusedLocationClient.lastLocation
            .addOnSuccessListener { location: Location? ->
                val latLng = location?.latitude?.let {
                    LatLng(
                        it, location?.longitude
                    )
                }
                latLng?.let {
                    mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(it, 15f))
//                    mMap.setOnCameraIdleListener {
//                        vm.reverseGeocoding(mMap.cameraPosition.target)
//                    }
                }
            }
    }

    override fun onResume() {
        super.onResume()
        map.onResume()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        map.onDestroy()
    }

    override fun onMapReady(googleMap: GoogleMap) {
        mMap = googleMap
        initMap()
    }
}