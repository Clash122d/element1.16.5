// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementdonationexchange.config;

import lombok.Generated;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonSetter;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonGetter;
import java.util.HashMap;
import java.util.Map;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonProperty;
import java.util.regex.Pattern;
import ru.cwcode.tkach.minedi.common.cwcode.config.Config;
import ru.cwcode.tkach.minedi.common.cwcode.config.ReloadableYmlConfig;

@Config(path = "config/general")
public class GeneralConfig extends ReloadableYmlConfig
{
    @JsonProperty("donate-pattern")
    private Pattern donatePattern;
    @JsonProperty("money-per-coin")
    private int moneyPerCoin;
    @JsonProperty("exchanges-count")
    private final Map<String, Integer> exchangesCount;
    
    public int getExchangesCount(final String permission) {
        return this.exchangesCount.getOrDefault(permission, this.exchangesCount.getOrDefault("default", 0));
    }
    
    private GeneralConfig() {
        this.donatePattern = Pattern.compile("^(\\d+)d\\.buydonate\\.(\\w+)$");
        this.moneyPerCoin = 1;
        this.exchangesCount = new HashMap<String, Integer>() {
            {
                this.put("default", 1);
            }
        };
    }
    
    public boolean saveAllEnabled() {
        return false;
    }
    
    @JsonGetter("donate-pattern")
    private String donatePattern() {
        return this.donatePattern.pattern();
    }
    
    @JsonSetter("donate-pattern")
    private void donatePattern(final String pattern) {
        this.donatePattern = Pattern.compile(pattern);
    }
    
    @Generated
    public Pattern getDonatePattern() {
        return this.donatePattern;
    }
    
    @Generated
    public int getMoneyPerCoin() {
        return this.moneyPerCoin;
    }
    
    @Generated
    public Map<String, Integer> getExchangesCount() {
        return this.exchangesCount;
    }
}
