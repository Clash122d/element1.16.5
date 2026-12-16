// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.wgaddons.configuration;

import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u001e
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0010\u000b
                                                   \u0002\b	
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J	\u0010\b\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010	\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010
                                                   \u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\f\u001a\u00020\rH\u00d6\u0001J	\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010""" }, d2 = { "Lru/elementcraft/wgaddons/configuration/ShulkerDispense;", "", "disabled", "", "<init>", "(Z)V", "getDisabled", "()Z", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "element-wg-addons" })
public final class ShulkerDispense
{
    private final boolean disabled;
    
    public ShulkerDispense(final boolean disabled) {
        this.disabled = disabled;
    }
    
    public final boolean getDisabled() {
        return this.disabled;
    }
    
    public final boolean component1() {
        return this.disabled;
    }
    
    @NotNull
    public final ShulkerDispense copy(final boolean disabled) {
        return new ShulkerDispense(disabled);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "ShulkerDispense(disabled=" + this.disabled;
    }
    
    @Override
    public int hashCode() {
        return Boolean.hashCode(this.disabled);
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return this == other || (other instanceof ShulkerDispense && this.disabled == ((ShulkerDispense)other).disabled);
    }
    
    public ShulkerDispense() {
        this(false, 1, null);
    }
}
