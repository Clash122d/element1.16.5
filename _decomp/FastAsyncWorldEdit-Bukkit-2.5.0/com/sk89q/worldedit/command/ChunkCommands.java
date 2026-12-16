// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command;

import java.util.List;
import com.sk89q.worldedit.util.formatting.component.PaginationBox;
import com.sk89q.worldedit.command.util.Logging;
import java.util.Set;
import java.nio.file.Path;
import com.sk89q.worldedit.util.formatting.text.event.ClickEvent;
import com.sk89q.worldedit.util.formatting.text.format.TextColor;
import com.google.gson.JsonIOException;
import java.util.Collection;
import com.sk89q.worldedit.regions.CuboidRegion;
import java.util.ArrayList;
import com.sk89q.worldedit.internal.anvil.ChunkDeletionInfo;
import java.io.IOException;
import com.sk89q.worldedit.internal.anvil.ChunkDeleter;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import org.enginehub.piston.exception.StopExecutionException;
import java.time.ZonedDateTime;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.command.util.WorldEditAsyncCommandBuilder;
import org.enginehub.piston.annotation.param.ArgFlag;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.command.util.CommandPermissions;
import org.enginehub.piston.annotation.Command;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.world.storage.McRegionChunkStore;
import com.sk89q.worldedit.world.storage.LegacyChunkStore;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.math.BlockVector2;
import com.sk89q.worldedit.entity.Player;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.command.util.CommandPermissionsConditionGenerator;
import org.enginehub.piston.annotation.CommandContainer;

@CommandContainer(superTypes = { CommandPermissionsConditionGenerator.Registration.class })
public class ChunkCommands
{
    private final WorldEdit worldEdit;
    
    public ChunkCommands(final WorldEdit worldEdit) {
        Preconditions.checkNotNull((Object)worldEdit);
        this.worldEdit = worldEdit;
    }
    
    @Command(name = "chunkinfo", aliases = { "/chunkinfo" }, desc = "Get information about the chunk you're inside")
    @CommandPermissions({ "worldedit.chunkinfo" })
    public void chunkInfo(final Player player) {
        final Location pos = player.getBlockLocation();
        final int chunkX = (int)Math.floor(pos.getBlockX() / 16.0);
        final int chunkZ = (int)Math.floor(pos.getBlockZ() / 16.0);
        final BlockVector2 chunkPos = BlockVector2.at(chunkX, chunkZ);
        player.print(Caption.of("worldedit.chunkinfo.chunk", TextComponent.of(chunkX), TextComponent.of(chunkZ)));
        player.print(Caption.of("worldedit.chunkinfo.old-filename", TextComponent.of(LegacyChunkStore.getFilename(chunkPos))));
        player.print(Caption.of("worldedit.chunkinfo.mcregion-filename", TextComponent.of(McRegionChunkStore.getFilename(chunkPos))));
    }
    
    @Command(name = "listchunks", aliases = { "/listchunks" }, desc = "List chunks that your selection includes")
    @CommandPermissions({ "worldedit.listchunks" })
    public void listChunks(final Actor actor, final World world, final LocalSession session, @ArgFlag(name = 'p', desc = "Page number.", def = { "1" }) final int page) throws WorldEditException {
        final Region region = session.getSelection(world);
        WorldEditAsyncCommandBuilder.createAndSendMessage(actor, () -> new ChunkListPaginationBox(region).create(page), Caption.of("worldedit.listchunks.listfor", TextComponent.of(actor.getName())));
    }
    
    @Command(name = "delchunks", aliases = { "/delchunks" }, desc = "Delete chunks that your selection includes")
    @CommandPermissions({ "worldedit.delchunks" })
    @Logging(Logging.LogMode.REGION)
    public void deleteChunks(final Actor actor, final World world, final LocalSession session, @ArgFlag(name = 'o', desc = "Only delete chunks older than the specified time.") final ZonedDateTime beforeTime) throws WorldEditException {
        final Path worldDir = world.getStoragePath();
        if (worldDir == null) {
            throw new StopExecutionException(TextComponent.of("Couldn't find world folder for this world."));
        }
        final Path chunkPath = this.worldEdit.getWorkingDirectoryPath("delete_chunks.json");
        ChunkDeletionInfo currentInfo = null;
        if (Files.exists(chunkPath, new LinkOption[0])) {
            try {
                currentInfo = ChunkDeleter.readInfo(chunkPath);
            }
            catch (final IOException e) {
                throw new StopExecutionException(TextComponent.of("Error reading existing chunk file."));
            }
        }
        if (currentInfo == null) {
            currentInfo = new ChunkDeletionInfo();
            currentInfo.batches = new ArrayList<ChunkDeletionInfo.ChunkBatch>();
        }
        final ChunkDeletionInfo.ChunkBatch newBatch = new ChunkDeletionInfo.ChunkBatch();
        newBatch.worldPath = worldDir.toAbsolutePath().normalize().toString();
        newBatch.backup = true;
        final Region selection = session.getSelection(world);
        if (selection instanceof CuboidRegion) {
            newBatch.minChunk = selection.getMinimumPoint().shr(4).toBlockVector2();
            newBatch.maxChunk = selection.getMaximumPoint().shr(4).toBlockVector2();
        }
        else {
            final Set<BlockVector2> chunks = selection.getChunks();
            newBatch.chunks = new ArrayList<BlockVector2>(chunks);
        }
        if (beforeTime != null) {
            newBatch.deletionPredicates = new ArrayList<ChunkDeletionInfo.DeletionPredicate>();
            final ChunkDeletionInfo.DeletionPredicate timePred = new ChunkDeletionInfo.DeletionPredicate();
            timePred.property = "modification";
            timePred.comparison = "<";
            timePred.value = String.valueOf((int)beforeTime.toOffsetDateTime().toEpochSecond());
            newBatch.deletionPredicates.add(timePred);
        }
        currentInfo.batches.add(newBatch);
        try {
            ChunkDeleter.writeInfo(currentInfo, chunkPath);
        }
        catch (final IOException | JsonIOException e2) {
            throw new StopExecutionException(TextComponent.of("Failed to write chunk list: " + e2.getMessage()));
        }
        actor.print(TextComponent.of(String.format("%d chunk(s) have been marked for deletion the next time the server starts.", newBatch.getChunkCount())));
        if (currentInfo.batches.size() > 1) {
            actor.printDebug(TextComponent.of(String.format("%d chunks total marked for deletion. (May have overlaps).", currentInfo.batches.stream().mapToInt(ChunkDeletionInfo.ChunkBatch::getChunkCount).sum())));
        }
        actor.print(TextComponent.of("You can mark more chunks for deletion, or to stop now, run: ", TextColor.LIGHT_PURPLE).append(TextComponent.of("/stop", TextColor.AQUA).clickEvent(ClickEvent.of(ClickEvent.Action.SUGGEST_COMMAND, "/stop"))));
    }
    
    private static class ChunkListPaginationBox extends PaginationBox
    {
        private final List<BlockVector2> chunks;
        
        ChunkListPaginationBox(final Region region) {
            super("Selected Chunks", "/listchunks -p %page%");
            this.chunks = new ArrayList<BlockVector2>(region.getChunks());
        }
        
        @Override
        public Component getComponent(final int number) {
            return TextComponent.of(this.chunks.get(number).toString());
        }
        
        @Override
        public int getComponentsSize() {
            return this.chunks.size();
        }
    }
}
