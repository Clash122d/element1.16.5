// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.paper.configuration.configurate.type;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import net.kyori.adventure.text.Component;
import kotlin.Metadata;
import net.kyori.adventure.text.ComponentLike;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000*
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\b
                                                   \u0002\u0010\u000b
                                                   \u0000
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\u0003H\u0016J	\u0010	\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010
                                                   \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u00d6\u0003J	\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J	\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013""" }, d2 = { "Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "Lnet/kyori/adventure/text/ComponentLike;", "component", "Lnet/kyori/adventure/text/Component;", "<init>", "(Lnet/kyori/adventure/text/Component;)V", "getComponent", "()Lnet/kyori/adventure/text/Component;", "asComponent", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "paper" })
public final class ComponentWrapper implements ComponentLike
{
    @NotNull
    private final Component component;
    
    public ComponentWrapper(@NotNull final Component component) {
        Intrinsics.checkNotNullParameter(component, "component");
        this.component = component;
    }
    
    @NotNull
    public final Component getComponent() {
        return this.component;
    }
    
    @NotNull
    @Override
    public Component asComponent() {
        return this.component;
    }
    
    @NotNull
    public final Component component1() {
        return this.component;
    }
    
    @NotNull
    public final ComponentWrapper copy(@NotNull final Component component) {
        Intrinsics.checkNotNullParameter(component, "component");
        return new ComponentWrapper(component);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "ComponentWrapper(component=" + this.component;
    }
    
    @Override
    public int hashCode() {
        return this.component.hashCode();
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return this == other || (other instanceof ComponentWrapper && Intrinsics.areEqual(this.component, ((ComponentWrapper)other).component));
    }
}
