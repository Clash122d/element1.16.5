// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.net.kyori.adventure.serializer.configurate4;

import java.util.function.Predicate;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.serialize.SerializationException;
import org.jetbrains.annotations.NotNull;
import java.lang.reflect.Type;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.BlockNBTComponent;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.serialize.ScalarSerializer;

final class BlockNBTPosSerializer extends ScalarSerializer<BlockNBTComponent.Pos>
{
    static final BlockNBTPosSerializer INSTANCE;
    
    private BlockNBTPosSerializer() {
        super(BlockNBTComponent.Pos.class);
    }
    
    @Override
    public BlockNBTComponent.Pos deserialize(@NotNull final Type type, @NotNull final Object obj) throws SerializationException {
        try {
            return BlockNBTComponent.Pos.fromString(obj.toString());
        }
        catch (final IllegalArgumentException ex) {
            throw new SerializationException(ex);
        }
    }
    
    public Object serialize(final BlockNBTComponent.Pos item, @NotNull final Predicate<Class<?>> typeSupported) {
        return item.asString();
    }
    
    static {
        INSTANCE = new BlockNBTPosSerializer();
    }
}
