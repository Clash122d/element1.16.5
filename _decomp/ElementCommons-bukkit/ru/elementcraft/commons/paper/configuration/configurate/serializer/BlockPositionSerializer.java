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
import kotlin.Metadata;
import me.lucko.helper.serialize.BlockPosition;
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
                                                   \u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020	H\u0016¨\u0006""" }, d2 = { "Lru/elementcraft/commons/paper/configuration/configurate/serializer/BlockPositionSerializer;", "Lru/elementcraft/commons/universal/configuration/configurate/serializer/ConfigurateSerializer;", "Lme/lucko/helper/serialize/BlockPosition;", "<init>", "()V", "deserialize", "type", "Ljava/lang/reflect/Type;", "node", "Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/ConfigurationNode;", "serialize", "", "obj", "paper" })
public final class BlockPositionSerializer extends ConfigurateSerializer<BlockPosition>
{
    @Inject
    public BlockPositionSerializer() {
        super(Reflection.getOrCreateKotlinClass(BlockPosition.class));
    }
    
    @Nullable
    @Override
    public BlockPosition deserialize(@NotNull final Type type, @NotNull final ConfigurationNode node) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(node, "node");
        final String string = node.node("world").getString();
        if (string == null) {
            return null;
        }
        final String world = string;
        final int x = node.node("x").getInt();
        final int y = node.node("y").getInt();
        final int z = node.node("z").getInt();
        return BlockPosition.of(x, y, z, world);
    }
    
    @Override
    public void serialize(@NotNull final Type type, @Nullable final BlockPosition obj, @NotNull final ConfigurationNode node) {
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
