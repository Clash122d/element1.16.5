// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.paper.configuration.configurate.serializer;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.ConfigurationNode;
import org.jetbrains.annotations.NotNull;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import me.lucko.helper.serialize.Direction;
import ru.elementcraft.commons.universal.configuration.configurate.serializer.ConfigurateSerializer;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000$
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0004
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B	\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020	H\u0016J"\u0010
                                                   \u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020	H\u0016¨\u0006""" }, d2 = { "Lru/elementcraft/commons/paper/configuration/configurate/serializer/DirectionSerializer;", "Lru/elementcraft/commons/universal/configuration/configurate/serializer/ConfigurateSerializer;", "Lme/lucko/helper/serialize/Direction;", "<init>", "()V", "deserialize", "type", "Ljava/lang/reflect/Type;", "node", "Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/ConfigurationNode;", "serialize", "", "obj", "paper" })
@SourceDebugExtension({ """
                        SMAP
                        DirectionSerializer.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 DirectionSerializer.kt
                        ru/elementcraft/commons/paper/configuration/configurate/serializer/DirectionSerializer
                        + 2 fake.kt
                        kotlin/jvm/internal/FakeKt
                        *L
                        1#1,27:1
                        1#2:28
                        *E
                        """ })
public final class DirectionSerializer extends ConfigurateSerializer<Direction>
{
    @Inject
    public DirectionSerializer() {
        super(Reflection.getOrCreateKotlinClass(Direction.class));
    }
    
    @Nullable
    @Override
    public Direction deserialize(@NotNull final Type type, @NotNull final ConfigurationNode node) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(node, "node");
        final Float value = node.node("yaw").getFloat(Float.NaN);
        final float it = value.floatValue();
        final int n = 0;
        final Float n2 = Float.isNaN(it) ? null : value;
        if (n2 == null) {
            return null;
        }
        final float yaw = n2;
        final Float value2 = node.node("pitch").getFloat(Float.NaN);
        final float it2 = value2.floatValue();
        final int n3 = 0;
        final Float n4 = Float.isNaN(it2) ? null : value2;
        if (n4 != null) {
            final float pitch = n4;
            return Direction.of(yaw, pitch);
        }
        return null;
    }
    
    @Override
    public void serialize(@NotNull final Type type, @Nullable final Direction obj, @NotNull final ConfigurationNode node) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(node, "node");
        if (obj == null) {
            node.raw(null);
            return;
        }
        node.node("yaw").set(obj.getYaw());
        node.node("pitch").set(obj.getPitch());
    }
}
