// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.util.config;

import java.util.Objects;
import org.by1337.blib.configuration.YamlContext;

public class DbCfg
{
    private DbType dbType;
    private String serverId;
    private int lastSeed;
    private boolean isHead;
    private String host;
    private String dbName;
    private String user;
    private String password;
    private int port;
    private final YamlContext context;
    private RedisConfig redisConfig;
    
    public DbCfg(final YamlContext context) {
        this.context = context;
        this.load();
    }
    
    private void load() {
        this.dbType = (this.context.getAsString("db-type").equals("file") ? DbType.FILE : DbType.MYSQL);
        this.serverId = this.context.getAsString("server-id");
        this.lastSeed = this.context.getAsInteger("name-generator.last-seed");
        this.isHead = this.context.getAsBoolean("mysql-settings.is-head");
        this.host = this.context.getAsString("mysql-settings.host");
        this.dbName = this.context.getAsString("mysql-settings.db-name");
        this.user = this.context.getAsString("mysql-settings.user");
        this.password = this.context.getAsString("mysql-settings.password");
        this.port = this.context.getAsInteger("mysql-settings.port");
        (this.redisConfig = new RedisConfig()).load(this.context.get("redis").getAsYamlContext());
    }
    
    public void validate() {
        Objects.requireNonNull(this.serverId, "missing server-id!");
        Objects.requireNonNull(this.host, "missing mysql-settings.host");
        Objects.requireNonNull(this.dbName, "missing mysql-settings.db-name");
        Objects.requireNonNull(this.user, "missing mysql-settings.user");
        Objects.requireNonNull(this.password, "missing mysql-settings.password");
    }
    
    public DbType getDbType() {
        return this.dbType;
    }
    
    public String getServerId() {
        return this.serverId;
    }
    
    public int getLastSeed() {
        return this.lastSeed;
    }
    
    public boolean isHead() {
        return this.isHead;
    }
    
    public String getHost() {
        return this.host;
    }
    
    public String getDbName() {
        return this.dbName;
    }
    
    public String getUser() {
        return this.user;
    }
    
    public String getPassword() {
        return this.password;
    }
    
    public int getPort() {
        return this.port;
    }
    
    public RedisConfig redisConfig() {
        return this.redisConfig;
    }
    
    public YamlContext getContext() {
        return this.context;
    }
    
    public enum DbType
    {
        MYSQL, 
        FILE;
    }
    
    public static class RedisConfig
    {
        private String host;
        private int port;
        private int dbIndex;
        private int maxTotal;
        private int maxIdle;
        private int minIdle;
        private String user;
        private String password;
        
        public void load(final YamlContext context) {
            this.host = context.getAsString("host");
            this.port = context.getAsInteger("port");
            this.dbIndex = context.getAsInteger("db-index");
            this.maxTotal = context.getAsInteger("pool-settings.max-total");
            this.maxIdle = context.getAsInteger("pool-settings.max-idle");
            this.minIdle = context.getAsInteger("pool-settings.min-idle");
            this.user = context.getAsString("auth.user", (String)null);
            this.password = context.getAsString("auth.password", (String)null);
        }
        
        public String host() {
            return this.host;
        }
        
        public int port() {
            return this.port;
        }
        
        public int dbIndex() {
            return this.dbIndex;
        }
        
        public int maxTotal() {
            return this.maxTotal;
        }
        
        public int maxIdle() {
            return this.maxIdle;
        }
        
        public int minIdle() {
            return this.minIdle;
        }
        
        public String user() {
            return this.user;
        }
        
        public String password() {
            return this.password;
        }
    }
}
