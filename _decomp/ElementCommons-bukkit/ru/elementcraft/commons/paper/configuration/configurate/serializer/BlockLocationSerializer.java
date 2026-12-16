// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.paper.configuration.configurate.serializer;

import org.bukkit.Location;
import org.jetbrains.annotations.Nullable;
import org.bukkit.World;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.ConfigurationNode;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.bukkit.Server;
import kotlin.Metadata;
import ru.elementcraft.commons.paper.location.BlockLocation;
import ru.elementcraft.commons.universal.configuration.configurate.serializer.ConfigurateSerializer;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000*
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0004
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020	2\u0006\u0010
                                                   \u001a\u00020\u000bH\u0016J"\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020	2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0006\u0010
                                                   \u001a\u00020\u000bH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\u000f""" }, d2 = { "Lru/elementcraft/commons/paper/configuration/configurate/serializer/BlockLocationSerializer;", "Lru/elementcraft/commons/universal/configuration/configurate/serializer/ConfigurateSerializer;", "Lru/elementcraft/commons/paper/location/BlockLocation;", "server", "Lorg/bukkit/Server;", "<init>", "(Lorg/bukkit/Server;)V", "deserialize", "type", "Ljava/lang/reflect/Type;", "node", "Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/ConfigurationNode;", "serialize", "", "obj", "paper" })
public final class BlockLocationSerializer extends ConfigurateSerializer<BlockLocation>
{
    @NotNull
    private final Server server;
    
    @Inject
    public BlockLocationSerializer(@NotNull final Server server) {
        Intrinsics.checkNotNullParameter(server, "server");
        super(Reflection.getOrCreateKotlinClass(BlockLocation.class));
        this.server = server;
    }
    
    @NotNull
    @Override
    public BlockLocation deserialize(@NotNull final Type type, @NotNull final ConfigurationNode node) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(node, "node");
        final Server server = this.server;
        final String string = node.node("world").getString();
        Intrinsics.checkNotNull(string);
        final World world = server.getWorld(string);
        Intrinsics.checkNotNull(world);
        return new BlockLocation(world, node.node("x").getInt(), node.node("y").getInt(), node.node("z").getInt());
    }
    
    @Override
    public void serialize(@NotNull final Type type, @Nullable final BlockLocation obj, @NotNull final ConfigurationNode node) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(node, "node");
        if (obj == null) {
            node.raw(null);
            return;
        }
        final Location blockLocation = obj.toBlockLocation();
        Intrinsics.checkNotNullExpressionValue(blockLocation, "toBlockLocation(...)");
        final Location location = blockLocation;
        node.node("world").set(location.getWorld().getName());
        node.node("x").set((int)location.getX());
        node.node("y").set((int)location.getY());
        node.node("z").set((int)location.getZ());
    }
}
