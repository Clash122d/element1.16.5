// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementdonationexchange.config.sql;

import lombok.Generated;
import ru.cwcode.tkach.minedi.common.cwcode.config.Config;
import ru.cwcode.tkach.minedi.common.cwcode.config.ReloadableYmlConfig;

@Config(path = "config/sql/exchange")
public class ExchangeSQLConfig extends ReloadableYmlConfig
{
    private String url;
    private String username;
    private String password;
    private int timeout;
    private int maxPoolSize;
    
    private ExchangeSQLConfig() {
        this.url = "jdbc:mysql://localhost:3306/elementcraft?useUnicode=true&characterEncoding=utf8&autoReconnect=true";
        this.username = "admin";
        this.password = "admin";
        this.timeout = 3000;
        this.maxPoolSize = 5;
    }
    
    @Generated
    public String getUrl() {
        return this.url;
    }
    
    @Generated
    public String getUsername() {
        return this.username;
    }
    
    @Generated
    public String getPassword() {
        return this.password;
    }
    
    @Generated
    public int getTimeout() {
        return this.timeout;
    }
    
    @Generated
    public int getMaxPoolSize() {
        return this.maxPoolSize;
    }
}
