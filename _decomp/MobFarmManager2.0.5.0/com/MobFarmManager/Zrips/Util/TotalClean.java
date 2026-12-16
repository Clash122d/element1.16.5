// 
// Decompiled by Procyon v0.6.0
// 

package com.MobFarmManager.Zrips.Util;

import net.Zrips.CMILib.Messages.CMIMessages;
import org.bukkit.Chunk;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import com.MobFarmManager.Zrips.MFM;
import java.util.NoSuchElementException;
import java.util.Arrays;
import java.util.List;
import java.util.Collection;
import org.bukkit.World;
import java.util.ArrayList;
import org.bukkit.Bukkit;

public class TotalClean
{
    int chunksChecked;
    
    public TotalClean() {
        this.chunksChecked = 0;
    }
    
    public void start() {
        this.chunksChecked = 0;
        this.worldCycle(new ArrayList<World>(Bukkit.getWorlds()));
    }
    
    private void worldCycle(final List<World> list) {
        final Chunk chunk = Bukkit.getWorlds().get(0).getChunkAt(-54, -55);
        final ArrayList list2 = new ArrayList();
        try {
            if (chunk.getEntities().length > 0) {
                list2.addAll(Arrays.asList(chunk.getEntities()));
            }
        }
        catch (final NoSuchElementException ex) {
            return;
        }
        MFM.getInstance().getChunkManager().CheckChunk(list2, null, null, null, false, null);
    }
    
    private void checkWorld(final World world) {
        Chunk[] loadedChunks;
        for (int length = (loadedChunks = world.getLoadedChunks()).length, i = 0; i < length; ++i) {
            final Chunk chunk = loadedChunks[i];
            final ArrayList list = new ArrayList();
            try {
                if (chunk.getEntities().length > 0) {
                    list.addAll(Arrays.asList(chunk.getEntities()));
                }
            }
            catch (final NoSuchElementException ex) {
                return;
            }
            final Feedback checkChunk = MFM.getInstance().getChunkManager().CheckChunk(list, null, null, null, false, null);
            ++this.chunksChecked;
            if (checkChunk.getTotalRemoved() > 0) {
                CMIMessages.consoleMessage("MFM Total remove: " + checkChunk.getTotalRemoved());
            }
        }
        this.chunksChecked = 0;
    }
}
