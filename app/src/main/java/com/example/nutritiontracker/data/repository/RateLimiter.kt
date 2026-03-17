package com.example.nutritiontracker.data.repository

class RateLimiter<K>(
    private val timeout: Long
) {

    private val timestamps = mutableMapOf<K, Long>()

    fun generalLockout(): Boolean {
        return false
    }
    fun shouldFetch(key: K): Boolean {

        val now = System.currentTimeMillis()
        val last = timestamps[key]

        val instanceResult:Boolean =  if (last == null || now - last > timeout) {

            timestamps[key] = now
            true

        } else {
            false
        }

        return instanceResult && generalLockout()
    }
}