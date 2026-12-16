// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mvstore.type;

import ru.elementcraft.commons.__libraries__.h2.mvstore.DataUtils;
import java.nio.ByteBuffer;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.h2.mvstore.WriteBuffer;
import java.util.HashMap;
import java.util.Map;

public final class MetaType<D> extends BasicDataType<DataType<?>>
{
    private final D database;
    private final Thread.UncaughtExceptionHandler exceptionHandler;
    private final Map<String, Object> cache;
    
    public MetaType(final D database, final Thread.UncaughtExceptionHandler exceptionHandler) {
        this.cache = new HashMap<String, Object>();
        this.database = database;
        this.exceptionHandler = exceptionHandler;
    }
    
    @Override
    public int compare(final DataType<?> dataType, final DataType<?> dataType2) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public int getMemory(final DataType<?> dataType) {
        return 24;
    }
    
    @Override
    public void write(final WriteBuffer writeBuffer, final DataType<?> dataType) {
        Serializable s = dataType.getClass();
        StatefulDataType statefulDataType = null;
        if (dataType instanceof StatefulDataType) {
            statefulDataType = (StatefulDataType)dataType;
            final StatefulDataType.Factory factory = statefulDataType.getFactory();
            if (factory != null) {
                s = factory.getClass();
            }
        }
        final String name = ((Class)s).getName();
        final int length = name.length();
        writeBuffer.putVarInt(length).putStringData(name, length);
        if (statefulDataType != null) {
            statefulDataType.save(writeBuffer, this);
        }
    }
    
    @Override
    public DataType<?> read(final ByteBuffer byteBuffer) {
        final String string = DataUtils.readString(byteBuffer, DataUtils.readVarInt(byteBuffer));
        try {
            final Object value = this.cache.get(string);
            if (value != null) {
                if (value instanceof StatefulDataType.Factory) {
                    return ((StatefulDataType.Factory<D>)value).create(byteBuffer, this, this.database);
                }
                return (DataType<?>)value;
            }
            else {
                final Class<?> forName = Class.forName(string);
                boolean b = false;
                Object o;
                try {
                    o = forName.getDeclaredField("INSTANCE").get(null);
                    b = true;
                }
                catch (final ReflectiveOperationException | NullPointerException ex) {
                    o = forName.getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
                }
                if (o instanceof StatefulDataType.Factory) {
                    final StatefulDataType.Factory factory = (StatefulDataType.Factory)o;
                    this.cache.put(string, factory);
                    return factory.create(byteBuffer, this, this.database);
                }
                if (b) {
                    this.cache.put(string, o);
                }
                return (DataType<?>)o;
            }
        }
        catch (final ReflectiveOperationException | SecurityException | IllegalArgumentException cause) {
            if (this.exceptionHandler != null) {
                this.exceptionHandler.uncaughtException(Thread.currentThread(), (Throwable)cause);
            }
            throw new RuntimeException((Throwable)cause);
        }
    }
    
    @Override
    public DataType<?>[] createStorage(final int n) {
        return new DataType[n];
    }
}
