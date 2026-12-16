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
import me.lucko.helper.serialize.Position;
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
                                                   \u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020	H\u0016¨\u0006""" }, d2 = { "Lru/elementcraft/commons/paper/configuration/configurate/serializer/PositionSerializer;", "Lru/elementcraft/commons/universal/configuration/configurate/serializer/ConfigurateSerializer;", "Lme/lucko/helper/serialize/Position;", "<init>", "()V", "deserialize", "type", "Ljava/lang/reflect/Type;", "node", "Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/ConfigurationNode;", "serialize", "", "obj", "paper" })
@SourceDebugExtension({ """
                        SMAP
                        PositionSerializer.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 PositionSerializer.kt
                        ru/elementcraft/commons/paper/configuration/configurate/serializer/PositionSerializer
                        + 2 fake.kt
                        kotlin/jvm/internal/FakeKt
                        *L
                        1#1,31:1
                        1#2:32
                        *E
                        """ })
public final class PositionSerializer extends ConfigurateSerializer<Position>
{
    @Inject
    public PositionSerializer() {
        super(Reflection.getOrCreateKotlinClass(Position.class));
    }
    
    @Nullable
    @Override
    public Position deserialize(@NotNull final Type type, @NotNull final ConfigurationNode node) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(node, "node");
        final String string = node.node("world").getString();
        if (string == null) {
            return null;
        }
        final String world = string;
        final Double value = node.node("x").getDouble(Double.NaN);
        final double it = value.doubleValue();
        final int n = 0;
        final Double n2 = Double.isNaN(it) ? null : value;
        if (n2 == null) {
            return null;
        }
        final double x = n2;
        final Double value2 = node.node("y").getDouble(Double.NaN);
        final double it2 = value2.doubleValue();
        final int n3 = 0;
        final Double n4 = Double.isNaN(it2) ? null : value2;
        if (n4 == null) {
            return null;
        }
        final double y = n4;
        final Double value3 = node.node("z").getDouble(Double.NaN);
        final double it3 = value3.doubleValue();
        final int n5 = 0;
        final Double n6 = Double.isNaN(it3) ? null : value3;
        if (n6 != null) {
            final double z = n6;
            return Position.of(x, y, z, world);
        }
        return null;
    }
    
    @Override
    public void serialize(@NotNull final Type type, @Nullable final Position obj, @NotNull final ConfigurationNode node) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(node, "node");
        if (obj == null) {
            node.raw(null);
            return;
        }
        node.node("world").set(obj.getWorld());
        node.node("x").set(obj.getX());
        node.node("y").set(obj.getY());
        node.node("z").set(obj.getZ());
    }
}
