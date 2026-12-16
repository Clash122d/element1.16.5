// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command;

import com.sk89q.worldedit.command.util.CommandPermissions;
import com.sk89q.worldedit.command.util.Logging;
import org.enginehub.piston.annotation.Command;
import com.sk89q.worldedit.WorldEditException;
import java.util.stream.Stream;
import java.util.Optional;
import java.net.URI;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.LocalConfiguration;
import java.io.IOException;
import com.sk89q.worldedit.world.snapshot.experimental.SnapshotRestore;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.world.snapshot.experimental.Snapshot;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import org.enginehub.piston.annotation.param.Switch;
import org.enginehub.piston.annotation.param.Arg;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.command.util.CommandPermissionsConditionGenerator;
import org.enginehub.piston.annotation.CommandContainer;

@CommandContainer(superTypes = { CommandPermissionsConditionGenerator.Registration.class })
public class SnapshotUtilCommands
{
    private final WorldEdit we;
    private final LegacySnapshotUtilCommands legacy;
    
    public SnapshotUtilCommands(final WorldEdit we) {
        this.we = we;
        this.legacy = new LegacySnapshotUtilCommands(we);
    }
    
    @Command(name = "restore", aliases = { "/restore" }, desc = "Restore the selection from a snapshot")
    @Logging(Logging.LogMode.REGION)
    @CommandPermissions({ "worldedit.snapshots.restore" })
    public void restore(final Actor actor, final World world, final LocalSession session, final EditSession editSession, @Arg(name = "snapshot", desc = "The snapshot to restore", def = { "" }) final String snapshotName, @Switch(name = 'b', desc = "If biomes should be restored. If restoring from pre-1.15 to 1.15+, biomes may not be exactly the same due to 3D biomes.") final boolean restoreBiomes, @Switch(name = 'e', desc = "If entities should be restored. Will cause issues with duplicate entities if all original entities were not removed.") final boolean restoreEntities) throws WorldEditException, IOException {
        final LocalConfiguration config = this.we.getConfiguration();
        SnapshotCommands.checkSnapshotsConfigured(config);
        if (config.snapshotRepo != null) {
            this.legacy.restore(actor, world, session, editSession, snapshotName, restoreBiomes, restoreEntities);
            return;
        }
        final Region region = session.getSelection(world);
        Snapshot snapshot;
        if (snapshotName != null) {
            final URI uri = SnapshotCommands.resolveSnapshotName(config, snapshotName);
            final Optional<Snapshot> snapOpt = config.snapshotDatabase.getSnapshot(uri);
            if (!snapOpt.isPresent()) {
                actor.print(Caption.of("worldedit.restore.not-available", new Object[0]));
                return;
            }
            snapshot = snapOpt.get();
        }
        else {
            snapshot = session.getSnapshotExperimental();
        }
        if (snapshot == null) {
            try (final Stream<Snapshot> snapshotStream = config.snapshotDatabase.getSnapshotsNewestFirst(world.getName())) {
                snapshot = snapshotStream.findFirst().orElse(null);
            }
            if (snapshot == null) {
                actor.print(Caption.of("worldedit.restore.none-for-specific-world", TextComponent.of(world.getName())));
                return;
            }
        }
        actor.print(Caption.of("worldedit.restore.loaded", TextComponent.of(snapshot.getInfo().getDisplayName())));
        try {
            final SnapshotRestore restore = new SnapshotRestore(snapshot, editSession, region, restoreBiomes, restoreEntities);
            restore.restore();
            if (restore.hadTotalFailure()) {
                final String error = restore.getLastErrorMessage();
                if (!restore.getMissingChunks().isEmpty()) {
                    actor.print(Caption.of("worldedit.restore.chunk-not-present", new Object[0]));
                }
                else if (error != null) {
                    actor.print(Caption.of("worldedit.restore.block-place-failed", new Object[0]));
                    actor.print(Caption.of("worldedit.restore.block-place-error", TextComponent.of(error)));
                }
                else {
                    actor.print(Caption.of("worldedit.restore.chunk-load-failed", new Object[0]));
                }
            }
            else {
                actor.print(Caption.of("worldedit.restore.restored", TextComponent.of(restore.getMissingChunks().size()), TextComponent.of(restore.getErrorChunks().size())));
            }
        }
        finally {
            try {
                snapshot.close();
            }
            catch (final IOException ex) {}
        }
    }
}
