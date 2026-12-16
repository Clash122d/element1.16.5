// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.nbt;

import java.util.Map;
import org.by1337.blib.nbt.impl.CompoundTag;
import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;
import org.by1337.blib.nbt.impl.ListNBT;
import org.by1337.blib.nbt.impl.LongArrNBT;
import org.by1337.blib.nbt.impl.IntArrNBT;
import org.by1337.blib.nbt.impl.ByteArrNBT;
import org.by1337.blib.nbt.impl.StringNBT;
import org.by1337.blib.nbt.impl.ShortNBT;
import org.by1337.blib.nbt.impl.LongNBT;
import org.by1337.blib.nbt.impl.IntNBT;
import org.by1337.blib.nbt.impl.FloatNBT;
import org.by1337.blib.nbt.impl.DoubleNBT;
import org.by1337.blib.nbt.impl.ByteNBT;

public enum NbtType
{
    BYTE {
        @Override
        public void write(final NbtByteBuffer byteBuf, final NBT nbt) {
            byteBuf.writeByte(((ByteNBT)nbt).getValue());
        }
        
        @Override
        public NBT read(final NbtByteBuffer byteBuf) {
            return ByteNBT.valueOf(byteBuf.readByte());
        }
    }, 
    DOUBLE {
        @Override
        public void write(final NbtByteBuffer byteBuf, final NBT nbt) {
            byteBuf.writeDouble(((DoubleNBT)nbt).getValue());
        }
        
        @Override
        public NBT read(final NbtByteBuffer byteBuf) {
            return new DoubleNBT(byteBuf.readDouble());
        }
    }, 
    FLOAT {
        @Override
        public void write(final NbtByteBuffer byteBuf, final NBT nbt) {
            byteBuf.writeFloat(((FloatNBT)nbt).getValue());
        }
        
        @Override
        public NBT read(final NbtByteBuffer byteBuf) {
            return new FloatNBT(byteBuf.readFloat());
        }
    }, 
    INT {
        @Override
        public void write(final NbtByteBuffer byteBuf, final NBT nbt) {
            byteBuf.writeVarInt(((IntNBT)nbt).getValue());
        }
        
        @Override
        public NBT read(final NbtByteBuffer byteBuf) {
            return IntNBT.valueOf(byteBuf.readVarInt());
        }
    }, 
    LONG {
        @Override
        public void write(final NbtByteBuffer byteBuf, final NBT nbt) {
            byteBuf.writeVarLong(((LongNBT)nbt).getValue());
        }
        
        @Override
        public NBT read(final NbtByteBuffer byteBuf) {
            return LongNBT.valueOf(byteBuf.readVarLong());
        }
    }, 
    SHORT {
        @Override
        public void write(final NbtByteBuffer byteBuf, final NBT nbt) {
            byteBuf.writeShort(((ShortNBT)nbt).getValue());
        }
        
        @Override
        public NBT read(final NbtByteBuffer byteBuf) {
            return ShortNBT.valueOf(byteBuf.readShort());
        }
    }, 
    STRING {
        @Override
        public void write(final NbtByteBuffer byteBuf, final NBT nbt) {
            byteBuf.writeUtf(((StringNBT)nbt).getValue());
        }
        
        @Override
        public NBT read(final NbtByteBuffer byteBuf) {
            return new StringNBT(byteBuf.readUtf());
        }
    }, 
    BYTE_ARR {
        @Override
        public void write(final NbtByteBuffer byteBuf, final NBT nbt) {
            final ByteArrNBT byteArrNBT = (ByteArrNBT)nbt;
            byteBuf.writeVarInt(byteArrNBT.getValue().length);
            for (final Byte b : byteArrNBT.getValue()) {
                byteBuf.writeByte(b);
            }
        }
        
        @Override
        public NBT read(final NbtByteBuffer byteBuf) {
            final int len = byteBuf.readVarInt();
            final byte[] arr = new byte[len];
            for (int i = 0; i < len; ++i) {
                arr[i] = byteBuf.readByte();
            }
            return new ByteArrNBT(arr);
        }
    }, 
    INT_ARR {
        @Override
        public void write(final NbtByteBuffer byteBuf, final NBT nbt) {
            final IntArrNBT intArrNBT = (IntArrNBT)nbt;
            byteBuf.writeVarInt(intArrNBT.getValue().length);
            for (final Integer b : intArrNBT.getValue()) {
                byteBuf.writeVarInt(b);
            }
        }
        
        @Override
        public NBT read(final NbtByteBuffer byteBuf) {
            final int len = byteBuf.readVarInt();
            final int[] arr = new int[len];
            for (int i = 0; i < len; ++i) {
                arr[i] = byteBuf.readVarInt();
            }
            return new IntArrNBT(arr);
        }
    }, 
    LONG_ARR {
        @Override
        public void write(final NbtByteBuffer byteBuf, final NBT nbt) {
            final LongArrNBT longArrNBT = (LongArrNBT)nbt;
            byteBuf.writeVarInt(longArrNBT.getValue().length);
            for (final Long b : longArrNBT.getValue()) {
                byteBuf.writeVarLong(b);
            }
        }
        
        @Override
        public NBT read(final NbtByteBuffer byteBuf) {
            final int len = byteBuf.readVarInt();
            final long[] arr = new long[len];
            for (int i = 0; i < len; ++i) {
                arr[i] = byteBuf.readVarLong();
            }
            return new LongArrNBT(arr);
        }
    }, 
    LIST {
        @Override
        public void write(final NbtByteBuffer byteBuf, final NBT nbt) {
            final ListNBT listNBT = (ListNBT)nbt;
            byteBuf.writeVarInt(listNBT.getList().size());
            for (final NBT nbt2 : listNBT.getList()) {
                byteBuf.writeByte(nbt2.getType().ordinal());
                nbt2.getType().write(byteBuf, nbt2);
            }
        }
        
        @Override
        public NBT read(final NbtByteBuffer byteBuf) {
            final int len = byteBuf.readVarInt();
            final List<NBT> list = new ArrayList<NBT>(len);
            for (int i = 0; i < len; ++i) {
                final byte id = byteBuf.readByte();
                final NbtType type = NbtType.values()[id];
                list.add(type.read(byteBuf));
            }
            return new ListNBT(list);
        }
    }, 
    COMPOUND {
        @Override
        public void write(final NbtByteBuffer byteBuf, final NBT nbt) {
            final CompoundTag compoundTag = (CompoundTag)nbt;
            byteBuf.writeVarInt(compoundTag.getTags().size());
            for (final Map.Entry<String, NBT> nbtEntry : compoundTag.getTags().entrySet()) {
                byteBuf.writeUtf(nbtEntry.getKey());
                final NBT nbt2 = nbtEntry.getValue();
                byteBuf.writeByte(nbt2.getType().ordinal());
                nbt2.getType().write(byteBuf, nbt2);
            }
        }
        
        @Override
        public NBT read(final NbtByteBuffer byteBuf) {
            final int len = byteBuf.readVarInt();
            final CompoundTag compoundTag = new CompoundTag();
            for (int i = 0; i < len; ++i) {
                final String name = byteBuf.readUtf();
                final byte id = byteBuf.readByte();
                final NbtType type = NbtType.values()[id];
                compoundTag.putTag(name, type.read(byteBuf));
            }
            return compoundTag;
        }
    };
    
    public abstract void write(final NbtByteBuffer p0, final NBT p1);
    
    public abstract NBT read(final NbtByteBuffer p0);
}
