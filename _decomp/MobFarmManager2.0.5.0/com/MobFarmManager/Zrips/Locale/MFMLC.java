// 
// Decompiled by Procyon v0.6.0
// 

package com.MobFarmManager.Zrips.Locale;

public enum MFMLC
{
    info_prefix("info_prefix", 0, "&e[&aMFM&e] "), 
    info_ArmorStandlLimit("info_ArmorStandlLimit", 1, "&6You cant place armor stand in this chunk. Max alowed is &e[amount]&6!"), 
    info_ItemFrameLimit("info_ItemFrameLimit", 2, "&6You cant place item frame in this chunk. Max alowed is &e[amount]&6!"), 
    info_WolfCount("info_WolfCount", 3, "&cTo many wolfs following you, &7[amount] &cgot seated down"), 
    info_BlockLimit("info_BlockLimit", 4, "&cTo many [type] blocks in one chunk, &7You can only place &e[amount] &7of them"), 
    info_cleanup("info_cleanup", 5, "&7Auto cleaned entities: &e[amount]");
    
    private String text;
    
    private MFMLC(final String name, final int ordinal, final String text) {
        this.text = text;
    }
    
    public String getText() {
        return this.text;
    }
    
    public String getPt() {
        return this.name().replace("_", ".");
    }
}
