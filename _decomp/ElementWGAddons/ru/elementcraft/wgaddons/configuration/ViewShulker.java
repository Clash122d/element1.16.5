// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.wgaddons.configuration;

import kotlin.enums.EnumEntriesKt;
import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.Material;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u00000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010"
                                                   \u0002\u0018\u0002
                                                   \u0002\b
                                                   
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ	\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001J	\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b	\u0010
                                                   R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017""" }, d2 = { "Lru/elementcraft/wgaddons/configuration/ViewShulker;", "", "noPermissionMessage", "Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "ignoreWhenClickBlock", "", "Lorg/bukkit/Material;", "<init>", "(Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Ljava/util/Set;)V", "getNoPermissionMessage", "()Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "getIgnoreWhenClickBlock", "()Ljava/util/Set;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "element-wg-addons" })
@SourceDebugExtension({ """
                        SMAP
                        Configuration.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 Configuration.kt
                        ru/elementcraft/wgaddons/configuration/ViewShulker
                        + 2 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        *L
                        1#1,139:1
                        774#2:140
                        865#2,2:141
                        774#2:143
                        865#2,2:144
                        774#2:146
                        865#2,2:147
                        *S KotlinDebug
                        *F
                        + 1 Configuration.kt
                        ru/elementcraft/wgaddons/configuration/ViewShulker
                        *L
                        133#1:140
                        133#1:141,2
                        134#1:143
                        134#1:144,2
                        135#1:146
                        135#1:147,2
                        *E
                        """ })
public final class ViewShulker
{
    @NotNull
    private final ComponentWrapper noPermissionMessage;
    @NotNull
    private final Set<Material> ignoreWhenClickBlock;
    
    public ViewShulker(@NotNull final ComponentWrapper noPermissionMessage, @NotNull final Set<? extends Material> ignoreWhenClickBlock) {
        Intrinsics.checkNotNullParameter((Object)noPermissionMessage, "noPermissionMessage");
        Intrinsics.checkNotNullParameter((Object)ignoreWhenClickBlock, "ignoreWhenClickBlock");
        this.noPermissionMessage = noPermissionMessage;
        this.ignoreWhenClickBlock = (Set<Material>)ignoreWhenClickBlock;
    }
    
    @NotNull
    public final ComponentWrapper getNoPermissionMessage() {
        return this.noPermissionMessage;
    }
    
    @NotNull
    public final Set<Material> getIgnoreWhenClickBlock() {
        return this.ignoreWhenClickBlock;
    }
    
    @NotNull
    public final ComponentWrapper component1() {
        return this.noPermissionMessage;
    }
    
    @NotNull
    public final Set<Material> component2() {
        return this.ignoreWhenClickBlock;
    }
    
    @NotNull
    public final ViewShulker copy(@NotNull final ComponentWrapper noPermissionMessage, @NotNull final Set<? extends Material> ignoreWhenClickBlock) {
        Intrinsics.checkNotNullParameter((Object)noPermissionMessage, "noPermissionMessage");
        Intrinsics.checkNotNullParameter((Object)ignoreWhenClickBlock, "ignoreWhenClickBlock");
        return new ViewShulker(noPermissionMessage, ignoreWhenClickBlock);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "ViewShulker(noPermissionMessage=" + this.noPermissionMessage + ", ignoreWhenClickBlock=" + this.ignoreWhenClickBlock;
    }
    
    @Override
    public int hashCode() {
        int result = this.noPermissionMessage.hashCode();
        result = result * 31 + this.ignoreWhenClickBlock.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ViewShulker)) {
            return false;
        }
        final ViewShulker viewShulker = (ViewShulker)other;
        return Intrinsics.areEqual((Object)this.noPermissionMessage, (Object)viewShulker.noPermissionMessage) && Intrinsics.areEqual((Object)this.ignoreWhenClickBlock, (Object)viewShulker.ignoreWhenClickBlock);
    }
    
    public ViewShulker() {
        this(null, null, 3, null);
    }
}
