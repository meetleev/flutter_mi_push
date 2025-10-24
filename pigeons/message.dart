import 'package:pigeon/pigeon.dart';

@ConfigurePigeon(
  PigeonOptions(
    dartOut: 'lib/src/messages.g.dart',
    dartOptions: DartOptions(),
    kotlinOut: 'android/src/main/kotlin/com/skyza/mi_push/Messages.g.kt',
    kotlinOptions: KotlinOptions(),
    copyrightHeader: 'pigeons/copyright.txt',
    dartPackageName: 'mi_push',
  ),
)
enum LogLevel { verbose, debug, info, warn, error, off }

@HostApi()
abstract class PushInterface {
  @async
  void setLogLevel(LogLevel level);
  @async
  LogLevel getLogLevel();

  /// 注册MiPush推送服务
  void registerPush(String appId, String appKey);

  /// 关闭MiPush推送服务
  void unregisterPush();

  /// 启用MiPush推送服务
  void enablePush();

  /// 禁用MiPush推送服务
  void disablePush();

  /// 恢复接收MiPush服务推送的消息，这时服务器会把暂停时期的推送消息重新推送过来
  void resumePush([String? category]);

  /// 暂停接收MiPush服务推送的消息
  void pausePush([String? category]);

  /// 为指定用户设置alias
  void setAlias(String alias, [String? category]);

  /// 取消指定用户的alias
  void unsetAlias(String alias, [String? category]);

  /// 为指定用户设置userAccount
  void setUserAccount(String userAccount, [String? category]);

  /// 取消指定用户的userAccount
  void unsetUserAccount(String userAccount, [String? category]);

  /// 为指定用户设置订阅topic
  void subscribe(String topic, [String? category]);

  /// 取消指定用户的订阅topic
  void unsubscribe(String topic, [String? category]);

  /// 设置允许推送时间 API,  category 周日为0,周一为1,以此类推, startHour 开始时间,24小时制, endHour 结束时间,24小时制
  void setPushTime({
    required int startHour,
    required int startMin,
    required int endHour,
    required int endMin,
    String? category,
  });

  /// 获取当前设备的当前应用的唯一标识，后台可基于此标识发送通知
  @async
  String getRegId();

  /// 客户端设置的别名列表
  @async
  List<String> getAllAlias();

  /// 客户端订阅的主题列表
  @async
  List<String> getAllTopic();

  /// 获取客户端所有设置的账号
  @async
  List<String> getAllUserAccount();

  /// 清除小米推送弹出的通知
  void clearNotification(int? notifyId);

  /// 客户端设置通知消息的提醒类型。注：当服务端指定了消息的提醒类型，会优选考虑客户端设置的
  void setLocalNotificationType(int notifyType);

  /// 清除客户端设置的通知消息提醒类型
  void clearLocalNotificationType();
}
