// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.nbt;

import java.util.Collections;
import java.util.HashMap;
import org.by1337.blib.nbt.impl.LongArrNBT;
import org.by1337.blib.nbt.impl.IntArrNBT;
import java.util.Iterator;
import java.util.List;
import org.by1337.blib.nbt.impl.ListNBT;
import org.by1337.blib.nbt.impl.StringNBT;
import org.by1337.blib.nbt.impl.ByteArrNBT;
import org.by1337.blib.nbt.impl.DoubleNBT;
import org.by1337.blib.nbt.impl.FloatNBT;
import org.by1337.blib.nbt.impl.LongNBT;
import org.by1337.blib.nbt.impl.IntNBT;
import org.by1337.blib.nbt.impl.ShortNBT;
import org.by1337.blib.nbt.impl.ByteNBT;
import java.util.Map;
import org.jetbrains.annotations.Nullable;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.BufferedInputStream;
import java.util.zip.GZIPInputStream;
import java.io.InputStream;
import java.io.FileInputStream;
import org.by1337.blib.nbt.impl.CompoundTag;
import java.io.DataOutputStream;
import java.io.BufferedOutputStream;
import java.util.zip.GZIPOutputStream;
import java.io.OutputStream;
import java.io.FileOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.DataOutput;

public class MojangNbtReader
{
    public static void write(final NBT nbt, final DataOutput output) throws IOException {
        writeUnnamedTag(nbt, output);
    }
    
    public static void writeCompressed(final NBT nbt, final File file) throws IOException {
        try (final OutputStream var2 = new FileOutputStream(file)) {
            writeCompressed(nbt, var2);
        }
    }
    
    public static void writeCompressed(final NBT nbt, final OutputStream outputStream) throws IOException {
        try (final DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(new GZIPOutputStream(outputStream)))) {
            writeUnnamedTag(nbt, dataOutputStream);
        }
    }
    
    private static void writeUnnamedTag(final NBT nbt, final DataOutput output) throws IOException {
        final MojangNBTSerializer type = MojangNBTSerializer.BLIB_TYPE_TO_MOJANG.get(nbt.getType());
        if (type == null) {
            output.writeByte(0);
            return;
        }
        output.writeByte(type.mojangId);
        output.writeUTF("");
        type.write(output, nbt);
    }
    
    public static CompoundTag readCompressed(final File file) throws IOException {
        try (final InputStream inputStream = new FileInputStream(file)) {
            return readCompressed(inputStream);
        }
    }
    
    public static CompoundTag readCompressed(final InputStream inputStream) throws IOException {
        try (final DataInputStream dataInputStream = new DataInputStream(new BufferedInputStream(new GZIPInputStream(inputStream)))) {
            return read(dataInputStream);
        }
    }
    
    public static CompoundTag read(final DataInput input) throws IOException {
        final NBT nbt = readUnnamedTag(input);
        if (nbt instanceof final CompoundTag compoundTag) {
            return compoundTag;
        }
        throw new IOException("Root tag must be a named compound tag");
    }
    
    @Nullable
    public static NBT readUnnamedTag(final DataInput input) throws IOException {
        final int type = input.readByte();
        if (type == 0) {
            return null;
        }
        input.readUTF();
        return MojangNBTSerializer.LOOKUP_BY_ID.get(type).read(input);
    }
    
    public enum MojangNBTSerializer
    {
        TAG_BYTE(1) {
            @Override
            public NBT read(final DataInput input) throws IOException {
                return ByteNBT.valueOf(input.readByte());
            }
            
            @Override
            public void write(final DataOutput output, final NBT nbt) throws IOException {
                output.write(((ByteNBT)nbt).getValue());
            }
        }, 
        TAG_SHORT(2) {
            @Override
            public NBT read(final DataInput input) throws IOException {
                return ShortNBT.valueOf(input.readShort());
            }
            
            @Override
            public void write(final DataOutput output, final NBT nbt) throws IOException {
                output.writeShort(((ShortNBT)nbt).getValue());
            }
        }, 
        TAG_INT(3) {
            @Override
            public NBT read(final DataInput input) throws IOException {
                return IntNBT.valueOf(input.readInt());
            }
            
            @Override
            public void write(final DataOutput output, final NBT nbt) throws IOException {
                output.writeInt(((IntNBT)nbt).getValue());
            }
        }, 
        TAG_LONG(4) {
            @Override
            public NBT read(final DataInput input) throws IOException {
                return LongNBT.valueOf(input.readLong());
            }
            
            @Override
            public void write(final DataOutput output, final NBT nbt) throws IOException {
                output.writeLong(((LongNBT)nbt).getValue());
            }
        }, 
        TAG_FLOAT(5) {
            @Override
            public NBT read(final DataInput input) throws IOException {
                return new FloatNBT(input.readFloat());
            }
            
            @Override
            public void write(final DataOutput output, final NBT nbt) throws IOException {
                output.writeFloat(((FloatNBT)nbt).getValue());
            }
        }, 
        TAG_DOUBLE(6) {
            @Override
            public NBT read(final DataInput input) throws IOException {
                return new DoubleNBT(input.readDouble());
            }
            
            @Override
            public void write(final DataOutput output, final NBT nbt) throws IOException {
                output.writeDouble(((DoubleNBT)nbt).getValue());
            }
        }, 
        TAG_BYTE_ARRAY(7) {
            @Override
            public NBT read(final DataInput input) throws IOException {
                final byte[] arr = new byte[input.readInt()];
                input.readFully(arr);
                return new ByteArrNBT(arr);
            }
            
            @Override
            public void write(final DataOutput output, final NBT nbt) throws IOException {
                final ByteArrNBT arr = (ByteArrNBT)nbt;
                output.writeInt(arr.getValue().length);
                output.write(arr.getValue());
            }
        }, 
        TAG_STRING(8) {
            @Override
            public NBT read(final DataInput input) throws IOException {
                return new StringNBT(input.readUTF());
            }
            
            @Override
            public void write(final DataOutput output, final NBT nbt) throws IOException {
                output.writeUTF(((StringNBT)nbt).getValue());
            }
        }, 
        TAG_LIST(9) {
            @Override
            public NBT read(final DataInput input) throws IOException {
                final int type = input.readByte();
                final ListNBT list = new ListNBT();
                if (type == 0) {
                    input.readInt();
                    return list;
                }
                int i;
                for (int size = i = input.readInt(); i > 0; --i) {
                    list.add(MojangNBTSerializer.LOOKUP_BY_ID.get(type).read(input));
                }
                return list;
            }
            
            @Override
            public void write(final DataOutput output, final NBT nbt) throws IOException {
                final List<NBT> list = ((ListNBT)nbt).getList();
                if (list.isEmpty()) {
                    output.writeByte(0);
                }
                else {
                    final NBT n = list.get(0);
                    output.writeByte(MojangNBTSerializer.BLIB_TYPE_TO_MOJANG.get(n.getType()).mojangId);
                }
                output.writeInt(list.size());
                for (final NBT nbt2 : list) {
                    MojangNBTSerializer.BLIB_TYPE_TO_MOJANG.get(nbt2.getType()).write(output, nbt2);
                }
            }
        }, 
        TAG_COMPOUND(10) {
            @Override
            public NBT read(final DataInput input) throws IOException {
                final CompoundTag compoundTag = new CompoundTag();
                int id;
                while ((id = input.readByte()) != 0) {
                    final String name = input.readUTF();
                    final NBT nbt = MojangNBTSerializer.LOOKUP_BY_ID.get(id).read(input);
                    compoundTag.putTag(name, nbt);
                }
                return compoundTag;
            }
            
            @Override
            public void write(final DataOutput output, final NBT nbt) throws IOException {
                final CompoundTag compoundTag = (CompoundTag)nbt;
                for (final Map.Entry<String, NBT> entry : compoundTag.getTags().entrySet()) {
                    final NBT nbt2 = entry.getValue();
                    final String name = entry.getKey();
                    final int nbtId = MojangNBTSerializer.BLIB_TYPE_TO_MOJANG.get(nbt2.getType()).mojangId;
                    output.writeByte(nbtId);
                    if (nbtId != 0) {
                        output.writeUTF(name);
                        MojangNBTSerializer.LOOKUP_BY_ID.get(nbtId).write(output, nbt2);
                    }
                }
                output.writeByte(0);
            }
        }, 
        TAG_INT_ARRAY(11) {
            @Override
            public NBT read(final DataInput input) throws IOException {
                final int[] arr = new int[input.readInt()];
                for (int i = 0; i < arr.length; ++i) {
                    arr[i] = input.readInt();
                }
                return new IntArrNBT(arr);
            }
            
            @Override
            public void write(final DataOutput output, final NBT nbt) throws IOException {
                final IntArrNBT arr = (IntArrNBT)nbt;
                output.writeInt(arr.getValue().length);
                for (final int i : arr.getValue()) {
                    output.writeInt(i);
                }
            }
        }, 
        TAG_LONG_ARRAY(12) {
            @Override
            public NBT read(final DataInput input) throws IOException {
                final long[] arr = new long[input.readInt()];
                for (int i = 0; i < arr.length; ++i) {
                    arr[i] = input.readLong();
                }
                return new LongArrNBT(arr);
            }
            
            @Override
            public void write(final DataOutput output, final NBT nbt) throws IOException {
                final LongArrNBT arr = (LongArrNBT)nbt;
                output.writeInt(arr.getValue().length);
                for (final long i : arr.getValue()) {
                    output.writeLong(i);
                }
            }
        };
        
        private final int mojangId;
        private static final Map<MojangNBTSerializer, NbtType> MOJANG_TYPE_TO_BLIB_TYPE;
        private static final Map<NbtType, MojangNBTSerializer> BLIB_TYPE_TO_MOJANG;
        private static final Map<Integer, MojangNBTSerializer> LOOKUP_BY_ID;
        
        private MojangNBTSerializer(final int mojangId) {
            this.mojangId = mojangId;
        }
        
        public int getMojangId() {
            return this.mojangId;
        }
        
        public static MojangNBTSerializer getMojangTypeByNbtType(final NbtType nbtType) {
            return MojangNBTSerializer.BLIB_TYPE_TO_MOJANG.get(nbtType);
        }
        
        public abstract NBT read(final DataInput p0) throws IOException;
        
        public abstract void write(final DataOutput p0, final NBT p1) throws IOException;
        
        static {
            final Map<MojangNBTSerializer, NbtType> mojang_type_to_blib_type_tmp = new HashMap<MojangNBTSerializer, NbtType>();
            final Map<NbtType, MojangNBTSerializer> blib_type_to_mojang_tmp = new HashMap<NbtType, MojangNBTSerializer>();
            mojang_type_to_blib_type_tmp.put(MojangNBTSerializer.TAG_BYTE, NbtType.BYTE);
            blib_type_to_mojang_tmp.put(NbtType.BYTE, MojangNBTSerializer.TAG_BYTE);
            mojang_type_to_blib_type_tmp.put(MojangNBTSerializer.TAG_DOUBLE, NbtType.DOUBLE);
            blib_type_to_mojang_tmp.put(NbtType.DOUBLE, MojangNBTSerializer.TAG_DOUBLE);
            mojang_type_to_blib_type_tmp.put(MojangNBTSerializer.TAG_FLOAT, NbtType.FLOAT);
            blib_type_to_mojang_tmp.put(NbtType.FLOAT, MojangNBTSerializer.TAG_FLOAT);
            mojang_type_to_blib_type_tmp.put(MojangNBTSerializer.TAG_INT, NbtType.INT);
            blib_type_to_mojang_tmp.put(NbtType.INT, MojangNBTSerializer.TAG_INT);
            mojang_type_to_blib_type_tmp.put(MojangNBTSerializer.TAG_LONG, NbtType.LONG);
            blib_type_to_mojang_tmp.put(NbtType.LONG, MojangNBTSerializer.TAG_LONG);
            mojang_type_to_blib_type_tmp.put(MojangNBTSerializer.TAG_SHORT, NbtType.SHORT);
            blib_type_to_mojang_tmp.put(NbtType.SHORT, MojangNBTSerializer.TAG_SHORT);
            mojang_type_to_blib_type_tmp.put(MojangNBTSerializer.TAG_STRING, NbtType.STRING);
            blib_type_to_mojang_tmp.put(NbtType.STRING, MojangNBTSerializer.TAG_STRING);
            mojang_type_to_blib_type_tmp.put(MojangNBTSerializer.TAG_BYTE_ARRAY, NbtType.BYTE_ARR);
            blib_type_to_mojang_tmp.put(NbtType.BYTE_ARR, MojangNBTSerializer.TAG_BYTE_ARRAY);
            mojang_type_to_blib_type_tmp.put(MojangNBTSerializer.TAG_INT_ARRAY, NbtType.INT_ARR);
            blib_type_to_mojang_tmp.put(NbtType.INT_ARR, MojangNBTSerializer.TAG_INT_ARRAY);
            mojang_type_to_blib_type_tmp.put(MojangNBTSerializer.TAG_LONG_ARRAY, NbtType.LONG_ARR);
            blib_type_to_mojang_tmp.put(NbtType.LONG_ARR, MojangNBTSerializer.TAG_LONG_ARRAY);
            mojang_type_to_blib_type_tmp.put(MojangNBTSerializer.TAG_LIST, NbtType.LIST);
            blib_type_to_mojang_tmp.put(NbtType.LIST, MojangNBTSerializer.TAG_LIST);
            mojang_type_to_blib_type_tmp.put(MojangNBTSerializer.TAG_COMPOUND, NbtType.COMPOUND);
            blib_type_to_mojang_tmp.put(NbtType.COMPOUND, MojangNBTSerializer.TAG_COMPOUND);
            final Map<Integer, MojangNBTSerializer> lookup_by_id_tmp = new HashMap<Integer, MojangNBTSerializer>();
            for (final MojangNBTSerializer value : values()) {
                lookup_by_id_tmp.put(value.mojangId, value);
            }
            MOJANG_TYPE_TO_BLIB_TYPE = Collections.unmodifiableMap((Map<? extends MojangNBTSerializer, ? extends NbtType>)mojang_type_to_blib_type_tmp);
            BLIB_TYPE_TO_MOJANG = Collections.unmodifiableMap((Map<? extends NbtType, ? extends MojangNBTSerializer>)blib_type_to_mojang_tmp);
            LOOKUP_BY_ID = Collections.unmodifiableMap((Map<? extends Integer, ? extends MojangNBTSerializer>)lookup_by_id_tmp);
        }
    }
}
