// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.menu.view;

import lombok.Generated;
import com.projectkorra.projectkorra.Element;
import java.util.Collection;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Arrays;
import java.util.Set;

public class ElementsViewSettings
{
    private final ViewMode mode;
    private final Set<String> elements;
    
    public ElementsViewSettings(final ViewMode mode, final String... elements) {
        this.mode = mode;
        this.elements = Arrays.stream(elements).map((Function<? super String, ?>)String::toLowerCase).collect((Collector<? super Object, ?, Set<String>>)Collectors.toSet());
    }
    
    public ElementsViewSettings(final ViewMode mode, final Collection<String> elements) {
        this.mode = mode;
        this.elements = elements.stream().map((Function<? super String, ?>)String::toLowerCase).collect((Collector<? super Object, ?, Set<String>>)Collectors.toSet());
    }
    
    public boolean hasElement(final String element) {
        return element != null && this.elements.contains(element.toLowerCase());
    }
    
    public boolean hasElement(final Element element) {
        return element != null && this.hasElement(element.getName());
    }
    
    @Generated
    public ViewMode getMode() {
        return this.mode;
    }
}
