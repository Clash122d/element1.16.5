// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.velocity.command;

import com.velocitypowered.api.proxy.Player;
import java.util.UUID;
import net.kyori.adventure.text.Component;
import com.viaversion.viaversion.VelocityPlugin;
import com.velocitypowered.api.command.CommandSource;
import com.viaversion.viaversion.api.command.ViaCommandSender;

record VelocityCommandSender(CommandSource source) implements ViaCommandSender {
    @Override
    public boolean hasPermission(final String permission) {
        return this.source.hasPermission(permission);
    }
    
    @Override
    public void sendMessage(final String msg) {
        this.source.sendMessage((Component)VelocityPlugin.COMPONENT_SERIALIZER.deserialize(msg));
    }
    
    @Override
    public UUID getUUID() {
        final CommandSource source = this.source;
        if (source instanceof final Player player) {
            return player.getUniqueId();
        }
        return new UUID(0L, 0L);
    }
    
    @Override
    public String getName() {
        final CommandSource source = this.source;
        if (source instanceof final Player player) {
            return player.getUsername();
        }
        return "?";
    }
}
