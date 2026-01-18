package com.nativelocalstorage

import com.facebook.react.BaseReactPackage
import com.facebook.react.bridge.NativeModule
import com.facebook.react.bridge.ReactApplicationContext
import com.facebook.react.module.model.ReactModuleInfo 
import com.facebook.react.module.model.ReactModuleInfoProvider

// Next we need to create NativeLocalStoragePackage. It provides an object to register our Module in the React Native runtime, by wrapping it as a Base Native Package:

class NativeLocalStoragePackage: BaseReactPackage(){

    override fun getModule(name:String,reactContext:ReactApplicationContext): NativeModule? = 
      if(name == NativeLocalStorageModule.NAME){
          NativeLocalStorageModule(reactContext)
        } else {
          null
    }

    override fun getReactModuleInfoProvider()= ReactModuleInfoProvider{
      mapOf(
        NativeLocalStorageModule.NAME to ReactModuleInfo(
          name = NativeLocalStorageModule.NAME,
          className = NativeLocalStorageModule.NAME,
          canOverrideExistingModule = false,
          needsEagerInit = false,
          isCxxModule = false,
          isTurboModule = true

        )
      )
    }
}