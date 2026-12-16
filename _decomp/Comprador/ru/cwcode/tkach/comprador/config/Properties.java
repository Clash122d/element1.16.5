// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.comprador.config;

import lombok.Generated;
import ru.cwcode.tkach.minedi.common.cwcode.config.Config;
import ru.cwcode.tkach.minedi.common.cwcode.config.ReloadableYmlConfig;

@Config
public class Properties extends ReloadableYmlConfig
{
    boolean buyerMenuAvailableOnlyAtAutoSellArea;
    boolean syncPlayerData;
    boolean syncHotItems;
    boolean autoSellOnBlockBreak;
    
    public Properties() {
        this.buyerMenuAvailableOnlyAtAutoSellArea = false;
        this.syncPlayerData = false;
        this.syncHotItems = true;
        this.autoSellOnBlockBreak = false;
    }
    
    @Generated
    public boolean isBuyerMenuAvailableOnlyAtAutoSellArea() {
        return this.buyerMenuAvailableOnlyAtAutoSellArea;
    }
    
    @Generated
    public boolean isSyncPlayerData() {
        return this.syncPlayerData;
    }
    
    @Generated
    public boolean isSyncHotItems() {
        return this.syncHotItems;
    }
    
    @Generated
    public boolean isAutoSellOnBlockBreak() {
        return this.autoSellOnBlockBreak;
    }
}
