package com.example.util

import android.content.Context
import android.net.ConnectivityManager
import android.net.Network
import android.net.NetworkCapabilities
import android.net.NetworkRequest
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext

object NetworkMonitor {

  /**
   * Checks if the device is currently connected to an active network with internet capability.
   */
  fun isOnline(context: Context): Boolean {
    val connectivityManager = context.getSystemService(Context.CONNECTIVITY_SERVICE) as? ConnectivityManager
      ?: return false

    val activeNetwork = connectivityManager.activeNetwork ?: return false
    val capabilities = connectivityManager.getNetworkCapabilities(activeNetwork) ?: return false

    val hasInternet = capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
    val hasTransport = capabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) ||
        capabilities.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) ||
        capabilities.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET)

    return hasInternet && (hasTransport || capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED))
  }
}

/**
 * Composable function that observes real-time network connectivity changes.
 * Returns true if online, false if offline.
 */
@Composable
fun rememberNetworkConnectedState(): State<Boolean> {
  val context = LocalContext.current.applicationContext
  val isConnected = remember { mutableStateOf(NetworkMonitor.isOnline(context)) }

  DisposableEffect(context) {
    val connectivityManager = context.getSystemService(Context.CONNECTIVITY_SERVICE) as? ConnectivityManager

    if (connectivityManager == null) {
      isConnected.value = true
      return@DisposableEffect onDispose {}
    }

    // Set initial state
    isConnected.value = NetworkMonitor.isOnline(context)

    val networkCallback = object : ConnectivityManager.NetworkCallback() {
      override fun onAvailable(network: Network) {
        isConnected.value = NetworkMonitor.isOnline(context)
      }

      override fun onLost(network: Network) {
        isConnected.value = NetworkMonitor.isOnline(context)
      }

      override fun onCapabilitiesChanged(network: Network, networkCapabilities: NetworkCapabilities) {
        isConnected.value = NetworkMonitor.isOnline(context)
      }
    }

    val request = NetworkRequest.Builder()
      .addCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
      .build()

    try {
      connectivityManager.registerNetworkCallback(request, networkCallback)
    } catch (_: Exception) {
      isConnected.value = NetworkMonitor.isOnline(context)
    }

    onDispose {
      try {
        connectivityManager.unregisterNetworkCallback(networkCallback)
      } catch (_: Exception) {
      }
    }
  }

  return isConnected
}
