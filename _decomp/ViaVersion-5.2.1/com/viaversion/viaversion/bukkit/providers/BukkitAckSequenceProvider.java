// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.bukkit.providers;

import org.bukkit.plugin.Plugin;
import com.viaversion.viaversion.bukkit.tasks.v1_18_2to1_19.AckSequenceTask;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.protocols.v1_18_2to1_19.storage.SequenceStorage;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.ViaVersionPlugin;
import com.viaversion.viaversion.protocols.v1_18_2to1_19.provider.AckSequenceProvider;

public final class BukkitAckSequenceProvider extends AckSequenceProvider
{
    private final ViaVersionPlugin plugin;
    
    public BukkitAckSequenceProvider(final ViaVersionPlugin plugin) {
        this.plugin = plugin;
    }
    
    @Override
    public void handleSequence(final UserConnection connection, final int sequence) {
        final SequenceStorage sequenceStorage = connection.get(SequenceStorage.class);
        final int previousSequence = sequenceStorage.setSequenceId(sequence);
        if (previousSequence == -1) {
            final ProtocolVersion serverProtocolVersion = connection.getProtocolInfo().serverProtocolVersion();
            final long delay = (serverProtocolVersion.newerThan(ProtocolVersion.v1_8) && serverProtocolVersion.olderThan(ProtocolVersion.v1_14)) ? 2L : 1L;
            if (this.plugin.isEnabled()) {
                this.plugin.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)this.plugin, (Runnable)new AckSequenceTask(connection, sequenceStorage), delay);
            }
        }
    }
}
