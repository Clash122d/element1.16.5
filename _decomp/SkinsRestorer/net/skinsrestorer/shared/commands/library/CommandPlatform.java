// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.commands.library;

import net.skinsrestorer.shared.subjects.SRCommandSender;
import net.skinsrestorer.shared.subjects.SRPlayer;
import java.util.Collection;

public interface CommandPlatform<T>
{
    void registerCommand(final SRRegisterPayload<T> payload);
    
    void runAsync(final Runnable runnable);
    
    Collection<SRPlayer> getOnlinePlayers();
    
    SRCommandSender convertPlatformSender(final T sender);
    
    Class<T> getPlatformSenderClass();
    
    default SRCommandSender detectAndConvertSender(final Object sender) {
        if (sender instanceof SRCommandSender) {
            final SRCommandSender commandSender = (SRCommandSender)sender;
            return commandSender;
        }
        return this.convertPlatformSender(this.getPlatformSenderClass().cast(sender));
    }
}
