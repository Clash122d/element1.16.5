// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.objects;

import java.util.ArrayList;

public class WorldProperties
{
    private final ArrayList<String> worlds;
    private final MoneyProperties moneyProperties;
    private final CCommandProperties cCommandProperties;
    private final CItemProperties cItemProperties;
    private final CExpProperties cExpProperties;
    
    public WorldProperties(final ArrayList<String> worlds, final MoneyProperties moneyProperties, final CCommandProperties cCommandProperties, final CItemProperties cItemProperties, final CExpProperties cExpProperties) {
        this.worlds = worlds;
        this.moneyProperties = moneyProperties;
        this.cCommandProperties = cCommandProperties;
        this.cItemProperties = cItemProperties;
        this.cExpProperties = cExpProperties;
    }
    
    public ArrayList<String> getWorlds() {
        return this.worlds;
    }
    
    public MoneyProperties getMoneyProperties() {
        return this.moneyProperties;
    }
    
    public CCommandProperties getCCommandProperties() {
        return this.cCommandProperties;
    }
    
    public CItemProperties getCItemProperties() {
        return this.cItemProperties;
    }
    
    public CExpProperties getCExpProperties() {
        return this.cExpProperties;
    }
}
