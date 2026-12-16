// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.menu.view;

import lombok.Generated;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.Collection;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Arrays;
import java.util.Set;

public class AbilitiesViewSettings
{
    private final ViewMode mode;
    private final Set<String> abilities;
    
    public AbilitiesViewSettings(final ViewMode mode, final String... abilities) {
        this.mode = mode;
        this.abilities = Arrays.stream(abilities).map((Function<? super String, ?>)String::toLowerCase).collect((Collector<? super Object, ?, Set<String>>)Collectors.toSet());
    }
    
    public AbilitiesViewSettings(final ViewMode mode, final Collection<String> abilities) {
        this.mode = mode;
        this.abilities = abilities.stream().map((Function<? super String, ?>)String::toLowerCase).collect((Collector<? super Object, ?, Set<String>>)Collectors.toSet());
    }
    
    public boolean hasAbility(final String ability) {
        return ability != null && this.abilities.contains(ability.toLowerCase());
    }
    
    public boolean hasAbility(final CoreAbility ability) {
        return ability != null && this.hasAbility(ability.getName());
    }
    
    @Generated
    public ViewMode getMode() {
        return this.mode;
    }
}
