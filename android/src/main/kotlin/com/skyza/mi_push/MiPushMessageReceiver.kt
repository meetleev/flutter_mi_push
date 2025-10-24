package com.skyza.mi_push

import android.content.Context
import com.xiaomi.mipush.sdk.MiPushCommandMessage
import com.xiaomi.mipush.sdk.MiPushMessage
import com.xiaomi.mipush.sdk.PushMessageReceiver

class MiPushMessageReceiver : PushMessageReceiver() {
    override fun onNotificationMessageClicked(context: Context?, message: MiPushMessage?) {
        super.onNotificationMessageClicked(context, message)
        LogUtils.debug("onNotificationMessageClicked: [%${message?:""}]")
    }

    override fun onNotificationMessageArrived(context: Context?, message: MiPushMessage?) {
        super.onNotificationMessageArrived(context, message)
        LogUtils.debug("onNotificationMessageArrived: [%${message?:""}]")
    }

    override fun onRequirePermissions(context: Context?, p1: Array<out String?>?) {
        super.onRequirePermissions(context, p1)
        LogUtils.debug("onRequirePermissions: [%${p1?:""}]")
    }

    override fun onCommandResult(context: Context?, p1: MiPushCommandMessage?) {
        super.onCommandResult(context, p1)
        LogUtils.debug("onCommandResult: [%${p1?:""}]")
    }

    override fun onReceiveRegisterResult(context: Context?, p1: MiPushCommandMessage?) {
        super.onReceiveRegisterResult(context, p1)
        LogUtils.debug("onReceiveRegisterResult: [%${p1?:""}]")

    }
}