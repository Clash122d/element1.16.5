// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.internal;

import java.util.Arrays;
import org.bukkit.Material;
import java.util.stream.Stream;
import com.janboerman.invsee.spigot.api.logging.LogOptions;
import java.util.Collections;
import com.janboerman.invsee.spigot.api.logging.LogTarget;
import com.janboerman.invsee.spigot.api.logging.LogGranularity;
import com.janboerman.invsee.spigot.api.template.Mirror;
import com.janboerman.invsee.spigot.api.Title;
import org.bukkit.plugin.Plugin;
import com.janboerman.invsee.spigot.api.placeholder.PlaceholderPalette;
import com.janboerman.invsee.spigot.api.EnderSpectatorInventoryView;
import com.janboerman.invsee.spigot.api.EnderSpectatorInventory;
import com.janboerman.invsee.spigot.api.template.EnderChestSlot;
import com.janboerman.invsee.spigot.api.MainSpectatorInventoryView;
import com.janboerman.invsee.spigot.api.response.OpenResponse;
import org.bukkit.entity.Player;
import com.janboerman.invsee.spigot.api.response.SaveResponse;
import com.janboerman.invsee.spigot.api.response.SpectateResponse;
import java.util.concurrent.CompletableFuture;
import java.util.UUID;
import com.janboerman.invsee.spigot.api.MainSpectatorInventory;
import com.janboerman.invsee.spigot.api.template.PlayerInventorySlot;
import com.janboerman.invsee.spigot.api.CreationOptions;
import org.bukkit.entity.HumanEntity;

public interface InvseePlatform
{
    MainSpectatorInventory spectateInventory(final HumanEntity target, final CreationOptions<PlayerInventorySlot> options);
    
    CompletableFuture<SpectateResponse<MainSpectatorInventory>> createOfflineInventory(final UUID playerId, final String playerName, final CreationOptions<PlayerInventorySlot> options);
    
    CompletableFuture<SaveResponse> saveInventory(final MainSpectatorInventory inventory);
    
    OpenResponse<MainSpectatorInventoryView> openMainSpectatorInventory(final Player spectator, final MainSpectatorInventory spectatorInventory, final CreationOptions<PlayerInventorySlot> options);
    
    EnderSpectatorInventory spectateEnderChest(final HumanEntity target, final CreationOptions<EnderChestSlot> options);
    
    CompletableFuture<SpectateResponse<EnderSpectatorInventory>> createOfflineEnderChest(final UUID playerId, final String playerName, final CreationOptions<EnderChestSlot> options);
    
    CompletableFuture<SaveResponse> saveEnderChest(final EnderSpectatorInventory enderChest);
    
    OpenResponse<EnderSpectatorInventoryView> openEnderSpectatorInventory(final Player spectator, final EnderSpectatorInventory spectatorInventory, final CreationOptions<EnderChestSlot> options);
    
    default PlaceholderPalette getPlaceholderPalette(final String name) {
        return PlaceholderPalette.empty();
    }
    
    default CreationOptions<PlayerInventorySlot> defaultInventoryCreationOptions(final Plugin plugin) {
        return CreationOptions.of(plugin, Title.defaultMainInventory(), true, Mirror.defaultPlayerInventory(), true, false, LogOptions.of(LogGranularity.LOG_ON_CLOSE, Collections.singleton(LogTarget.PLUGIN_LOG_FILE), LogOptions.defaultLogFormats()), PlaceholderPalette.empty());
    }
    
    default CreationOptions<EnderChestSlot> defaultEnderChestCreationOptions(final Plugin plugin) {
        return CreationOptions.of(plugin, Title.defaultEnderInventory(), true, Mirror.defaultEnderChest(), true, false, LogOptions.of(LogGranularity.LOG_ON_CLOSE, Collections.singleton(LogTarget.PLUGIN_LOG_FILE), LogOptions.defaultLogFormats()), PlaceholderPalette.empty());
    }
    
    default Stream<Material> materials() {
        return Arrays.stream(Material.values());
    }
}
