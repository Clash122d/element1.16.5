// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mvstore.tx;

import ru.elementcraft.commons.__libraries__.h2.mvstore.DataUtils;
import java.nio.ByteBuffer;
import ru.elementcraft.commons.__libraries__.h2.mvstore.WriteBuffer;
import ru.elementcraft.commons.__libraries__.h2.mvstore.MVMap;
import ru.elementcraft.commons.__libraries__.h2.mvstore.type.BasicDataType;
import ru.elementcraft.commons.__libraries__.h2.value.VersionedValue;

final class Record<K, V>
{
    static final Record<?, ?> COMMIT_MARKER;
    final int mapId;
    final K key;
    final VersionedValue<V> oldValue;
    
    Record(final int mapId, final K key, final VersionedValue<V> oldValue) {
        this.mapId = mapId;
        this.key = key;
        this.oldValue = oldValue;
    }
    
    @Override
    public String toString() {
        return "mapId=" + this.mapId + ", key=" + this.key + ", value=" + this.oldValue;
    }
    
    static {
        COMMIT_MARKER = new Record<Object, Object>(-1, null, null);
    }
    
    static final class Type<K, V> extends BasicDataType<Record<K, V>>
    {
        private final TransactionStore transactionStore;
        
        Type(final TransactionStore transactionStore) {
            this.transactionStore = transactionStore;
        }
        
        @Override
        public int getMemory(final Record<K, V> record) {
            int n = 52;
            if (record.mapId >= 0) {
                final MVMap<Object, VersionedValue<Object>> map = this.transactionStore.getMap(record.mapId);
                n += map.getKeyType().getMemory(record.key) + map.getValueType().getMemory((VersionedValue<Object>)record.oldValue);
            }
            return n;
        }
        
        @Override
        public int compare(final Record<K, V> record, final Record<K, V> record2) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public void write(final WriteBuffer writeBuffer, final Record<K, V> record) {
            writeBuffer.putVarInt(record.mapId);
            if (record.mapId >= 0) {
                final MVMap<Object, VersionedValue<Object>> map = (MVMap<Object, VersionedValue<Object>>)this.transactionStore.getMap(record.mapId);
                map.getKeyType().write(writeBuffer, record.key);
                final VersionedValue<V> oldValue = record.oldValue;
                if (oldValue == null) {
                    writeBuffer.put((byte)0);
                }
                else {
                    writeBuffer.put((byte)1);
                    map.getValueType().write(writeBuffer, oldValue);
                }
            }
        }
        
        @Override
        public Record<K, V> read(final ByteBuffer byteBuffer) {
            final int varInt = DataUtils.readVarInt(byteBuffer);
            if (varInt < 0) {
                return (Record<K, V>)Record.COMMIT_MARKER;
            }
            final MVMap<Object, VersionedValue<Object>> map = this.transactionStore.getMap(varInt);
            final K read = map.getKeyType().read(byteBuffer);
            VersionedValue<Object> versionedValue = null;
            if (byteBuffer.get() == 1) {
                versionedValue = map.getValueType().read(byteBuffer);
            }
            return new Record<K, V>(varInt, read, versionedValue);
        }
        
        @Override
        public Record<K, V>[] createStorage(final int n) {
            return new Record[n];
        }
    }
}
