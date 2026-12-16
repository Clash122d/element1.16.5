// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.config.sql;

import lombok.Generated;
import com.projectkorra.projectkorra.ProjectKorra;
import ru.cwcode.tkach.config.jackson.yaml.YmlConfig;

public class UpgradesSQLConfig extends YmlConfig
{
    private static UpgradesSQLConfig instance;
    private String url;
    private String username;
    private String password;
    private int timeout;
    private int maxPoolSize;
    
    public static UpgradesSQLConfig getInstance() {
        if (UpgradesSQLConfig.instance == null) {
            load();
        }
        return UpgradesSQLConfig.instance;
    }
    
    private static void load() {
        UpgradesSQLConfig.instance = (UpgradesSQLConfig)ProjectKorra.getYmlConfigManager().load("config/sql/upgrades", (Class)UpgradesSQLConfig.class);
    }
    
    private UpgradesSQLConfig() {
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
