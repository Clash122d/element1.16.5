// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.secondhotbar;

import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadableNBT;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadWriteNBT;
import com.projectkorra.projectkorra.GeneralMethods;
import java.util.List;
import net.kyori.adventure.audience.Audience;
import com.projectkorra.projectkorra.event.SecondHotbarSwapEvent;
import com.projectkorra.projectkorra.config.GeneralConfig;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Entity;
import ru.elementcraft.commons.__libraries__.nbtapi.NBT;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import org.bukkit.Bukkit;
import com.projectkorra.projectkorra.ProjectKorra;
import lombok.Generated;
import java.util.logging.Logger;

public class SecondHotbarService
{
    @Generated
    private static final Logger log;
    private final String SAVED_HOTBAR_KEY = "saved_hotbar";
    private final String HOTBAR_STATE_KEY = "hotbar_state";
    private final ProjectKorra projectKorra;
    
    public SecondHotbarService(final ProjectKorra projectKorra) {
        this.projectKorra = projectKorra;
        Bukkit.getPluginManager().registerEvents((Listener)new SecondHotbarListener(this), (Plugin)projectKorra);
    }
    
    public HotbarState getHotbarState(final Player player) {
        final HotbarState state = (HotbarState)NBT.getPersistentData((Entity)player, nbt -> nbt.getEnum("hotbar_state", (Class)HotbarState.class));
        return (state != null) ? state : HotbarState.FIRST;
    }
    
    public ItemStack[] getSavedHotbarItems(final Player player) {
        final ItemStack[] savedHotbar = (ItemStack[])NBT.getPersistentData((Entity)player, nbt -> nbt.getItemStackArray("saved_hotbar"));
        return (savedHotbar != null) ? savedHotbar : new ItemStack[9];
    }
    
    public void setSavedHotbarItems(final Player player, final ItemStack[] items) {
        NBT.modifyPersistentData((Entity)player, nbt -> nbt.setItemStackArray("saved_hotbar", items));
    }
    
    public void swap(final Player player) {
        final boolean isEnabled = GeneralConfig.getInstance().isSecondHotbarSystemIsEnabled();
        if (!isEnabled) {
            return;
        }
        final ItemStack[] savedHotbar = this.getSavedHotbarItems(player);
        final SecondHotbarSwapEvent event = new SecondHotbarSwapEvent(player, savedHotbar);
        event.callEvent();
        if (event.isCancelled()) {
            return;
        }
        final ItemStack[] currentHotbar = new ItemStack[9];
        for (int i = 0; i < 9; ++i) {
            currentHotbar[i] = player.getInventory().getItem(i);
            player.getInventory().setItem(i, savedHotbar[i]);
        }
        this.setSavedHotbarItems(player, currentHotbar);
        final HotbarState hotbarNewState = this.getHotbarState(player).getAnother();
        NBT.modifyPersistentData((Entity)player, nbt -> nbt.setEnum("hotbar_state", (Enum)hotbarNewState));
        hotbarNewState.getActivateMessage().send((Audience)player);
        ProjectKorra.getSecondHotbarHudService().updateHud(player, hotbarNewState);
    }
    
    public void onDeath(final Player player, final List<ItemStack> itemsToKeep, final List<ItemStack> drops) {
        for (final ItemStack item : player.getInventory().getContents()) {
            if (GeneralMethods.isMagicItem(item)) {
                itemsToKeep.add(item);
                drops.remove(item);
            }
        }
        final ItemStack[] savedHotbar = this.getSavedHotbarItems(player);
        for (int index = 0; index < savedHotbar.length; ++index) {
            final ItemStack item2 = savedHotbar[index];
            if (!GeneralMethods.isMagicItem(item2)) {
                drops.add(item2);
                savedHotbar[index] = null;
            }
        }
        this.setSavedHotbarItems(player, savedHotbar);
    }
    
    static {
        log = Logger.getLogger(SecondHotbarService.class.getName());
    }
}
