// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.block.custom;

import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.java.PluginClassLoader;
import org.bukkit.plugin.Plugin;
import org.bukkit.Location;
import org.bukkit.event.block.BlockPistonExtendEvent;
import org.bukkit.block.PistonMoveReaction;
import org.bukkit.event.entity.EntityChangeBlockEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import java.util.List;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.block.BlockBreakEvent;
import org.jetbrains.annotations.Nullable;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.by1337.blib.block.custom.data.CustomBlockData;
import org.bukkit.World;
import org.bukkit.block.data.BlockData;
import org.by1337.blib.util.SpacedNameKey;

public abstract class CustomBlock
{
    public abstract SpacedNameKey getId();
    
    public abstract BlockData createBlockData();
    
    @NotNull
    public abstract CustomBlockData doPlace(final World p0, final int p1, final int p2, final int p3);
    
    public abstract Status canBreak(final Player p0, final CustomBlockData p1);
    
    public abstract OperationStatus<CustomBlockData> onPlace(final BlockPlaceEvent p0);
    
    public abstract OperationStatus<CustomBlockData> place(final World p0, final int p1, final int p2, final int p3, @Nullable final Player p4);
    
    public abstract void remove(final CustomBlockData p0);
    
    public abstract Status onBreak(final BlockBreakEvent p0, final CustomBlockData p1);
    
    public abstract ItemStack getItem();
    
    protected ItemStack addNBT(final ItemStack itemStack) {
        itemStack.editMeta(m -> m.getPersistentDataContainer().set(new NamespacedKey(this.getPlugin(), this.getId().getSpace().getName() + "_" + this.getId().getName().getName()), PersistentDataType.BYTE, (Object)1));
        return itemStack;
    }
    
    public boolean isIt(@Nullable final ItemStack itemStack) {
        return itemStack != null && itemStack.hasItemMeta() && itemStack.getItemMeta().getPersistentDataContainer().has(new NamespacedKey(this.getPlugin(), this.getId().getSpace().getName() + "_" + this.getId().getName().getName()), PersistentDataType.BYTE);
    }
    
    public abstract List<ItemStack> getDrop(final CustomBlockData p0);
    
    public abstract void onClick(final PlayerInteractEvent p0, final CustomBlockData p1);
    
    public abstract Status explode(final CustomBlockData p0);
    
    public abstract Status onChange(final EntityChangeBlockEvent p0, final CustomBlockData p1);
    
    public abstract PistonMoveReaction getPistonMoveReaction();
    
    public abstract void onMove(final BlockPistonExtendEvent p0, final Location p1);
    
    private Plugin getPlugin() {
        final ClassLoader classLoader = this.getClass().getClassLoader();
        if (classLoader instanceof final PluginClassLoader pluginClassLoader) {
            return (Plugin)pluginClassLoader.getPlugin();
        }
        throw new IllegalStateException("Failed to get plugin!");
    }
    
    public static class OperationStatus<T>
    {
        public static OperationStatus<?> DENY;
        private final Status status;
        @Nullable
        private final T result;
        
        public OperationStatus(final Status status, @Nullable final T result) {
            this.status = status;
            this.result = result;
        }
        
        public Status getStatus() {
            return this.status;
        }
        
        public T getResult() {
            return this.result;
        }
        
        public static <T> OperationStatus<T> deny() {
            return (OperationStatus<T>)OperationStatus.DENY;
        }
        
        static {
            OperationStatus.DENY = new OperationStatus<Object>(Status.DENY, null);
        }
    }
    
    public enum Status
    {
        ALLOW(true), 
        DENY(false), 
        DONE(true), 
        CANCELED(false);
        
        private final boolean done;
        
        private Status(final boolean done) {
            this.done = done;
        }
        
        public boolean isDone() {
            return this.done;
        }
        
        public boolean isAllowed() {
            return this.done;
        }
        
        public boolean isCanceled() {
            return !this.done;
        }
        
        public boolean isDeny() {
            return !this.done;
        }
    }
}
