// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.signs;

public enum Signs
{
    ANVIL((EssentialsSign)new SignAnvil()), 
    BALANCE((EssentialsSign)new SignBalance()), 
    BUY((EssentialsSign)new SignBuy()), 
    CARTOGRAPHY((EssentialsSign)new SignCartography()), 
    DISPOSAL((EssentialsSign)new SignDisposal()), 
    ENCHANT((EssentialsSign)new SignEnchant()), 
    FREE((EssentialsSign)new SignFree()), 
    GAMEMODE((EssentialsSign)new SignGameMode()), 
    GRINDSTONE((EssentialsSign)new SignGrindstone()), 
    HEAL((EssentialsSign)new SignHeal()), 
    INFO((EssentialsSign)new SignInfo()), 
    KIT((EssentialsSign)new SignKit()), 
    LOOM((EssentialsSign)new SignLoom()), 
    MAIL((EssentialsSign)new SignMail()), 
    PROTECTION((EssentialsSign)new SignProtection()), 
    REPAIR((EssentialsSign)new SignRepair()), 
    SELL((EssentialsSign)new SignSell()), 
    SMITHING((EssentialsSign)new SignSmithing()), 
    SPAWNMOB((EssentialsSign)new SignSpawnmob()), 
    TIME((EssentialsSign)new SignTime()), 
    TRADE((EssentialsSign)new SignTrade()), 
    WARP((EssentialsSign)new SignWarp()), 
    WEATHER((EssentialsSign)new SignWeather()), 
    WORKBENCH((EssentialsSign)new SignWorkbench()), 
    RANDOMTELEPORT((EssentialsSign)new SignRandomTeleport());
    
    private final EssentialsSign sign;
    
    private Signs(final EssentialsSign sign) {
        this.sign = sign;
    }
    
    public EssentialsSign getSign() {
        return this.sign;
    }
}
