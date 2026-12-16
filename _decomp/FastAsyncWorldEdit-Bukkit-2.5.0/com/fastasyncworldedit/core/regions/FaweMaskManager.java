// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.regions;

import com.fastasyncworldedit.core.configuration.Settings;
import com.sk89q.worldedit.entity.Player;
import java.util.Locale;

public abstract class FaweMaskManager
{
    private final String key;
    
    public FaweMaskManager(final String plugin) {
        this.key = plugin.toLowerCase(Locale.ROOT);
    }
    
    public String getKey() {
        return this.key;
    }
    
    @Override
    public String toString() {
        return this.key;
    }
    
    public abstract FaweMask getMask(final Player player, final MaskType type, final boolean isWhitelist);
    
    public boolean isExclusive() {
        return Settings.settings().REGION_RESTRICTIONS_OPTIONS.EXCLUSIVE_MANAGERS.contains(this.key);
    }
    
    public enum MaskType
    {
        OWNER, 
        MEMBER;
        
        public static MaskType getDefaultMaskType() {
            try {
                return valueOf(Settings.settings().REGION_RESTRICTIONS_OPTIONS.MODE.toUpperCase(Locale.ROOT));
            }
            catch (final Exception ignored) {
                return MaskType.MEMBER;
            }
        }
    }
}
