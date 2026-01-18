
package com.nativelocalstorage

import android.content.Context
import android.content.SharedPreferences
import com.nativelocalstorage.NativeLocalStorageSpec
import com.facebook.react.bridge.ReactApplicationContext
import android.util.Log


// Now it's time to write some Android platform code to make sure localStorage survives after the application is closed.
// The first step is to implement the generated NativeLocalStorageSpec interface:
class NativeLocalStorageModule(reactContext:ReactApplicationContext):NativeLocalStorageSpec(reactContext){

  override fun getName()= NAME

  override fun setItem(value:String, key:String){
 Log.d( "NativeLocalStorageModule","LOGCAT YOLO ")
    val sharedPref = getReactApplicationContext().getSharedPreferences("my_prefs", Context.MODE_PRIVATE)
    val editor = sharedPref.edit()
    editor.putString(key, value)
    editor.apply() 
  }

  override fun getItem( key:String):String?{
      val sharedPref = getReactApplicationContext().getSharedPreferences("my_prefs", Context.MODE_PRIVATE)
      val username = sharedPref.getString(key, null)
      return username.toString()
  }

  override fun removeItem(key:String){
      val sharedPref = getReactApplicationContext().getSharedPreferences("my_prefs", Context.MODE_PRIVATE)
      val editor = sharedPref.edit()
      editor.remove(key)
      editor.apply() 
  }
  override fun clear() {
      val sharedPref = getReactApplicationContext().getSharedPreferences("my_prefs", Context.MODE_PRIVATE)
      val editor = sharedPref.edit()
      editor.clear()
      editor.apply()
    }

  companion object {
    const val NAME ="NativeLocalStorage"
  }

}
