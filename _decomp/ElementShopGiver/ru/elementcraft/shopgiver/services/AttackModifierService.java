// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.shopgiver.services;

import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.map.FastMap;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.shopgiver.AttackerModifier;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000"
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R2\u0010\u0004\u001a#\u0012\f\u0012
                                                    \u0007*\u0004\u0018\u00010\u00060\u0006\u0012\f\u0012
                                                    \u0007*\u0004\u0018\u00010\b0\b0\u0005¢\u0006\u0002\b	¢\u0006\b
                                                   \u0000\u001a\u0004\b
                                                   \u0010\u000b¨\u0006\f""" }, d2 = { "Lru/elementcraft/shopgiver/services/AttackModifierService;", "", "<init>", "()V", "modifiers", "Lru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/objects/Object2ObjectMap;", "Ljava/util/UUID;", "kotlin.jvm.PlatformType", "Lru/elementcraft/shopgiver/AttackerModifier;", "Lorg/jetbrains/annotations/NotNull;", "getModifiers", "()Lit/unimi/dsi/fastutil/objects/Object2ObjectMap;", "element-shop-giver" })
public final class AttackModifierService
{
    @NotNull
    private final Object2ObjectMap<UUID, AttackerModifier> modifiers;
    
    public AttackModifierService() {
        final Object2ObjectMap map = FastMap.newMap();
        Intrinsics.checkNotNullExpressionValue((Object)map, "newMap(...)");
        this.modifiers = (Object2ObjectMap<UUID, AttackerModifier>)map;
    }
    
    @NotNull
    public final Object2ObjectMap<UUID, AttackerModifier> getModifiers() {
        return this.modifiers;
    }
}
