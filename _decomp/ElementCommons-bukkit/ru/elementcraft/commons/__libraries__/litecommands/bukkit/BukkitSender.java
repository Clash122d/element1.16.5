// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.bukkit;

import org.bukkit.command.CommandSender;
import ru.elementcraft.commons.__libraries__.litecommands.platform.LiteSender;

class BukkitSender implements LiteSender
{
    private final CommandSender handle;
    
    public BukkitSender(final CommandSender handle) {
        this.handle = handle;
    }
    
    @Override
    public boolean hasPermission(final String permission) {
        return this.handle.hasPermission(permission);
    }
    
    @Override
    public void sendMessage(final String message) {
        this.handle.sendMessage((String)StringHandler.DESERIALIZE_AMPERSAND.apply(message));
    }
    
    @Override
    public Object getHandle() {
        return this.handle;
    }
}
