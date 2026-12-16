// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.Core.OtherPlugins.Vault;

import org.bukkit.entity.Player;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.Bukkit;
import net.milkbowl.vault.chat.Chat;

public class VaultHook extends GenericVault
{
    private static VaultHook instance;
    public Chat chat;
    private boolean sentChatError;
    
    public void tryHookChat() {
        if (this.chat != null) {
            return;
        }
        try {
            final RegisteredServiceProvider registration = Bukkit.getServer().getServicesManager().getRegistration((Class)Chat.class);
            if (registration == null) {
                return;
            }
            this.chat = (Chat)registration.getProvider();
        }
        catch (final Exception ex) {
            if (this.sentChatError) {
                return;
            }
            GenericVaultManager.errorConsumer.accept("Failed to hook Vault Chat service. ItemsAdder was tested on Vault 1.7.3-b131. Error: " + ex.getMessage());
            this.sentChatError = true;
        }
    }
    
    public static VaultHook inst() {
        if (VaultHook.instance == null) {
            VaultHook.instance = new VaultHook();
        }
        return VaultHook.instance;
    }
    
    @Override
    public void setPlayerPrefix(final Player player, final String s) {
        if (this.chat == null) {
            return;
        }
        this.chat.setPlayerPrefix(player, s);
    }
    
    @Override
    public void setPlayerSuffix(final Player player, final String s) {
        if (this.chat == null) {
            return;
        }
        this.chat.setPlayerSuffix(player, s);
    }
    
    @Override
    public String getPlayerPrefix(final Player player) {
        if (this.chat == null) {
            return "";
        }
        return this.chat.getPlayerPrefix(player);
    }
    
    @Override
    public String getPlayerSuffix(final Player player) {
        if (this.chat == null) {
            return "";
        }
        return this.chat.getPlayerSuffix(player);
    }
}
