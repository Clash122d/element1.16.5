// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.utility;

import io.netty.util.ReferenceCountUtil;
import com.comphenix.protocol.reflect.fuzzy.FuzzyFieldContract;
import java.lang.reflect.Field;
import io.netty.buffer.Unpooled;
import java.io.OutputStream;
import java.io.ByteArrayOutputStream;
import java.util.Base64;
import org.bukkit.inventory.ItemStack;
import io.netty.buffer.ByteBuf;
import com.comphenix.protocol.wrappers.nbt.NbtBase;
import com.comphenix.protocol.wrappers.nbt.NbtFactory;
import com.comphenix.protocol.wrappers.nbt.NbtType;
import com.comphenix.protocol.injector.netty.NettyByteBufAdapter;
import com.comphenix.protocol.reflect.accessors.Accessors;
import com.comphenix.protocol.reflect.MethodInfo;
import com.comphenix.protocol.reflect.fuzzy.AbstractFuzzyMatcher;
import com.comphenix.protocol.reflect.fuzzy.FuzzyMethodContract;
import com.comphenix.protocol.reflect.FuzzyReflection;
import com.comphenix.protocol.wrappers.nbt.NbtCompound;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.DataOutputStream;
import com.comphenix.protocol.reflect.accessors.MethodAccessor;
import com.comphenix.protocol.reflect.accessors.FieldAccessor;

public class StreamSerializer
{
    private static final StreamSerializer DEFAULT;
    private static FieldAccessor STREAM_CODEC;
    private static MethodAccessor READ_ITEM_METHOD;
    private static MethodAccessor WRITE_ITEM_METHOD;
    private static MethodAccessor READ_NBT_METHOD;
    private static MethodAccessor WRITE_NBT_METHOD;
    private static MethodAccessor READ_STRING_METHOD;
    private static MethodAccessor WRITE_STRING_METHOD;
    
    public static StreamSerializer getDefault() {
        return StreamSerializer.DEFAULT;
    }
    
    public void serializeVarInt(final DataOutputStream destination, int value) throws IOException {
        while ((value & 0xFFFFFF80) != 0x0) {
            destination.writeByte((value & 0x7F) | 0x80);
            value >>>= 7;
        }
        destination.writeByte(value);
    }
    
    public int deserializeVarInt(final DataInputStream source) throws IOException {
        int result = 0;
        for (byte j = 0; j < 5; ++j) {
            final int nextByte = source.readByte();
            result |= (nextByte & 0x7F) << j * 7;
            if ((nextByte & 0x80) != 0x80) {
                return result;
            }
        }
        throw new RuntimeException("VarInt is too big");
    }
    
    public void serializeCompound(final DataOutputStream output, final NbtCompound compound) {
        if (StreamSerializer.WRITE_NBT_METHOD == null) {
            final FuzzyReflection fuzzy = FuzzyReflection.fromClass(MinecraftReflection.getPacketDataSerializerClass(), true);
            if (MinecraftVersion.CONFIG_PHASE_PROTOCOL_UPDATE.atOrAbove()) {
                final FuzzyMethodContract writeNbtContract = FuzzyMethodContract.newBuilder().returnTypeExact(MinecraftReflection.getPacketDataSerializerClass()).parameterExactArray(MinecraftReflection.getNBTBaseClass()).build();
                StreamSerializer.WRITE_NBT_METHOD = Accessors.getMethodAccessor(fuzzy.getMethod(writeNbtContract));
            }
            else {
                StreamSerializer.WRITE_NBT_METHOD = Accessors.getMethodAccessor(fuzzy.getMethodByParameters("writeNbtCompound", MinecraftReflection.getNBTCompoundClass()));
            }
        }
        final ByteBuf buf = NettyByteBufAdapter.packetWriter(output);
        if (!MinecraftVersion.CONFIG_PHASE_PROTOCOL_UPDATE.atOrAbove()) {
            buf.writeByte(NbtType.TAG_COMPOUND.getRawID());
        }
        final Object handle = (compound != null) ? NbtFactory.fromBase((NbtBase<Object>)compound).getHandle() : null;
        StreamSerializer.WRITE_NBT_METHOD.invoke(buf, handle);
    }
    
    public NbtCompound deserializeCompound(final DataInputStream input) {
        if (StreamSerializer.READ_NBT_METHOD == null) {
            StreamSerializer.READ_NBT_METHOD = Accessors.getMethodAccessor(FuzzyReflection.fromClass(MinecraftReflection.getPacketDataSerializerClass(), true).getMethodByReturnTypeAndParameters("readNbtCompound", MinecraftReflection.getNBTCompoundClass(), (Class<?>[])new Class[0]));
        }
        final ByteBuf buf = NettyByteBufAdapter.packetReader(input);
        final Object nmsCompound = StreamSerializer.READ_NBT_METHOD.invoke(buf, new Object[0]);
        return (nmsCompound == null) ? null : NbtFactory.fromNMSCompound(nmsCompound);
    }
    
    public void serializeString(final DataOutputStream output, final String text) {
        if (StreamSerializer.WRITE_STRING_METHOD == null) {
            final FuzzyReflection fuzzy = FuzzyReflection.fromClass(MinecraftReflection.getPacketDataSerializerClass(), false);
            StreamSerializer.WRITE_STRING_METHOD = Accessors.getMethodAccessor(fuzzy.getMethod(FuzzyMethodContract.newBuilder().parameterExactType(String.class).parameterCount(1).returnDerivedOf(ByteBuf.class).requireModifier(1).banModifier(8).build()));
        }
        final ByteBuf buf = NettyByteBufAdapter.packetWriter(output);
        StreamSerializer.WRITE_STRING_METHOD.invoke(buf, text);
    }
    
    public String deserializeString(final DataInputStream input, final int maximumLength) {
        if (StreamSerializer.READ_STRING_METHOD == null) {
            StreamSerializer.READ_STRING_METHOD = Accessors.getMethodAccessor(FuzzyReflection.fromClass(MinecraftReflection.getPacketDataSerializerClass(), true).getMethodByReturnTypeAndParameters("readString", String.class, Integer.TYPE));
        }
        final ByteBuf buf = NettyByteBufAdapter.packetReader(input);
        return (String)StreamSerializer.READ_STRING_METHOD.invoke(buf, maximumLength);
    }
    
    public String serializeItemStack(final ItemStack stack) throws IOException {
        return Base64.getMimeEncoder().encodeToString(this.serializeItemStackToByteArray(stack));
    }
    
    public ItemStack deserializeItemStack(final String input) {
        return this.deserializeItemStackFromByteArray(Base64.getMimeDecoder().decode(input));
    }
    
    public byte[] serializeItemStackToByteArray(final ItemStack stack) throws IOException {
        try (final ByteArrayOutputStream out = new ByteArrayOutputStream();
             final DataOutputStream data = new DataOutputStream(out)) {
            this.serializeItemStack(data, stack);
            return out.toByteArray();
        }
    }
    
    public ItemStack deserializeItemStackFromByteArray(final byte[] input) {
        final ByteBuf buf = Unpooled.wrappedBuffer(input);
        final Object serializer = MinecraftReflection.getPacketDataSerializer(buf);
        if (StreamSerializer.READ_ITEM_METHOD == null) {
            if (MinecraftVersion.v1_21_0.atOrAbove()) {
                if (StreamSerializer.STREAM_CODEC == null) {
                    StreamSerializer.STREAM_CODEC = Accessors.getFieldAccessor(FuzzyReflection.fromClass(MinecraftReflection.getItemStackClass()).getFieldList(FuzzyFieldContract.newBuilder().typeExact(MinecraftReflection.getStreamCodecClass()).build()).get(1));
                }
                StreamSerializer.READ_ITEM_METHOD = Accessors.getMethodAccessor(FuzzyReflection.fromObject(StreamSerializer.STREAM_CODEC.get(null), true).getMethod(FuzzyMethodContract.newBuilder().parameterExactType(MinecraftReflection.getRegistryFriendlyByteBufClass().get()).returnTypeExact(MinecraftReflection.getItemStackClass()).build()));
            }
            else {
                StreamSerializer.READ_ITEM_METHOD = Accessors.getMethodAccessor(FuzzyReflection.fromClass(serializer.getClass(), false).getMethodByReturnTypeAndParameters("readItemStack", MinecraftReflection.getItemStackClass(), (Class<?>[])new Class[0]));
            }
        }
        try {
            Object nmsItem;
            if (MinecraftVersion.v1_21_0.atOrAbove()) {
                nmsItem = StreamSerializer.READ_ITEM_METHOD.invoke(StreamSerializer.STREAM_CODEC.get(null), serializer);
            }
            else {
                nmsItem = StreamSerializer.READ_ITEM_METHOD.invoke(serializer, new Object[0]);
            }
            return (nmsItem != null) ? MinecraftReflection.getBukkitItemStack(nmsItem) : null;
        }
        finally {
            ReferenceCountUtil.safeRelease((Object)buf);
        }
    }
    
    public void serializeItemStack(final DataOutputStream output, final ItemStack stack) throws IOException {
        if (StreamSerializer.WRITE_ITEM_METHOD == null) {
            if (MinecraftVersion.v1_21_0.atOrAbove()) {
                if (StreamSerializer.STREAM_CODEC == null) {
                    StreamSerializer.STREAM_CODEC = Accessors.getFieldAccessor(FuzzyReflection.fromClass(MinecraftReflection.getItemStackClass()).getFieldList(FuzzyFieldContract.newBuilder().typeExact(MinecraftReflection.getStreamCodecClass()).build()).get(1));
                }
                StreamSerializer.WRITE_ITEM_METHOD = Accessors.getMethodAccessor(FuzzyReflection.fromObject(StreamSerializer.STREAM_CODEC.get(null), true).getMethod(FuzzyMethodContract.newBuilder().parameterExactArray(MinecraftReflection.getRegistryFriendlyByteBufClass().get(), MinecraftReflection.getItemStackClass()).returnTypeExact(Void.TYPE).build()));
            }
            else {
                StreamSerializer.WRITE_ITEM_METHOD = Accessors.getMethodAccessor(FuzzyReflection.fromClass(MinecraftReflection.getPacketDataSerializerClass(), true).getMethodByParameters("writeStack", MinecraftReflection.getItemStackClass()));
            }
        }
        final ByteBuf buf = Unpooled.buffer();
        final Object serializer = MinecraftReflection.getPacketDataSerializer(buf);
        final Object nmsItem = MinecraftReflection.getMinecraftItemStack(stack);
        if (MinecraftVersion.v1_21_0.atOrAbove()) {
            StreamSerializer.WRITE_ITEM_METHOD.invoke(StreamSerializer.STREAM_CODEC.get(null), serializer, nmsItem);
        }
        else {
            StreamSerializer.WRITE_ITEM_METHOD.invoke(serializer, nmsItem);
        }
        output.write(this.getBytesAndRelease(buf));
    }
    
    public byte[] getBytesAndRelease(final ByteBuf buf) {
        try {
            if (buf.hasArray()) {
                return buf.array();
            }
            final byte[] bytes = new byte[buf.readableBytes()];
            buf.readBytes(bytes);
            return bytes;
        }
        finally {
            ReferenceCountUtil.safeRelease((Object)buf);
        }
    }
    
    static {
        DEFAULT = new StreamSerializer();
    }
}
