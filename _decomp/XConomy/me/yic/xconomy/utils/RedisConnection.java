// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.utils;

import me.yic.xconomy.info.DataBaseConfig;
import java.nio.charset.StandardCharsets;
import me.yic.xc_libs.redis.jedis.Jedis;
import me.yic.xc_libs.pool2.pool2.impl.GenericObjectPoolConfig;
import me.yic.xc_libs.redis.jedis.JedisPoolConfig;
import me.yic.xconomy.info.SyncChannalType;
import me.yic.xconomy.XConomyLoad;
import me.yic.xconomy.lang.MessagesManager;
import me.yic.xconomy.XConomy;
import me.yic.xc_libs.redis.jedis.JedisPool;
import me.yic.xconomy.data.redis.RedisSubscriber;

public class RedisConnection
{
    public static final byte[] channelname;
    public static final RedisSubscriber subscriber;
    private static final String url;
    private static final int port;
    private static final int dbindex;
    private static final String user;
    private static final String password;
    private static final int maxtotal;
    private static final int maxidle;
    private static final int minidle;
    public static JedisPool jedis;
    
    public static void close() {
        RedisConnection.subscriber.close();
        RedisConnection.jedis.close();
    }
    
    public static boolean connectredis() {
        try {
            Class.forName("org.slf4j.Logger");
        }
        catch (final ClassNotFoundException e) {
            XConomy.getInstance().logger("\u672a\u627e\u5230 'org.slf4j.Logger'", 1, null);
            XConomy.getInstance().logger(null, 0, MessagesManager.systemMessage("\u8fde\u63a5\u5f02\u5e38").replace("%type%", "Redis"));
            return false;
        }
        if (XConomyLoad.Config.SYNCDATA_TYPE.equals(SyncChannalType.REDIS)) {
            final JedisPoolConfig jedisconfig = new JedisPoolConfig();
            jedisconfig.setMaxTotal(RedisConnection.maxtotal);
            jedisconfig.setMaxIdle(RedisConnection.maxidle);
            jedisconfig.setMinIdle(RedisConnection.minidle);
            RedisConnection.jedis = new JedisPool(jedisconfig, RedisConnection.url, RedisConnection.port, 3000, RedisConnection.user, RedisConnection.password);
            try {
                getResource();
                XConomy.getInstance().logger(null, 0, MessagesManager.systemMessage("\u8fde\u63a5\u6b63\u5e38").replace("%type%", "Redis"));
            }
            catch (final Exception e2) {
                XConomy.getInstance().logger(null, 0, MessagesManager.systemMessage("\u8fde\u63a5\u5f02\u5e38").replace("%type%", "Redis"));
                e2.printStackTrace();
                return false;
            }
        }
        return true;
    }
    
    public static void returnResource(final Jedis jedisc) {
        if (jedisc != null) {
            RedisConnection.jedis.returnResource(jedisc);
        }
    }
    
    public static Jedis getResource() {
        final Jedis jr = RedisConnection.jedis.getResource();
        jr.select(RedisConnection.dbindex);
        return jr;
    }
    
    static {
        channelname = "XConomy_Sync".getBytes(StandardCharsets.UTF_8);
        subscriber = new RedisSubscriber();
        url = DataBaseConfig.config.getString("Redis.host");
        port = DataBaseConfig.config.getInt("Redis.port");
        dbindex = DataBaseConfig.config.getInt("Redis.db-index");
        user = DataBaseConfig.config.getString("Redis.auth.user");
        password = DataBaseConfig.config.getString("Redis.auth.pass");
        maxtotal = DataBaseConfig.config.getInt("Redis.pool-settings.max-total");
        maxidle = DataBaseConfig.config.getInt("Redis.pool-settings.max-idle");
        minidle = DataBaseConfig.config.getInt("Redis.pool-settings.min-idle");
    }
}
