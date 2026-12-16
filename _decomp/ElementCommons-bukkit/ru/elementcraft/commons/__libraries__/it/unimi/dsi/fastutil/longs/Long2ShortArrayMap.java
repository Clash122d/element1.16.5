// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.ShortSpliterators;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.ShortSpliterator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.ShortConsumer;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.ShortIterator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.AbstractShortCollection;
import java.util.function.LongConsumer;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectSpliterators;
import java.util.Spliterator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectSpliterator;
import java.util.function.Consumer;
import java.util.NoSuchElementException;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.AbstractObjectSet;
import java.util.Set;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectSet;
import java.io.ObjectInputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.Iterator;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectIterator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.ShortArrays;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.ShortCollection;
import java.io.Serializable;

public class Long2ShortArrayMap extends AbstractLong2ShortMap implements Serializable, Cloneable
{
    private static final long serialVersionUID = 1L;
    protected transient long[] key;
    protected transient short[] value;
    protected int size;
    protected transient Long2ShortMap.FastEntrySet entries;
    protected transient LongSet keys;
    protected transient ShortCollection values;
    
    public Long2ShortArrayMap(final long[] key, final short[] value) {
        this.key = key;
        this.value = value;
        this.size = key.length;
        if (key.length != value.length) {
            throw new IllegalArgumentException("Keys and values have different lengths (" + key.length + ", " + value.length + ")");
        }
    }
    
    public Long2ShortArrayMap() {
        this.key = LongArrays.EMPTY_ARRAY;
        this.value = ShortArrays.EMPTY_ARRAY;
    }
    
    public Long2ShortArrayMap(final int capacity) {
        this.key = new long[capacity];
        this.value = new short[capacity];
    }
    
    public Long2ShortArrayMap(final Long2ShortMap m) {
        this(m.size());
        int i = 0;
        for (final Long2ShortMap.Entry e : m.long2ShortEntrySet()) {
            this.key[i] = e.getLongKey();
            this.value[i] = e.getShortValue();
            ++i;
        }
        this.size = i;
    }
    
    public Long2ShortArrayMap(final Map<? extends Long, ? extends Short> m) {
        this(m.size());
        int i = 0;
        for (final Map.Entry<? extends Long, ? extends Short> e : m.entrySet()) {
            this.key[i] = (long)e.getKey();
            this.value[i] = (short)e.getValue();
            ++i;
        }
        this.size = i;
    }
    
    public Long2ShortArrayMap(final long[] key, final short[] value, final int size) {
        this.key = key;
        this.value = value;
        this.size = size;
        if (key.length != value.length) {
            throw new IllegalArgumentException("Keys and values have different lengths (" + key.length + ", " + value.length + ")");
        }
        if (size > key.length) {
            throw new IllegalArgumentException("The provided size (" + size + ") is larger than or equal to the backing-arrays size (" + key.length + ")");
        }
    }
    
    @Override
    public Long2ShortMap.FastEntrySet long2ShortEntrySet() {
        if (this.entries == null) {
            this.entries = new EntrySet();
        }
        return this.entries;
    }
    
    private int findKey(final long k) {
        final long[] key = this.key;
        int i = this.size;
        while (i-- != 0) {
            if (key[i] == k) {
                return i;
            }
        }
        return -1;
    }
    
    @Override
    public short get(final long k) {
        final long[] key = this.key;
        int i = this.size;
        while (i-- != 0) {
            if (key[i] == k) {
                return this.value[i];
            }
        }
        return this.defRetValue;
    }
    
    @Override
    public int size() {
        return this.size;
    }
    
    @Override
    public void clear() {
        this.size = 0;
    }
    
    @Override
    public boolean containsKey(final long k) {
        return this.findKey(k) != -1;
    }
    
    @Override
    public boolean containsValue(final short v) {
        int i = this.size;
        while (i-- != 0) {
            if (this.value[i] == v) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean isEmpty() {
        return this.size == 0;
    }
    
    @Override
    public short put(final long k, final short v) {
        final int oldKey = this.findKey(k);
        if (oldKey != -1) {
            final short oldValue = this.value[oldKey];
            this.value[oldKey] = v;
            return oldValue;
        }
        if (this.size == this.key.length) {
            final long[] newKey = new long[(this.size == 0) ? 2 : (this.size * 2)];
            final short[] newValue = new short[(this.size == 0) ? 2 : (this.size * 2)];
            int i = this.size;
            while (i-- != 0) {
                newKey[i] = this.key[i];
                newValue[i] = this.value[i];
            }
            this.key = newKey;
            this.value = newValue;
        }
        this.key[this.size] = k;
        this.value[this.size] = v;
        ++this.size;
        return this.defRetValue;
    }
    
    @Override
    public short remove(final long k) {
        final int oldPos = this.findKey(k);
        if (oldPos == -1) {
            return this.defRetValue;
        }
        final short oldValue = this.value[oldPos];
        final int tail = this.size - oldPos - 1;
        System.arraycopy(this.key, oldPos + 1, this.key, oldPos, tail);
        System.arraycopy(this.value, oldPos + 1, this.value, oldPos, tail);
        --this.size;
        return oldValue;
    }
    
    @Override
    public LongSet keySet() {
        if (this.keys == null) {
            this.keys = new KeySet();
        }
        return this.keys;
    }
    
    @Override
    public ShortCollection values() {
        if (this.values == null) {
            this.values = new ValuesCollection();
        }
        return this.values;
    }
    
    public Long2ShortArrayMap clone() {
        Long2ShortArrayMap c;
        try {
            c = (Long2ShortArrayMap)super.clone();
        }
        catch (final CloneNotSupportedException cantHappen) {
            throw new InternalError();
        }
        c.key = this.key.clone();
        c.value = this.value.clone();
        c.entries = null;
        c.keys = null;
        c.values = null;
        return c;
    }
    
    private void writeObject(final ObjectOutputStream s) throws IOException {
        s.defaultWriteObject();
        for (int i = 0, max = this.size; i < max; ++i) {
            s.writeLong(this.key[i]);
            s.writeShort(this.value[i]);
        }
    }
    
    private void readObject(final ObjectInputStream s) throws IOException, ClassNotFoundException {
        s.defaultReadObject();
        this.key = new long[this.size];
        this.value = new short[this.size];
        for (int i = 0; i < this.size; ++i) {
            this.key[i] = s.readLong();
            this.value[i] = s.readShort();
        }
    }
    
    private final class EntrySet extends AbstractObjectSet<Long2ShortMap.Entry> implements Long2ShortMap.FastEntrySet
    {
        @Override
        public ObjectIterator<Long2ShortMap.Entry> iterator() {
            return new ObjectIterator<Long2ShortMap.Entry>() {
                int curr = -1;
                int next = 0;
                
                @Override
                public boolean hasNext() {
                    return this.next < Long2ShortArrayMap.this.size;
                }
                
                @Override
                public Long2ShortMap.Entry next() {
                    if (!this.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    final long[] key = Long2ShortArrayMap.this.key;
                    final int next = this.next;
                    this.curr = next;
                    return new BasicEntry(key[next], Long2ShortArrayMap.this.value[this.next++]);
                }
                
                @Override
                public void remove() {
                    if (this.curr == -1) {
                        throw new IllegalStateException();
                    }
                    this.curr = -1;
                    final int tail = Long2ShortArrayMap.this.size-- - this.next--;
                    System.arraycopy(Long2ShortArrayMap.this.key, this.next + 1, Long2ShortArrayMap.this.key, this.next, tail);
                    System.arraycopy(Long2ShortArrayMap.this.value, this.next + 1, Long2ShortArrayMap.this.value, this.next, tail);
                }
                
                @Override
                public void forEachRemaining(final Consumer<? super Long2ShortMap.Entry> action) {
                    final int max = Long2ShortArrayMap.this.size;
                    while (this.next < max) {
                        final long[] key = Long2ShortArrayMap.this.key;
                        final int next = this.next;
                        this.curr = next;
                        action.accept(new BasicEntry(key[next], Long2ShortArrayMap.this.value[this.next++]));
                    }
                }
            };
        }
        
        @Override
        public ObjectIterator<Long2ShortMap.Entry> fastIterator() {
            return new ObjectIterator<Long2ShortMap.Entry>() {
                int next = 0;
                int curr = -1;
                final BasicEntry entry = new BasicEntry();
                
                @Override
                public boolean hasNext() {
                    return this.next < Long2ShortArrayMap.this.size;
                }
                
                @Override
                public Long2ShortMap.Entry next() {
                    if (!this.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    final BasicEntry entry = this.entry;
                    final long[] key = Long2ShortArrayMap.this.key;
                    final int next = this.next;
                    this.curr = next;
                    entry.key = key[next];
                    this.entry.value = Long2ShortArrayMap.this.value[this.next++];
                    return this.entry;
                }
                
                @Override
                public void remove() {
                    if (this.curr == -1) {
                        throw new IllegalStateException();
                    }
                    this.curr = -1;
                    final int tail = Long2ShortArrayMap.this.size-- - this.next--;
                    System.arraycopy(Long2ShortArrayMap.this.key, this.next + 1, Long2ShortArrayMap.this.key, this.next, tail);
                    System.arraycopy(Long2ShortArrayMap.this.value, this.next + 1, Long2ShortArrayMap.this.value, this.next, tail);
                }
                
                @Override
                public void forEachRemaining(final Consumer<? super Long2ShortMap.Entry> action) {
                    final int max = Long2ShortArrayMap.this.size;
                    while (this.next < max) {
                        final BasicEntry entry = this.entry;
                        final long[] key = Long2ShortArrayMap.this.key;
                        final int next = this.next;
                        this.curr = next;
                        entry.key = key[next];
                        this.entry.value = Long2ShortArrayMap.this.value[this.next++];
                        action.accept(this.entry);
                    }
                }
            };
        }
        
        @Override
        public ObjectSpliterator<Long2ShortMap.Entry> spliterator() {
            return new EntrySetSpliterator(0, Long2ShortArrayMap.this.size);
        }
        
        @Override
        public void forEach(final Consumer<? super Long2ShortMap.Entry> action) {
            for (int i = 0, max = Long2ShortArrayMap.this.size; i < max; ++i) {
                action.accept(new BasicEntry(Long2ShortArrayMap.this.key[i], Long2ShortArrayMap.this.value[i]));
            }
        }
        
        @Override
        public void fastForEach(final Consumer<? super Long2ShortMap.Entry> action) {
            final BasicEntry entry = new BasicEntry();
            for (int i = 0, max = Long2ShortArrayMap.this.size; i < max; ++i) {
                entry.key = Long2ShortArrayMap.this.key[i];
                entry.value = Long2ShortArrayMap.this.value[i];
                action.accept(entry);
            }
        }
        
        @Override
        public int size() {
            return Long2ShortArrayMap.this.size;
        }
        
        @Override
        public boolean contains(final Object o) {
            if (!(o instanceof Map.Entry)) {
                return false;
            }
            final Map.Entry<?, ?> e = (Map.Entry<?, ?>)o;
            if (e.getKey() == null || !(e.getKey() instanceof Long)) {
                return false;
            }
            if (e.getValue() == null || !(e.getValue() instanceof Short)) {
                return false;
            }
            final long k = (long)e.getKey();
            return Long2ShortArrayMap.this.containsKey(k) && Long2ShortArrayMap.this.get(k) == (short)e.getValue();
        }
        
        @Override
        public boolean remove(final Object o) {
            if (!(o instanceof Map.Entry)) {
                return false;
            }
            final Map.Entry<?, ?> e = (Map.Entry<?, ?>)o;
            if (e.getKey() == null || !(e.getKey() instanceof Long)) {
                return false;
            }
            if (e.getValue() == null || !(e.getValue() instanceof Short)) {
                return false;
            }
            final long k = (long)e.getKey();
            final short v = (short)e.getValue();
            final int oldPos = Long2ShortArrayMap.this.findKey(k);
            if (oldPos == -1 || v != Long2ShortArrayMap.this.value[oldPos]) {
                return false;
            }
            final int tail = Long2ShortArrayMap.this.size - oldPos - 1;
            System.arraycopy(Long2ShortArrayMap.this.key, oldPos + 1, Long2ShortArrayMap.this.key, oldPos, tail);
            System.arraycopy(Long2ShortArrayMap.this.value, oldPos + 1, Long2ShortArrayMap.this.value, oldPos, tail);
            final Long2ShortArrayMap this$0 = Long2ShortArrayMap.this;
            --this$0.size;
            return true;
        }
        
        final class EntrySetSpliterator extends ObjectSpliterators.EarlyBindingSizeIndexBasedSpliterator<Long2ShortMap.Entry> implements ObjectSpliterator<Long2ShortMap.Entry>
        {
            EntrySetSpliterator(final int pos, final int maxPos) {
                super(pos, maxPos);
            }
            
            @Override
            public int characteristics() {
                return 16465;
            }
            
            @Override
            protected final Long2ShortMap.Entry get(final int location) {
                return new BasicEntry(Long2ShortArrayMap.this.key[location], Long2ShortArrayMap.this.value[location]);
            }
            
            @Override
            protected final EntrySetSpliterator makeForSplit(final int pos, final int maxPos) {
                return new EntrySetSpliterator(pos, maxPos);
            }
        }
    }
    
    private final class KeySet extends AbstractLongSet
    {
        @Override
        public boolean contains(final long k) {
            return Long2ShortArrayMap.this.findKey(k) != -1;
        }
        
        @Override
        public boolean remove(final long k) {
            final int oldPos = Long2ShortArrayMap.this.findKey(k);
            if (oldPos == -1) {
                return false;
            }
            final int tail = Long2ShortArrayMap.this.size - oldPos - 1;
            System.arraycopy(Long2ShortArrayMap.this.key, oldPos + 1, Long2ShortArrayMap.this.key, oldPos, tail);
            System.arraycopy(Long2ShortArrayMap.this.value, oldPos + 1, Long2ShortArrayMap.this.value, oldPos, tail);
            final Long2ShortArrayMap this$0 = Long2ShortArrayMap.this;
            --this$0.size;
            return true;
        }
        
        @Override
        public LongIterator iterator() {
            return new LongIterator() {
                int pos = 0;
                
                @Override
                public boolean hasNext() {
                    return this.pos < Long2ShortArrayMap.this.size;
                }
                
                @Override
                public long nextLong() {
                    if (!this.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    return Long2ShortArrayMap.this.key[this.pos++];
                }
                
                @Override
                public void remove() {
                    if (this.pos == 0) {
                        throw new IllegalStateException();
                    }
                    final int tail = Long2ShortArrayMap.this.size - this.pos;
                    System.arraycopy(Long2ShortArrayMap.this.key, this.pos, Long2ShortArrayMap.this.key, this.pos - 1, tail);
                    System.arraycopy(Long2ShortArrayMap.this.value, this.pos, Long2ShortArrayMap.this.value, this.pos - 1, tail);
                    final Long2ShortArrayMap this$0 = Long2ShortArrayMap.this;
                    --this$0.size;
                    --this.pos;
                }
                
                @Override
                public void forEachRemaining(final LongConsumer action) {
                    final int max = Long2ShortArrayMap.this.size;
                    while (this.pos < max) {
                        action.accept(Long2ShortArrayMap.this.key[this.pos++]);
                    }
                }
            };
        }
        
        @Override
        public LongSpliterator spliterator() {
            return new KeySetSpliterator(0, Long2ShortArrayMap.this.size);
        }
        
        @Override
        public void forEach(final LongConsumer action) {
            for (int i = 0, max = Long2ShortArrayMap.this.size; i < max; ++i) {
                action.accept(Long2ShortArrayMap.this.key[i]);
            }
        }
        
        @Override
        public int size() {
            return Long2ShortArrayMap.this.size;
        }
        
        @Override
        public void clear() {
            Long2ShortArrayMap.this.clear();
        }
        
        final class KeySetSpliterator extends LongSpliterators.EarlyBindingSizeIndexBasedSpliterator implements LongSpliterator
        {
            KeySetSpliterator(final int pos, final int maxPos) {
                super(pos, maxPos);
            }
            
            @Override
            public int characteristics() {
                return 16721;
            }
            
            @Override
            protected final long get(final int location) {
                return Long2ShortArrayMap.this.key[location];
            }
            
            @Override
            protected final KeySetSpliterator makeForSplit(final int pos, final int maxPos) {
                return new KeySetSpliterator(pos, maxPos);
            }
            
            @Override
            public void forEachRemaining(final LongConsumer action) {
                final int max = Long2ShortArrayMap.this.size;
                while (this.pos < max) {
                    action.accept(Long2ShortArrayMap.this.key[this.pos++]);
                }
            }
        }
    }
    
    private final class ValuesCollection extends AbstractShortCollection
    {
        @Override
        public boolean contains(final short v) {
            return Long2ShortArrayMap.this.containsValue(v);
        }
        
        @Override
        public ShortIterator iterator() {
            return new ShortIterator() {
                int pos = 0;
                
                @Override
                public boolean hasNext() {
                    return this.pos < Long2ShortArrayMap.this.size;
                }
                
                @Override
                public short nextShort() {
                    if (!this.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    return Long2ShortArrayMap.this.value[this.pos++];
                }
                
                @Override
                public void remove() {
                    if (this.pos == 0) {
                        throw new IllegalStateException();
                    }
                    final int tail = Long2ShortArrayMap.this.size - this.pos;
                    System.arraycopy(Long2ShortArrayMap.this.key, this.pos, Long2ShortArrayMap.this.key, this.pos - 1, tail);
                    System.arraycopy(Long2ShortArrayMap.this.value, this.pos, Long2ShortArrayMap.this.value, this.pos - 1, tail);
                    final Long2ShortArrayMap this$0 = Long2ShortArrayMap.this;
                    --this$0.size;
                    --this.pos;
                }
                
                @Override
                public void forEachRemaining(final ShortConsumer action) {
                    final int max = Long2ShortArrayMap.this.size;
                    while (this.pos < max) {
                        action.accept(Long2ShortArrayMap.this.value[this.pos++]);
                    }
                }
            };
        }
        
        @Override
        public ShortSpliterator spliterator() {
            return new ValuesSpliterator(0, Long2ShortArrayMap.this.size);
        }
        
        @Override
        public void forEach(final ShortConsumer action) {
            for (int i = 0, max = Long2ShortArrayMap.this.size; i < max; ++i) {
                action.accept(Long2ShortArrayMap.this.value[i]);
            }
        }
        
        @Override
        public int size() {
            return Long2ShortArrayMap.this.size;
        }
        
        @Override
        public void clear() {
            Long2ShortArrayMap.this.clear();
        }
        
        final class ValuesSpliterator extends ShortSpliterators.EarlyBindingSizeIndexBasedSpliterator implements ShortSpliterator
        {
            ValuesSpliterator(final int pos, final int maxPos) {
                super(pos, maxPos);
            }
            
            @Override
            public int characteristics() {
                return 16720;
            }
            
            @Override
            protected final short get(final int location) {
                return Long2ShortArrayMap.this.value[location];
            }
            
            @Override
            protected final ValuesSpliterator makeForSplit(final int pos, final int maxPos) {
                return new ValuesSpliterator(pos, maxPos);
            }
            
            @Override
            public void forEachRemaining(final ShortConsumer action) {
                final int max = Long2ShortArrayMap.this.size;
                while (this.pos < max) {
                    action.accept(Long2ShortArrayMap.this.value[this.pos++]);
                }
            }
        }
    }
}
