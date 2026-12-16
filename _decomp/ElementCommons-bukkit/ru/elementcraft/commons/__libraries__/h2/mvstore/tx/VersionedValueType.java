// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mvstore.tx;

import ru.elementcraft.commons.__libraries__.h2.mvstore.type.MetaType;
import ru.elementcraft.commons.__libraries__.h2.mvstore.WriteBuffer;
import ru.elementcraft.commons.__libraries__.h2.mvstore.DataUtils;
import java.nio.ByteBuffer;
import ru.elementcraft.commons.__libraries__.h2.mvstore.type.DataType;
import ru.elementcraft.commons.__libraries__.h2.mvstore.type.StatefulDataType;
import ru.elementcraft.commons.__libraries__.h2.value.VersionedValue;
import ru.elementcraft.commons.__libraries__.h2.mvstore.type.BasicDataType;

public class VersionedValueType<T, D> extends BasicDataType<VersionedValue<T>> implements StatefulDataType<D>
{
    private final DataType<T> valueType;
    private final Factory<D> factory;
    
    public VersionedValueType(final DataType<T> valueType) {
        this.factory = new Factory<D>();
        this.valueType = valueType;
    }
    
    @Override
    public VersionedValue<T>[] createStorage(final int n) {
        return new VersionedValue[n];
    }
    
    @Override
    public int getMemory(final VersionedValue<T> versionedValue) {
        if (versionedValue == null) {
            return 0;
        }
        int n = 48 + this.getValMemory(versionedValue.getCurrentValue());
        if (versionedValue.getOperationId() != 0L) {
            n += this.getValMemory(versionedValue.getCommittedValue());
        }
        return n;
    }
    
    private int getValMemory(final T t) {
        return (t == null) ? 0 : this.valueType.getMemory(t);
    }
    
    @Override
    public void read(final ByteBuffer byteBuffer, final Object o, final int n) {
        if (byteBuffer.get() == 0) {
            for (int i = 0; i < n; ++i) {
                this.cast(o)[i] = VersionedValueCommitted.getInstance(this.valueType.read(byteBuffer));
            }
        }
        else {
            for (int j = 0; j < n; ++j) {
                this.cast(o)[j] = this.read(byteBuffer);
            }
        }
    }
    
    @Override
    public VersionedValue<T> read(final ByteBuffer byteBuffer) {
        final long varLong = DataUtils.readVarLong(byteBuffer);
        if (varLong == 0L) {
            return VersionedValueCommitted.getInstance(this.valueType.read(byteBuffer));
        }
        final byte value = byteBuffer.get();
        return VersionedValueUncommitted.getInstance(varLong, (T)(((value & 0x1) != 0x0) ? this.valueType.read(byteBuffer) : null), (T)(((value & 0x2) != 0x0) ? this.valueType.read(byteBuffer) : null));
    }
    
    @Override
    public void write(final WriteBuffer writeBuffer, final Object o, final int n) {
        boolean b = true;
        for (int i = 0; i < n; ++i) {
            final VersionedValue versionedValue = this.cast(o)[i];
            if (versionedValue.getOperationId() != 0L || versionedValue.getCurrentValue() == null) {
                b = false;
            }
        }
        if (b) {
            writeBuffer.put((byte)0);
            for (int j = 0; j < n; ++j) {
                this.valueType.write(writeBuffer, (T)this.cast(o)[j].getCurrentValue());
            }
        }
        else {
            writeBuffer.put((byte)1);
            for (int k = 0; k < n; ++k) {
                this.write(writeBuffer, this.cast(o)[k]);
            }
        }
    }
    
    @Override
    public void write(final WriteBuffer writeBuffer, final VersionedValue<T> versionedValue) {
        final long operationId = versionedValue.getOperationId();
        writeBuffer.putVarLong(operationId);
        if (operationId == 0L) {
            this.valueType.write(writeBuffer, versionedValue.getCurrentValue());
        }
        else {
            final T committedValue = versionedValue.getCommittedValue();
            writeBuffer.put((byte)(((versionedValue.getCurrentValue() != null) ? 1 : 0) | ((committedValue == null) ? 0 : 2)));
            if (versionedValue.getCurrentValue() != null) {
                this.valueType.write(writeBuffer, versionedValue.getCurrentValue());
            }
            if (committedValue != null) {
                this.valueType.write(writeBuffer, committedValue);
            }
        }
    }
    
    @Override
    public boolean equals(final Object o) {
        return o == this || (o instanceof VersionedValueType && this.valueType.equals(((VersionedValueType)o).valueType));
    }
    
    @Override
    public int hashCode() {
        return super.hashCode() ^ this.valueType.hashCode();
    }
    
    @Override
    public void save(final WriteBuffer writeBuffer, final MetaType<D> metaType) {
        metaType.write(writeBuffer, this.valueType);
    }
    
    @Override
    public int compare(final VersionedValue<T> versionedValue, final VersionedValue<T> versionedValue2) {
        return this.valueType.compare(versionedValue.getCurrentValue(), versionedValue2.getCurrentValue());
    }
    
    @Override
    public Factory<D> getFactory() {
        return this.factory;
    }
    
    public static final class Factory<D> implements StatefulDataType.Factory<D>
    {
        @Override
        public DataType<?> create(final ByteBuffer byteBuffer, final MetaType<D> metaType, final D n) {
            return new VersionedValueType<Object, Object>(metaType.read(byteBuffer));
        }
    }
}
