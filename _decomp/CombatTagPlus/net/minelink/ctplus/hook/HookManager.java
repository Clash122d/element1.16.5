// 
// Decompiled by Procyon v0.6.0
// 

package net.minelink.ctplus.hook;

import java.util.Iterator;
import org.bukkit.Location;
import java.util.Collections;
import java.util.ArrayList;
import net.minelink.ctplus.CombatTagPlus;
import net.minelink.ctplus.BlockPosition;
import net.minelink.ctplus.util.LruCache;
import java.util.List;

public final class HookManager
{
    private final List<Hook> hooks;
    private final LruCache<BlockPosition, PvpBlock> pvpBlocks;
    private final CombatTagPlus plugin;
    
    public HookManager(final CombatTagPlus plugin) {
        this.hooks = new ArrayList<Hook>();
        this.pvpBlocks = new LruCache<BlockPosition, PvpBlock>(100000);
        this.plugin = plugin;
    }
    
    public boolean addHook(final Hook hook) {
        return this.hooks.add(hook);
    }
    
    public boolean removeHook(final Hook hook) {
        return this.hooks.remove(hook);
    }
    
    public List<Hook> getHooks() {
        return Collections.unmodifiableList((List<? extends Hook>)this.hooks);
    }
    
    public boolean isPvpEnabledAt(final Location location) {
        final long currentTime = System.currentTimeMillis();
        final BlockPosition position = new BlockPosition(location);
        PvpBlock pvpBlock;
        synchronized (this.pvpBlocks) {
            pvpBlock = this.pvpBlocks.get(position);
            if (pvpBlock != null && pvpBlock.expiry > currentTime) {
                return pvpBlock.enabled;
            }
            pvpBlock = new PvpBlock(currentTime + 60000L);
            this.pvpBlocks.put(position, pvpBlock);
        }
        for (final Hook hook : this.hooks) {
            if (!hook.isPvpEnabledAt(location)) {
                pvpBlock.enabled = false;
                break;
            }
        }
        return pvpBlock.enabled;
    }
    
    private static class PvpBlock
    {
        private final long expiry;
        private boolean enabled;
        
        PvpBlock(final long expiry) {
            this.enabled = true;
            this.expiry = expiry;
        }
    }
}
