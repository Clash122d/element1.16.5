// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.comprador.event;

import lombok.Generated;
import org.jetbrains.annotations.NotNull;
import ru.cwcode.tkach.comprador.data.Category;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class SellItemEvent extends Event
{
    private static final HandlerList handlers;
    Player player;
    Material material;
    Category category;
    int amount;
    double finalPrice;
    
    public static HandlerList getHandlerList() {
        return SellItemEvent.handlers;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return SellItemEvent.handlers;
    }
    
    @Generated
    public Player getPlayer() {
        return this.player;
    }
    
    @Generated
    public Material getMaterial() {
        return this.material;
    }
    
    @Generated
    public Category getCategory() {
        return this.category;
    }
    
    @Generated
    public int getAmount() {
        return this.amount;
    }
    
    @Generated
    public double getFinalPrice() {
        return this.finalPrice;
    }
    
    @Generated
    public SellItemEvent(final Player player, final Material material, final Category category, final int amount, final double finalPrice) {
        this.player = player;
        this.material = material;
        this.category = category;
        this.amount = amount;
        this.finalPrice = finalPrice;
    }
    
    @Generated
    public void setFinalPrice(final double finalPrice) {
        this.finalPrice = finalPrice;
    }
    
    static {
        handlers = new HandlerList();
    }
}
