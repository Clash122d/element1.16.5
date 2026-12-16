// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.configuration.gui;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.paper.configuration.configurate.type.MenuTemplate;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000&
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0007
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J	\u0010\b\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010	\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010
                                                   \u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\r\u001a\u00020\u000eH\u00d6\u0001J	\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011""" }, d2 = { "Lru/elementcraft/clans/configuration/gui/WarTargetSelectMenuConfiguration;", "", "template", "Lru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate;", "<init>", "(Lru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate;)V", "getTemplate", "()Lru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "element-clans" })
@SourceDebugExtension({ """
                        SMAP
                        WarTargetSelectMenuConfiguration.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 WarTargetSelectMenuConfiguration.kt
                        ru/elementcraft/clans/configuration/gui/WarTargetSelectMenuConfiguration
                        + 2 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        *L
                        1#1,55:1
                        1557#2:56
                        1628#2,3:57
                        *S KotlinDebug
                        *F
                        + 1 WarTargetSelectMenuConfiguration.kt
                        ru/elementcraft/clans/configuration/gui/WarTargetSelectMenuConfiguration
                        *L
                        50#1:56
                        50#1:57,3
                        *E
                        """ })
public final class WarTargetSelectMenuConfiguration
{
    @NotNull
    private final MenuTemplate template;
    
    public WarTargetSelectMenuConfiguration(@NotNull final MenuTemplate template) {
        Intrinsics.checkNotNullParameter((Object)template, "template");
        this.template = template;
    }
    
    @NotNull
    public final MenuTemplate getTemplate() {
        return this.template;
    }
    
    @NotNull
    public final MenuTemplate component1() {
        return this.template;
    }
    
    @NotNull
    public final WarTargetSelectMenuConfiguration copy(@NotNull final MenuTemplate template) {
        Intrinsics.checkNotNullParameter((Object)template, "template");
        return new WarTargetSelectMenuConfiguration(template);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "WarTargetSelectMenuConfiguration(template=" + this.template;
    }
    
    @Override
    public int hashCode() {
        return this.template.hashCode();
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return this == other || (other instanceof WarTargetSelectMenuConfiguration && Intrinsics.areEqual((Object)this.template, (Object)((WarTargetSelectMenuConfiguration)other).template));
    }
    
    public WarTargetSelectMenuConfiguration() {
        this(null, 1, null);
    }
}
