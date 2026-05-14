package com.glyphotchi.app

import android.app.Service
import android.content.ComponentName
import android.content.Intent
import android.os.IBinder
import android.util.Log
import com.nothing.glyph.Glyph
import com.nothing.glyph.GlyphMatrixManager

class GlyphotchiToyService : Service() {
    
    companion object {
        private const val TAG = "GlyphotchiToyService"
    }
    
    private var mGM: GlyphMatrixManager? = null
    private var mCallback: GlyphMatrixManager.Callback? = null
    
    override fun onBind(intent: Intent): IBinder? {
        Log.d(TAG, "Service bound")
        init()
        return null
    }
    
    override fun onUnbind(intent: Intent): Boolean {
        Log.d(TAG, "Service unbound")
        mGM?.turnOff()
        mGM?.unInit()
        mGM = null
        mCallback = null
        return false
    }
    
    private fun init() {
        mGM = GlyphMatrixManager.getInstance(applicationContext)
        mCallback = object : GlyphMatrixManager.Callback {
            override fun onServiceConnected(componentName: ComponentName) {
                Log.d(TAG, "GlyphMatrix service connected")
                mGM?.register(Glyph.DEVICE_23112)
                // TODO: Add your Glyph Matrix patterns here
            }
            
            override fun onServiceDisconnected(componentName: ComponentName) {
                Log.d(TAG, "GlyphMatrix service disconnected")
            }
        }
        mGM?.init(mCallback)
    }
}
