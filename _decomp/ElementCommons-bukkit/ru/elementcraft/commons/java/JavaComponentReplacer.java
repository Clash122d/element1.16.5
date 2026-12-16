// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.java;

import ru.elementcraft.commons.paper.adventure.AdventureExtensionsKt;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import net.kyori.adventure.text.ComponentLike;

public class JavaComponentReplacer
{
    private ComponentLike component;
    
    public JavaComponentReplacer(final ComponentWrapper componentWrapper) {
        this.component = componentWrapper.asComponent();
    }
    
    public JavaComponentReplacer(final ComponentLike component) {
        this.component = component;
    }
    
    public JavaComponentReplacer replace(final String what, final String with) {
        this.component = AdventureExtensionsKt.replace(this.component, what, with);
        return this;
    }
    
    public JavaComponentReplacer replace(final String what, final ComponentLike with) {
        this.component = AdventureExtensionsKt.replace(this.component, what, with);
        return this;
    }
    
    public ComponentLike get() {
        return this.component;
    }
}
