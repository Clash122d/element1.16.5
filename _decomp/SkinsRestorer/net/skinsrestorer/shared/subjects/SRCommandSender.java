// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.subjects;

import net.skinsrestorer.shared.subjects.permissions.PermissionRegistry;
import net.skinsrestorer.shared.subjects.permissions.Permission;
import net.skinsrestorer.shadow.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import net.skinsrestorer.shared.subjects.messages.Message;
import net.skinsrestorer.shared.utils.ComponentString;

public interface SRCommandSender extends SRForeign
{
    void sendMessage(final ComponentString messageJson);
    
    void sendMessage(final Message key, final TagResolver... resolvers);
    
    boolean hasPermission(final Permission permission);
    
    default boolean hasPermission(final PermissionRegistry registry) {
        return this.hasPermission(registry.getPermission());
    }
}
