// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection;

import java.util.Iterator;
import java.util.Collections;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import java.util.Set;
import com.sk89q.worldguard.LocalPlayer;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Map;
import com.sk89q.worldguard.protection.flags.MapFlag;
import com.sk89q.worldguard.protection.flags.StateFlag;
import com.sk89q.worldguard.protection.flags.Flags;
import com.sk89q.worldguard.protection.flags.Flag;
import javax.annotation.Nullable;
import com.sk89q.worldguard.protection.association.RegionAssociable;

public class PermissiveRegionSet extends AbstractRegionSet
{
    private static final PermissiveRegionSet INSTANCE;
    
    private PermissiveRegionSet() {
    }
    
    @Override
    public boolean isVirtual() {
        return true;
    }
    
    @Nullable
    @Override
    public <V> V queryValue(@Nullable final RegionAssociable subject, final Flag<V> flag) {
        if (flag == Flags.BUILD) {
            return (V)StateFlag.State.DENY;
        }
        return flag.getDefault();
    }
    
    @Nullable
    @Override
    public <V, K> V queryMapValue(@Nullable final RegionAssociable subject, final MapFlag<K, V> flag, final K key) {
        return this.queryMapValue(subject, flag, key, null);
    }
    
    @Nullable
    @Override
    public <V, K> V queryMapValue(@Nullable final RegionAssociable subject, final MapFlag<K, V> flag, final K key, @Nullable final Flag<V> fallback) {
        final Map<K, V> defaultVal = (Map<K, V>)flag.getDefault();
        return (defaultVal != null) ? defaultVal.get(key) : ((fallback != null) ? fallback.getDefault() : null);
    }
    
    @Override
    public <V> Collection<V> queryAllValues(@Nullable final RegionAssociable subject, final Flag<V> flag) {
        if (flag == Flags.BUILD) {
            return (Collection<V>)ImmutableList.of((Object)StateFlag.State.DENY);
        }
        final V fallback = flag.getDefault();
        return (Collection<V>)((fallback != null) ? ImmutableList.of((Object)fallback) : ImmutableList.of());
    }
    
    @Override
    public boolean isOwnerOfAll(final LocalPlayer player) {
        return true;
    }
    
    @Override
    public boolean isMemberOfAll(final LocalPlayer player) {
        return true;
    }
    
    @Override
    public int size() {
        return 0;
    }
    
    @Override
    public Set<ProtectedRegion> getRegions() {
        return Collections.emptySet();
    }
    
    @Override
    public Iterator<ProtectedRegion> iterator() {
        return Collections.emptyIterator();
    }
    
    public static PermissiveRegionSet getInstance() {
        return PermissiveRegionSet.INSTANCE;
    }
    
    static {
        INSTANCE = new PermissiveRegionSet();
    }
}
