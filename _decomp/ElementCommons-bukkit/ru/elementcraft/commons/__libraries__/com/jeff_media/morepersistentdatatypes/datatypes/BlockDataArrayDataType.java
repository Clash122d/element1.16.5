// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.jeff_media.morepersistentdatatypes.datatypes;

import org.bukkit.Bukkit;
import java.util.function.Function;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.jeff_media.morepersistentdatatypes.DataType;
import org.bukkit.persistence.PersistentDataAdapterContext;
import org.jetbrains.annotations.NotNull;
import org.bukkit.block.data.BlockData;
import org.bukkit.persistence.PersistentDataType;

public class BlockDataArrayDataType implements PersistentDataType<byte[], BlockData[]>
{
    @NotNull
    public Class<byte[]> getPrimitiveType() {
        return byte[].class;
    }
    
    @NotNull
    public Class<BlockData[]> getComplexType() {
        return BlockData[].class;
    }
    
    @NotNull
    public byte[] toPrimitive(@NotNull final BlockData[] blockData, @NotNull final PersistentDataAdapterContext context) {
        return (byte[])DataType.STRING_ARRAY.toPrimitive((Object)Arrays.stream(blockData).map((Function<? super BlockData, ?>)BlockData::getAsString).toArray(String[]::new), context);
    }
    
    @NotNull
    public BlockData[] fromPrimitive(@NotNull final byte[] bytes, @NotNull final PersistentDataAdapterContext context) {
        return Arrays.stream((String[])DataType.STRING_ARRAY.fromPrimitive((Object)bytes, context)).map((Function<? super String, ?>)Bukkit::createBlockData).toArray(BlockData[]::new);
    }
}
