package com.skyza.mi_push

import LogLevel
import PushInterface
import android.content.Context
import com.xiaomi.channel.commonutils.logger.LoggerInterface
import com.xiaomi.mipush.sdk.Logger
import com.xiaomi.mipush.sdk.MiPushClient
import io.flutter.embedding.engine.plugins.FlutterPlugin


/** MiPushPlugin */
class MiPushPlugin : FlutterPlugin, PushInterface {
    /// This local reference serves to register the plugin with the Flutter Engine and unregister it
    /// when the Flutter Engine is detached from the Activity
    private var pluginBinding: FlutterPlugin.FlutterPluginBinding? = null
    private var applicationContext: Context? = null
    override fun onAttachedToEngine(flutterPluginBinding: FlutterPlugin.FlutterPluginBinding) {
        pluginBinding = flutterPluginBinding
        applicationContext = pluginBinding?.applicationContext
        PushInterface.setUp(flutterPluginBinding.binaryMessenger, this)
    }

    override fun onDetachedFromEngine(binding: FlutterPlugin.FlutterPluginBinding) {
    }

    override fun setLogLevel(
        level: LogLevel,
        callback: (Result<Unit>) -> Unit
    ) {
        LogUtils.setLogLevel(level)
    }

    override fun getLogLevel(callback: (Result<LogLevel>) -> Unit) {
        callback(Result.success(LogUtils.getLogLevel()))
    }

    override fun registerPush(appId: String, appKey: String) {
        MiPushClient.registerPush(applicationContext, appId, appKey)
        val newLogger: LoggerInterface = object : LoggerInterface {
            override fun setTag(tag: String?) {
                // ignore
            }

            override fun log(content: String?, t: Throwable?) {
                LogUtils.debug("mi-log:${content}, $t")
            }

            override fun log(content: String?) {
                LogUtils.debug("mi-log:${content}")
            }
        }
        Logger.setLogger(applicationContext, newLogger)
    }

    override fun unregisterPush() {
        MiPushClient.unregisterPush(applicationContext)
    }

    override fun enablePush() {
        MiPushClient.enablePush(applicationContext)
    }

    override fun disablePush() {
        MiPushClient.disablePush(applicationContext)
    }

    override fun resumePush(category: String?) {
        MiPushClient.resumePush(applicationContext, category)
    }

    override fun pausePush(category: String?) {
        MiPushClient.pausePush(applicationContext, category)
    }

    override fun setAlias(alias: String, category: String?) {
        MiPushClient.setAlias(applicationContext, alias, category)
    }

    override fun unsetAlias(alias: String, category: String?) {
        MiPushClient.unsetAlias(applicationContext, alias, category)
    }

    override fun setUserAccount(userAccount: String, category: String?) {
        MiPushClient.setUserAccount(applicationContext, userAccount, category)
    }

    override fun unsetUserAccount(userAccount: String, category: String?) {
        MiPushClient.unsetUserAccount(applicationContext, userAccount, category)
    }

    override fun subscribe(topic: String, category: String?) {
        MiPushClient.subscribe(applicationContext, topic, category)
    }

    override fun unsubscribe(topic: String, category: String?) {
        MiPushClient.unsubscribe(applicationContext, topic, category)
    }


    override fun setPushTime(
        startHour: Long,
        startMin: Long,
        endHour: Long,
        endMin: Long,
        category: String?
    ) {
        MiPushClient.setAcceptTime(
            applicationContext,
            startHour.toInt(), startMin.toInt(), endHour.toInt(), endMin.toInt(), category
        )
    }

    override fun getRegId(callback: (Result<String>) -> Unit) {
        try {
            val token = MiPushClient.getRegId(applicationContext)
            callback(Result.success(token))
        } catch (e: Exception) {
            e.printStackTrace()
            callback(Result.failure(e))
        }
    }

    override fun getAllAlias(callback: (Result<List<String>>) -> Unit) {
        try {
            val alias = MiPushClient.getAllAlias(applicationContext)
            callback(Result.success(alias))
        } catch (e: Exception) {
            e.printStackTrace()
            callback(Result.failure(e))
        }
    }

    override fun getAllTopic(callback: (Result<List<String>>) -> Unit) {
        try {
            val topics = MiPushClient.getAllTopic(applicationContext)
            callback(Result.success(topics))
        } catch (e: Exception) {
            e.printStackTrace()
            callback(Result.failure(e))
        }
    }

    override fun getAllUserAccount(callback: (Result<List<String>>) -> Unit) {
        try {
            val allUserAccount = MiPushClient.getAllUserAccount(applicationContext)
            callback(Result.success(allUserAccount))
        } catch (e: Exception) {
            e.printStackTrace()
            callback(Result.failure(e))
        }
    }


    override fun clearNotification(notifyId: Long?) {
        if (null != notifyId)
            MiPushClient.clearNotification(applicationContext, notifyId.toInt())
        else MiPushClient.clearNotification(applicationContext)

    }

    override fun setLocalNotificationType(notifyType: Long) {
        MiPushClient.setLocalNotificationType(applicationContext, notifyType.toInt())
    }

    override fun clearLocalNotificationType() {
        MiPushClient.clearLocalNotificationType(applicationContext)
    }


}
