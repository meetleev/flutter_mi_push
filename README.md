# mi_push

[![Pub](https://img.shields.io/pub/v/mi_push.svg?style=flat-square)](https://pub.dev/packages/mi_push)
[![support](https://img.shields.io/badge/platform-android%20-blue.svg)](https://pub.dev/packages/mi_push)

小米 推送API (mipush)

一个轻量级 Flutter 插件，用于集成 小米 推送 API。它简化了 小米 手机平台的推送通知开发，支持 token 注册、消息接收和回调处理。

## Usage

``` dart
    import 'package:mi_push/mi_push.dart';

    final pushPlugin = MiPush();
    final resp = await pushPlugin.registerPush( 'appId', 'appKey');
    final regId = await pushPlugin.getRegId();

```
[example](./example/lib/main.dart)

## Additional information

具体参考:[小米客户端API接口文档](https://dev.mi.com/xiaomihyperos/documentation/detail?pId=1544)
