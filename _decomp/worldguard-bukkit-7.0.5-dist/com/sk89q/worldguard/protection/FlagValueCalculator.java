// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection;

import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import com.sk89q.worldguard.domains.Association;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashSet;
import java.util.HashMap;
import com.sk89q.worldguard.protection.flags.MapFlag;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import com.sk89q.worldguard.protection.flags.RegionGroup;
import com.sk89q.worldguard.protection.flags.StateFlag;
import com.sk89q.worldguard.protection.flags.Flag;
import com.sk89q.worldguard.protection.flags.Flags;
import com.google.common.collect.Sets;
import com.sk89q.worldguard.protection.association.RegionAssociable;
import com.google.common.collect.Iterables;
import java.util.Collections;
import com.google.common.base.Preconditions;
import java.util.List;
import javax.annotation.Nullable;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;

public class FlagValueCalculator
{
    @Nullable
    private final ProtectedRegion globalRegion;
    private final Iterable<ProtectedRegion> applicable;
    
    public FlagValueCalculator(final List<ProtectedRegion> regions, @Nullable final ProtectedRegion globalRegion) {
        Preconditions.checkNotNull((Object)regions);
        this.globalRegion = globalRegion;
        this.applicable = ((globalRegion == null) ? regions : Iterables.concat((Iterable)regions, (Iterable)Collections.singletonList(globalRegion)));
    }
    
    private Iterable<ProtectedRegion> getApplicable() {
        return this.applicable;
    }
    
    public Result getMembership(final RegionAssociable subject) {
        Preconditions.checkNotNull((Object)subject);
        int minimumPriority = Integer.MIN_VALUE;
        Result result = Result.NO_REGIONS;
        final Set<ProtectedRegion> ignoredRegions = Sets.newHashSet();
        for (final ProtectedRegion region : this.getApplicable()) {
            final int priority = this.getPriority(region);
            if (priority < minimumPriority) {
                break;
            }
            if (this.getEffectiveFlag(region, (Flag<Object>)Flags.PASSTHROUGH, subject) == StateFlag.State.ALLOW) {
                continue;
            }
            if (ignoredRegions.contains(region)) {
                continue;
            }
            minimumPriority = priority;
            final boolean member = RegionGroup.MEMBERS.contains(subject.getAssociation(Collections.singletonList(region)));
            if (!member) {
                return Result.FAIL;
            }
            result = Result.SUCCESS;
            this.addParents(ignoredRegions, region);
        }
        return result;
    }
    
    @Nullable
    public StateFlag.State queryState(@Nullable final RegionAssociable subject, final StateFlag... flags) {
        StateFlag.State value = null;
        for (final StateFlag flag : flags) {
            value = StateFlag.combine(value, this.queryValue(subject, (Flag<StateFlag.State>)flag));
            if (value == StateFlag.State.DENY) {
                break;
            }
        }
        return value;
    }
    
    @Nullable
    public StateFlag.State queryState(@Nullable final RegionAssociable subject, final StateFlag flag) {
        return this.queryValue(subject, (Flag<StateFlag.State>)flag);
    }
    
    @Nullable
    public <V> V queryValue(@Nullable final RegionAssociable subject, final Flag<V> flag) {
        final Collection<V> values = this.queryAllValues(subject, flag, true);
        return flag.chooseValue(values);
    }
    
    @Nullable
    public <V, K> V queryMapValue(@Nullable final RegionAssociable subject, final MapFlag<K, V> flag, final K key, final Flag<V> fallback) {
        Preconditions.checkNotNull((Object)flag);
        Preconditions.checkNotNull((Object)key);
        final Map<ProtectedRegion, V> consideredValues = new HashMap<ProtectedRegion, V>();
        final Map<ProtectedRegion, V> fallbackValues = new HashMap<ProtectedRegion, V>();
        int minimumPriority = Integer.MIN_VALUE;
        final Set<ProtectedRegion> ignoredParents = new HashSet<ProtectedRegion>();
        for (final ProtectedRegion region : this.getApplicable()) {
            final int priority = this.getPriority(region);
            if (priority < minimumPriority) {
                break;
            }
            if (ignoredParents.contains(region)) {
                continue;
            }
            V effectiveValue = this.getEffectiveMapValue(region, flag, key, subject);
            if (effectiveValue != null) {
                minimumPriority = priority;
                consideredValues.put(region, effectiveValue);
            }
            else if (fallback != null) {
                effectiveValue = this.getEffectiveFlag(region, fallback, subject);
                if (effectiveValue != null) {
                    minimumPriority = priority;
                    fallbackValues.put(region, effectiveValue);
                }
            }
            this.addParents(ignoredParents, region);
        }
        if (!consideredValues.isEmpty()) {
            return flag.getValueFlag().chooseValue(consideredValues.values());
        }
        if (fallback != null && !fallbackValues.isEmpty()) {
            return fallback.chooseValue(fallbackValues.values());
        }
        final V defaultValue = flag.getValueFlag().getDefault();
        return (defaultValue != null) ? defaultValue : ((fallback != null) ? fallback.getDefault() : null);
    }
    
    @Nullable
    private <V, K> V getEffectiveMapValue(final ProtectedRegion region, final MapFlag<K, V> mapFlag, final K key, final RegionAssociable subject) {
        final List<ProtectedRegion> seen = new ArrayList<ProtectedRegion>();
        for (ProtectedRegion current = region; current != null; current = current.getParent()) {
            seen.add(current);
            final Map<K, V> mapValue = current.getFlag(mapFlag);
            if (mapValue != null && mapValue.containsKey(key)) {
                boolean use = true;
                if (mapFlag.getRegionGroupFlag() != null) {
                    RegionGroup group = current.getFlag(mapFlag.getRegionGroupFlag());
                    if (group == null) {
                        group = mapFlag.getRegionGroupFlag().getDefault();
                    }
                    if (group == null) {
                        use = false;
                    }
                    else if (subject == null) {
                        use = group.contains(Association.NON_MEMBER);
                    }
                    else if (!group.contains(subject.getAssociation(seen))) {
                        use = false;
                    }
                }
                if (use) {
                    return mapValue.get(key);
                }
            }
        }
        return null;
    }
    
    public <V> Collection<V> queryAllValues(@Nullable final RegionAssociable subject, final Flag<V> flag) {
        return this.queryAllValues(subject, flag, false);
    }
    
    private <V> Collection<V> queryAllValues(@Nullable final RegionAssociable subject, final Flag<V> flag, boolean acceptOne) {
        Preconditions.checkNotNull((Object)flag);
        if (acceptOne && flag.hasConflictStrategy()) {
            acceptOne = false;
        }
        if (flag.requiresSubject() && subject == null) {
            throw new NullPointerException("The " + flag.getName() + " flag is handled in a special fashion and requires a non-null subject parameter");
        }
        int minimumPriority = Integer.MIN_VALUE;
        final Map<ProtectedRegion, V> consideredValues = new HashMap<ProtectedRegion, V>();
        final Set<ProtectedRegion> ignoredParents = new HashSet<ProtectedRegion>();
        for (final ProtectedRegion region : this.getApplicable()) {
            final int priority = this.getPriority(region);
            if (priority < minimumPriority) {
                break;
            }
            if (ignoredParents.contains(region)) {
                continue;
            }
            final V value = this.getEffectiveFlag(region, flag, subject);
            if (value != null) {
                minimumPriority = priority;
                if (acceptOne) {
                    return (Collection<V>)Arrays.asList(value);
                }
                consideredValues.put(region, value);
            }
            this.addParents(ignoredParents, region);
            if (priority == minimumPriority || !flag.implicitlySetWithMembership() || this.getEffectiveFlag(region, (Flag<Object>)Flags.PASSTHROUGH, subject) == StateFlag.State.ALLOW) {
                continue;
            }
            minimumPriority = priority;
        }
        if (flag.usesMembershipAsDefault() && consideredValues.isEmpty()) {
            switch (this.getMembership(subject)) {
                case FAIL: {
                    return (Collection<V>)ImmutableList.of();
                }
                case SUCCESS: {
                    return (Collection<V>)ImmutableList.of((Object)StateFlag.State.ALLOW);
                }
            }
        }
        if (consideredValues.isEmpty()) {
            final V fallback = flag.getDefault();
            return (Collection<V>)((fallback != null) ? ImmutableList.of((Object)fallback) : ImmutableList.of());
        }
        return consideredValues.values();
    }
    
    public int getPriority(final ProtectedRegion region) {
        if (region == this.globalRegion) {
            return Integer.MIN_VALUE;
        }
        return region.getPriority();
    }
    
    public <V> V getEffectiveFlag(final ProtectedRegion region, final Flag<V> flag, @Nullable final RegionAssociable subject) {
        if (region == this.globalRegion) {
            if (flag == Flags.PASSTHROUGH) {
                final StateFlag.State passthrough = region.getFlag(Flags.PASSTHROUGH);
                if (passthrough == StateFlag.State.DENY || (passthrough != StateFlag.State.ALLOW && region.hasMembersOrOwners())) {
                    return null;
                }
                return (V)StateFlag.State.ALLOW;
            }
            else if (flag instanceof StateFlag && ((StateFlag)flag).preventsAllowOnGlobal()) {
                final StateFlag.State value = region.getFlag((StateFlag)flag);
                return (V)((value != StateFlag.State.ALLOW) ? value : null);
            }
        }
        ProtectedRegion current = region;
        final List<ProtectedRegion> seen = new ArrayList<ProtectedRegion>();
        while (current != null) {
            seen.add(current);
            final V value2 = current.getFlag(flag);
            if (value2 != null) {
                boolean use = true;
                if (flag.getRegionGroupFlag() != null) {
                    RegionGroup group = current.getFlag(flag.getRegionGroupFlag());
                    if (group == null) {
                        group = flag.getRegionGroupFlag().getDefault();
                    }
                    if (group == null) {
                        use = false;
                    }
                    else if (subject == null) {
                        use = group.contains(Association.NON_MEMBER);
                    }
                    else if (!group.contains(subject.getAssociation(seen))) {
                        use = false;
                    }
                }
                if (use) {
                    return value2;
                }
            }
            current = current.getParent();
        }
        return null;
    }
    
    private void addParents(final Set<ProtectedRegion> ignored, final ProtectedRegion region) {
        for (ProtectedRegion parent = region.getParent(); parent != null; parent = parent.getParent()) {
            ignored.add(parent);
        }
    }
    
    public enum Result
    {
        NO_REGIONS, 
        FAIL, 
        SUCCESS;
    }
}
