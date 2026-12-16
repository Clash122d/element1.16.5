// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import com.google.common.collect.Maps;
import com.google.common.collect.ImmutableMap;
import java.util.Set;
import java.util.Map;

public class SideEffectSet
{
    private static final SideEffectSet DEFAULT;
    private static final SideEffectSet NONE;
    private final Map<SideEffect, SideEffect.State> sideEffects;
    private final Set<SideEffect> appliedSideEffects;
    private final boolean appliesAny;
    
    private SideEffectSet() {
        this((Map<SideEffect, SideEffect.State>)ImmutableMap.of());
    }
    
    public SideEffectSet(final Map<SideEffect, SideEffect.State> sideEffects) {
        this.sideEffects = (Map<SideEffect, SideEffect.State>)Maps.immutableEnumMap((Map)sideEffects);
        this.appliedSideEffects = sideEffects.entrySet().stream().filter(entry -> entry.getValue() != SideEffect.State.OFF).map((Function<? super Object, ?>)Map.Entry::getKey).collect((Collector<? super Object, ?, Set<SideEffect>>)Collectors.toSet());
        this.appliesAny = (sideEffects.isEmpty() || !this.appliedSideEffects.isEmpty());
    }
    
    public SideEffectSet with(final SideEffect sideEffect, final SideEffect.State state) {
        final Map<SideEffect, SideEffect.State> entries = this.sideEffects.isEmpty() ? Maps.newEnumMap((Class)SideEffect.class) : new EnumMap<SideEffect, SideEffect.State>((Map<K, ? extends V>)this.sideEffects);
        entries.put(sideEffect, state);
        return new SideEffectSet(entries);
    }
    
    public boolean doesApplyAny() {
        return this.appliesAny;
    }
    
    public SideEffect.State getState(final SideEffect effect) {
        return this.sideEffects.getOrDefault(effect, effect.getDefaultValue());
    }
    
    public boolean shouldApply(final SideEffect effect) {
        return this.getState(effect) != SideEffect.State.OFF;
    }
    
    public Set<SideEffect> getSideEffectsToApply() {
        return this.appliedSideEffects;
    }
    
    public static SideEffectSet defaults() {
        return SideEffectSet.DEFAULT;
    }
    
    public static SideEffectSet none() {
        return SideEffectSet.NONE;
    }
    
    static {
        DEFAULT = new SideEffectSet();
        NONE = new SideEffectSet((Map<SideEffect, SideEffect.State>)Arrays.stream(SideEffect.values()).filter(SideEffect::isExposed).collect(Collectors.toMap((Function<? super SideEffect, ?>)Function.identity(), state -> SideEffect.State.OFF)));
    }
}
