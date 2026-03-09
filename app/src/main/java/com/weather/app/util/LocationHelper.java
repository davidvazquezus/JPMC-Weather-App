package com.weather.app.util;

import android.Manifest;
import android.content.Context;
import android.content.pm.PackageManager;

import androidx.core.content.ContextCompat;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.Priority;
import com.google.android.gms.tasks.CancellationTokenSource;

/**
 * Java helper class for accessing the device's current GPS location.
 * Written in Java to satisfy the requirement for a Kotlin + Java mix.
 *
 * Uses FusedLocationProviderClient for battery-efficient location retrieval.
 */
public class LocationHelper {

    /** Callback interface to return location results back to Kotlin callers. */
    public interface LocationCallback {
        void onSuccess(double lat, double lon);
        void onFailure(String reason);
    }

    private final Context context;
    private final FusedLocationProviderClient fusedLocationClient;

    public LocationHelper(Context context) {
        this.context = context;
        this.fusedLocationClient = LocationServices.getFusedLocationProviderClient(context);
    }

    /**
     * Checks whether both COARSE and FINE location permissions are granted.
     *
     * @return true if at least COARSE_LOCATION is granted.
     */
    public boolean hasLocationPermission() {
        int coarse = ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_COARSE_LOCATION);
        int fine   = ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_FINE_LOCATION);
        return coarse == PackageManager.PERMISSION_GRANTED || fine == PackageManager.PERMISSION_GRANTED;
    }

    /**
     * Requests the current location using the Fused Location Provider.
     * Calls [callback.onSuccess] with lat/lon if permission is granted and location is available.
     * Calls [callback.onFailure] with a reason string otherwise.
     *
     * NOTE: This method requires location permission to already be granted.
     * Permission requests must be made from an Activity/Fragment context.
     *
     * @param callback Result callback
     */
    public void getCurrentLocation(LocationCallback callback) {
        if (!hasLocationPermission()) {
            callback.onFailure("Location permission not granted");
            return;
        }

        try {
            CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();

            fusedLocationClient.getCurrentLocation(
                Priority.PRIORITY_BALANCED_POWER_ACCURACY,
                cancellationTokenSource.getToken()
            ).addOnSuccessListener(location -> {
                if (location != null) {
                    callback.onSuccess(location.getLatitude(), location.getLongitude());
                } else {
                    callback.onFailure("Location unavailable. Try searching manually.");
                }
            }).addOnFailureListener(e -> {
                callback.onFailure("Failed to get location: " + e.getMessage());
            });
        } catch (SecurityException e) {
            // This should never happen since we check permissions above,
            // but we handle it defensively just in case.
            callback.onFailure("Location permission denied: " + e.getMessage());
        }
    }
}
