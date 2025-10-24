import 'package:mi_push/src/messages.g.dart';

export 'src/messages.g.dart';
    

class MiPush {
  final PushInterface _pushInterface = PushInterface();

  factory MiPush() => instance;

  static MiPush get instance => MiPush._();
  MiPush._();

  Future<void> setLogLevel(LogLevel level) => _pushInterface.setLogLevel(level);
  Future<LogLevel> getLogLevel() => _pushInterface.getLogLevel();

  /// 注册MiPush推送服务
  Future<void> registerPush(String appId, String appKey) =>
      _pushInterface.registerPush(appId, appKey);

  /// 关闭MiPush推送服务
  Future<void> unregisterPush() => _pushInterface.unregisterPush();

  /// 启用MiPush推送服务
  Future<void> enablePush() => _pushInterface.enablePush();

  /// 禁用MiPush推送服务
  Future<void> disablePush() => _pushInterface.disablePush();

  /// 恢复接收MSP服务推送的消息，这时服务器会把暂停时期的推送消息重新推送过来, 扩展参数，暂时没有用途
  Future<void> resumePush([String? category]) =>
      _pushInterface.resumePush(category);

  /// 暂停接收MSP服务推送的消息,扩展参数，暂时没有用途
  Future<void> pausePush([String? category]) =>
      _pushInterface.pausePush(category);

  /// 为指定用户设置alias,扩展参数，暂时没有用途
  Future<void> setAlias(String alias, [String? category]) =>
      _pushInterface.setAlias(alias, category);

  /// 取消指定用户的alias,扩展参数，暂时没有用途
  Future<void> unsetAlias(String alias, [String? category]) =>
      _pushInterface.unsetAlias(alias, category);

  /// 为指定用户设置userAccount, 扩展参数，暂时没有用途
  Future<void> setUserAccount(String userAccount, [String? category]) =>
      _pushInterface.setUserAccount(userAccount, category);

  /// 取消指定用户的userAccount, 扩展参数，暂时没有用途
  Future<void> unsetUserAccount(String userAccount, [String? category]) =>
      _pushInterface.unsetUserAccount(userAccount, category);

  /// 为指定用户设置订阅topic, 扩展参数，暂时没有用途
  Future<void> subscribe(String topic, [String? category]) =>
      _pushInterface.subscribe(topic, category);

  /// 取消指定用户的订阅topic, 扩展参数，暂时没有用途
  Future<void> unsubscribe(String topic, [String? category]) =>
      _pushInterface.unsubscribe(topic, category);

  /// 获取当前设备的当前应用的唯一标识，后台可基于此标识发送通知
  Future<String> getRegId() => _pushInterface.getRegId();

  /// 获取MSP推送服务状态
  Future<void> setPushTime(
          {required int startHour,
          int startMin = 0,
          required int endHour,
          int endMin = 0,
          String? category}) =>
      _pushInterface.setPushTime(
          startHour: startHour,
          startMin: startMin,
          endHour: endHour,
          endMin: endMin,
          category: category);

  /// 客户端设置的别名列表
  Future<List<String>> getAllAlias() => _pushInterface.getAllAlias();

  /// 获取客户端所有设置的账号
  Future<List<String>> getAllUserAccount() =>
      _pushInterface.getAllUserAccount();

  /// 客户端订阅的主题列表
  Future<List<String>> getAllTopic() => _pushInterface.getAllTopic();

  /// 清除小米推送弹出的通知
  Future<void> clearNotification(int? notifyId) =>
      _pushInterface.clearNotification(notifyId);

  /// 客户端设置通知消息的提醒类型。注：当服务端指定了消息的提醒类型，会优选考虑客户端设置的
  Future<void> setLocalNotificationType(int notifyType) =>
      _pushInterface.setLocalNotificationType(notifyType);

  /// 清除客户端设置的通知消息提醒类型
  Future<void> clearLocalNotificationType(int notifyType) =>
      _pushInterface.clearLocalNotificationType();
}
