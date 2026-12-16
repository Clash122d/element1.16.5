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
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0002\b\u0010
                                                   \u0002\u0010\u000e
                                                   \u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ	\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u000f\u001a\u00020\u0005H\u00c6\u0003J	\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u0014\u001a\u00020\u0005H\u00d6\u0001J	\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b	\u0010
                                                   R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\r\u0010
                                                   ¨\u0006\u0017""" }, d2 = { "Lru/elementcraft/wgaddons/configuration/TooLargeItemFix;", "", "enabled", "", "maxKeys", "", "logKeysAmount", "<init>", "(ZIZ)V", "getEnabled", "()Z", "getMaxKeys", "()I", "getLogKeysAmount", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", "element-wg-addons" })
public final class TooLargeItemFix
{
    private final boolean enabled;
    private final int maxKeys;
    private final boolean logKeysAmount;
    
    public TooLargeItemFix(final boolean enabled, final int maxKeys, final boolean logKeysAmount) {
        this.enabled = enabled;
        this.maxKeys = maxKeys;
        this.logKeysAmount = logKeysAmount;
    }
    
    public final boolean getEnabled() {
        return this.enabled;
    }
    
    public final int getMaxKeys() {
        return this.maxKeys;
    }
    
    public final boolean getLogKeysAmount() {
        return this.logKeysAmount;
    }
    
    public final boolean component1() {
        return this.enabled;
    }
    
    public final int component2() {
        return this.maxKeys;
    }
    
    public final boolean component3() {
        return this.logKeysAmount;
    }
    
    @NotNull
    public final TooLargeItemFix copy(final boolean enabled, final int maxKeys, final boolean logKeysAmount) {
        return new TooLargeItemFix(enabled, maxKeys, logKeysAmount);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "TooLargeItemFix(enabled=" + this.enabled + ", maxKeys=" + this.maxKeys + ", logKeysAmount=" + this.logKeysAmount;
    }
    
    @Override
    public int hashCode() {
        int result = Boolean.hashCode(this.enabled);
        result = result * 31 + Integer.hashCode(this.maxKeys);
        result = result * 31 + Boolean.hashCode(this.logKeysAmount);
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TooLargeItemFix)) {
            return false;
        }
        final TooLargeItemFix tooLargeItemFix = (TooLargeItemFix)other;
        return this.enabled == tooLargeItemFix.enabled && this.maxKeys == tooLargeItemFix.maxKeys && this.logKeysAmount == tooLargeItemFix.logKeysAmount;
    }
    
    public TooLargeItemFix() {
        this(false, 0, false, 7, null);
    }
}
