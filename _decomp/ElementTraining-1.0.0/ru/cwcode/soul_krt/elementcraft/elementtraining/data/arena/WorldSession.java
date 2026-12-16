// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementtraining.data.arena;

import lombok.Generated;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Collection;
import ru.cwcode.cwutils.collections.CollectionUtils;
import ru.cwcode.soul_krt.elementcraft.elementtraining.data.level.Level;
import org.bukkit.entity.Player;
import java.util.Optional;
import java.util.Map;
import com.sk89q.worldedit.extent.clipboard.Clipboard;
import org.bukkit.World;

public class WorldSession
{
    private final World world;
    private final Clipboard clipboard;
    private final Map<Integer, ArenaSession> sessions;
    
    public Optional<ArenaSession> getSession(final int id) {
        return Optional.ofNullable(this.sessions.get(id));
    }
    
    public synchronized ArenaSession createSession(final Player player, final Level level) {
        final int sessionId = CollectionUtils.getFirstAvailableID((Collection)this.sessions.keySet(), 1);
        final ArenaSession arenaSession = new ArenaSession(sessionId, this, level, player);
        this.sessions.put(sessionId, arenaSession);
        return arenaSession;
    }
    
    public void removeSession(final int id) {
        final ArenaSession arenaSession = this.sessions.remove(id);
        if (arenaSession == null) {
            return;
        }
        arenaSession.clear();
    }
    
    @Generated
    public WorldSession(final World world, final Clipboard clipboard) {
        this.sessions = new ConcurrentHashMap<Integer, ArenaSession>();
        this.world = world;
        this.clipboard = clipboard;
    }
    
    @Generated
    public World getWorld() {
        return this.world;
    }
    
    @Generated
    public Clipboard getClipboard() {
        return this.clipboard;
    }
}
