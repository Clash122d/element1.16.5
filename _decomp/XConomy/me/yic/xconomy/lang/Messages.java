// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.lang;

import org.jetbrains.annotations.Nullable;
import kotlin.Metadata;

@Metadata(mv = { 1, 5, 1 }, k = 1, xi = 48, d1 = { "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¨\u0006\u0006" }, d2 = { "Lme/yic/xconomy/lang/Messages;", "", "()V", "gettag", "", "message", "XConomy-Core" })
public final class Messages
{
    @Nullable
    public final String gettag(@Nullable final String message) {
        String tag = message;
        if (message != null) {
            switch (message) {
                case "vault-baltop-tips-b": {
                    tag = "vault-baltop-tips-b";
                    break;
                }
                case "\u65e0\u6cd5\u8fde\u63a5\u5230\u6570\u636e\u5e93-----": {
                    tag = "unable-connect";
                    break;
                }
                case "\u53d1\u73b0 DatabaseDrivers": {
                    tag = "found-databasedrivers";
                    break;
                }
                case "vault-baltop-tips-a": {
                    tag = "vault-baltop-tips-a";
                    break;
                }
                case "\u8ba2\u9605Redis\u9891\u9053\u6210\u529f, channel ": {
                    tag = "redis-subscribe";
                    break;
                }
                case "Redis\u76d1\u542c\u7ebf\u7a0b\u521b\u5efa\u4e2d": {
                    tag = "redis-create";
                    break;
                }
                case "\u81ea\u5b9a\u4e49\u6587\u4ef6\u5939\u8def\u5f84\u4e0d\u5b58\u5728": {
                    tag = "no-custom-path";
                    break;
                }
                case "\u5df2\u5f00\u542fBungeeCord\u540c\u6b65": {
                    tag = "enable-bungeecord";
                    break;
                }
                case "BungeeCord\u540c\u6b65\u672a\u5f00\u542f": {
                    tag = "not-enable-bungeecord";
                    break;
                }
                case "XConomy\u52a0\u8f7d\u6210\u529f": {
                    tag = "enable-success";
                    break;
                }
                case "\u672a\u627e\u5230 'org.slf4j.Logger'": {
                    tag = "slf4j-unfound";
                    break;
                }
                case "\u7f13\u5b58\u6587\u4ef6\u521b\u5efa\u5f02\u5e38": {
                    tag = "cache-file-creation-exception";
                    break;
                }
                case "SQLite\u6587\u4ef6\u8def\u5f84\u8bbe\u7f6e\u9519\u8bef": {
                    tag = "custom-path-error";
                    break;
                }
                case "\u8fde\u63a5\u6b63\u5e38": {
                    tag = "connect-success";
                    break;
                }
                case "JDBC\u9a71\u52a8\u52a0\u8f7d\u5931\u8d25": {
                    tag = "jdbc-fail";
                    break;
                }
                case "\u53d1\u73b0\u65b0\u7248\u672c ": {
                    tag = "found-version";
                    break;
                }
                case "\u8fde\u63a5\u5f02\u5e38": {
                    tag = "connect-fail";
                    break;
                }
                case "\u53d1\u73b0 PlaceholderAPI": {
                    tag = "found-placeholderapi";
                    break;
                }
                case "\u6587\u4ef6\u5939\u521b\u5efa\u5f02\u5e38": {
                    tag = "create-folder-fail";
                    break;
                }
                case "\u6570\u636e\u4fdd\u5b58\u65b9\u5f0f": {
                    tag = "saving-mode";
                    break;
                }
                case "\u8fde\u63a5\u65ad\u5f00\u5931\u8d25": {
                    tag = "disconnect-fail";
                    break;
                }
                case "\u8bed\u8a00\u6587\u4ef6\u521b\u5efa\u5f02\u5e38": {
                    tag = "create-language-file-fail";
                    break;
                }
                case "§6\u63a7\u5236\u53f0\u65e0\u6cd5\u4f7f\u7528\u8be5\u6307\u4ee4": {
                    tag = "console-ban-commands";
                    break;
                }
                case "\u5df2\u662f\u6700\u65b0\u7248\u672c": {
                    tag = "is-new-version";
                    break;
                }
                case "XConomy\u5df2\u6210\u529f\u5378\u8f7d": {
                    tag = "disable-success";
                    break;
                }
                case "\u5347\u7ea7\u6570\u636e\u5e93\u8868\u683c\u3002\u3002\u3002": {
                    tag = "upgrade-database";
                    break;
                }
                case "§amessage.yml\u91cd\u8f7d\u6210\u529f": {
                    tag = "messege-reload";
                    break;
                }
                case " \u540d\u79f0\u5df2\u66f4\u6539!": {
                    tag = "username-modified";
                    break;
                }
                case "§c\u8be5\u6307\u4ee4\u4e0d\u652f\u6301\u5728\u534a\u6b63\u7248\u6a21\u5f0f\u4e2d\u4f7f\u7528": {
                    tag = "semi-mode-ban-commands";
                    break;
                }
                case "\u6536\u5230\u4e0d\u540c\u7248\u672c\u63d2\u4ef6\u7684\u6570\u636e\uff0c\u65e0\u6cd5\u540c\u6b65\uff0c\u5f53\u524d\u63d2\u4ef6\u7248\u672c ": {
                    tag = "different-version";
                    break;
                }
                case "\u5df2\u521b\u5efa\u4e00\u4e2a\u65b0\u7684\u8bed\u8a00\u6587\u4ef6": {
                    tag = "create-language-file-success";
                    break;
                }
                case "\u91cd\u65b0\u8fde\u63a5\u6210\u529f": {
                    tag = "reconnect-success";
                    break;
                }
                case "\u8fde\u63a5\u6c60\u672a\u542f\u7528": {
                    tag = "pool-disable";
                    break;
                }
                case "§cBC\u6a21\u5f0f\u5f00\u542f\u7684\u60c5\u51b5\u4e0b,\u65e0\u6cd5\u5728\u65e0\u4eba\u7684\u670d\u52a1\u5668\u4e2d\u4f7f\u7528OP\u547d\u4ee4": {
                    tag = "no-player-tips";
                    break;
                }
                case "\u53d6\u6d88\u8ba2\u9605Redis\u9891\u9053": {
                    tag = "redis-unsubscribe";
                    break;
                }
                case "\u68c0\u67e5\u66f4\u65b0\u5931\u8d25": {
                    tag = "check-version-fail";
                    break;
                }
                default:
                    break;
            }
        }
        return tag;
    }
}
