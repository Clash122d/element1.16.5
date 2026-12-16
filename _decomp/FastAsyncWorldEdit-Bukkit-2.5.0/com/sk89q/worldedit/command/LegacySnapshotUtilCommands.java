// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.world.storage.ChunkStore;
import java.io.File;
import com.sk89q.worldedit.world.snapshot.Snapshot;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.LocalConfiguration;
import com.sk89q.worldedit.world.snapshot.SnapshotRestore;
import com.sk89q.worldedit.world.DataException;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.world.storage.MissingWorldException;
import java.io.IOException;
import com.sk89q.worldedit.world.snapshot.InvalidSnapshotException;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.WorldEdit;

class LegacySnapshotUtilCommands
{
    private final WorldEdit we;
    
    LegacySnapshotUtilCommands(final WorldEdit we) {
        this.we = we;
    }
    
    void restore(final Actor actor, final World world, final LocalSession session, final EditSession editSession, final String snapshotName, final boolean restoreBiomes, final boolean restoreEntities) throws WorldEditException {
        final LocalConfiguration config = this.we.getConfiguration();
        final Region region = session.getSelection(world);
        Snapshot snapshot = null;
        Label_0060: {
            if (snapshotName != null) {
                try {
                    snapshot = config.snapshotRepo.getSnapshot(snapshotName);
                    break Label_0060;
                }
                catch (final InvalidSnapshotException e) {
                    actor.print(Caption.of("worldedit.restore.not-available", new Object[0]));
                    return;
                }
            }
            snapshot = session.getSnapshot();
        }
        if (snapshot == null) {
            try {
                snapshot = config.snapshotRepo.getDefaultSnapshot(world.getName());
                if (snapshot == null) {
                    actor.print(Caption.of("worldedit.restore.none-found-console", new Object[0]));
                    final File dir = config.snapshotRepo.getDirectory();
                    try {
                        WorldEdit.logger.info("WorldEdit found no snapshots: looked in: " + dir.getCanonicalPath());
                    }
                    catch (final IOException e2) {
                        WorldEdit.logger.info("WorldEdit found no snapshots: looked in (NON-RESOLVABLE PATH - does it exist?): " + dir.getPath());
                    }
                    return;
                }
            }
            catch (final MissingWorldException ex) {
                actor.print(Caption.of("worldedit.restore.none-for-world", new Object[0]));
                return;
            }
        }
        ChunkStore chunkStore;
        try {
            chunkStore = snapshot.getChunkStore();
            actor.print(Caption.of("worldedit.restore.loaded", TextComponent.of(snapshot.getName())));
        }
        catch (final DataException | IOException e3) {
            actor.print(Caption.of("worldedit.restore.failed", TextComponent.of(e3.getMessage())));
            return;
        }
        try {
            final SnapshotRestore restore = new SnapshotRestore(chunkStore, editSession, region, restoreBiomes, restoreEntities);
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
                chunkStore.close();
            }
            catch (final IOException ex2) {}
        }
    }
}
