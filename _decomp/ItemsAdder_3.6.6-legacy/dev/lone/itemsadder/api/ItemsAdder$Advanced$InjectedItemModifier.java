// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.api;

import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.Nullable;

public class ItemsAdder$Advanced$InjectedItemModifier
{
    public final String owner;
    @Nullable
    public final String item;
    public final ItemsAdder$Advanced$ModifierHandler handler;
    
    public ItemsAdder$Advanced$InjectedItemModifier(final String owner, @Nullable final String item, final ItemsAdder$Advanced$ModifierHandler handler) {
        this.owner = owner;
        this.item = item;
        this.handler = handler;
    }
    
    public void call(final String s, final ItemStack itemStack) {
        this.handler.call(s, itemStack);
    }
}
