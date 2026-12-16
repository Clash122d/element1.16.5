// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans.BooleanSpliterators;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans.BooleanSpliterator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans.BooleanConsumer;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans.BooleanIterator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans.AbstractBooleanCollection;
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
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans.BooleanArrays;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans.BooleanCollection;
import java.io.Serializable;

public class Float2BooleanArrayMap extends AbstractFloat2BooleanMap implements Serializable, Cloneable
{
    private static final long serialVersionUID = 1L;
    protected transient float[] key;
    protected transient boolean[] value;
    protected int size;
    protected transient Float2BooleanMap.FastEntrySet entries;
    protected transient FloatSet keys;
    protected transient BooleanCollection values;
    
    public Float2BooleanArrayMap(final float[] key, final boolean[] value) {
        this.key = key;
        this.value = value;
        this.size = key.length;
        if (key.length != value.length) {
            throw new IllegalArgumentException("Keys and values have different lengths (" + key.length + ", " + value.length + ")");
        }
    }
    
    public Float2BooleanArrayMap() {
        this.key = FloatArrays.EMPTY_ARRAY;
        this.value = BooleanArrays.EMPTY_ARRAY;
    }
    
    public Float2BooleanArrayMap(final int capacity) {
        this.key = new float[capacity];
        this.value = new boolean[capacity];
    }
    
    public Float2BooleanArrayMap(final Float2BooleanMap m) {
        this(m.size());
        int i = 0;
        for (final Float2BooleanMap.Entry e : m.float2BooleanEntrySet()) {
            this.key[i] = e.getFloatKey();
            this.value[i] = e.getBooleanValue();
            ++i;
        }
        this.size = i;
    }
    
    public Float2BooleanArrayMap(final Map<? extends Float, ? extends Boolean> m) {
        this(m.size());
        int i = 0;
        for (final Map.Entry<? extends Float, ? extends Boolean> e : m.entrySet()) {
            this.key[i] = (float)e.getKey();
            this.value[i] = (boolean)e.getValue();
            ++i;
        }
        this.size = i;
    }
    
    public Float2BooleanArrayMap(final float[] key, final boolean[] value, final int size) {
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
    public Float2BooleanMap.FastEntrySet float2BooleanEntrySet() {
        if (this.entries == null) {
            this.entries = new EntrySet();
        }
        return this.entries;
    }
    
    private int findKey(final float k) {
        final float[] key = this.key;
        int i = this.size;
        while (i-- != 0) {
            if (Float.floatToIntBits(key[i]) == Float.floatToIntBits(k)) {
                return i;
            }
        }
        return -1;
    }
    
    @Override
    public boolean get(final float k) {
        final float[] key = this.key;
        int i = this.size;
        while (i-- != 0) {
            if (Float.floatToIntBits(key[i]) == Float.floatToIntBits(k)) {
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
    public boolean containsKey(final float k) {
        return this.findKey(k) != -1;
    }
    
    @Override
    public boolean containsValue(final boolean v) {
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
    public boolean put(final float k, final boolean v) {
        final int oldKey = this.findKey(k);
        if (oldKey != -1) {
            final boolean oldValue = this.value[oldKey];
            this.value[oldKey] = v;
            return oldValue;
        }
        if (this.size == this.key.length) {
            final float[] newKey = new float[(this.size == 0) ? 2 : (this.size * 2)];
            final boolean[] newValue = new boolean[(this.size == 0) ? 2 : (this.size * 2)];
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
    public boolean remove(final float k) {
        final int oldPos = this.findKey(k);
        if (oldPos == -1) {
            return this.defRetValue;
        }
        final boolean oldValue = this.value[oldPos];
        final int tail = this.size - oldPos - 1;
        System.arraycopy(this.key, oldPos + 1, this.key, oldPos, tail);
        System.arraycopy(this.value, oldPos + 1, this.value, oldPos, tail);
        --this.size;
        return oldValue;
    }
    
    @Override
    public FloatSet keySet() {
        if (this.keys == null) {
            this.keys = new KeySet();
        }
        return this.keys;
    }
    
    @Override
    public BooleanCollection values() {
        if (this.values == null) {
            this.values = new ValuesCollection();
        }
        return this.values;
    }
    
    public Float2BooleanArrayMap clone() {
        Float2BooleanArrayMap c;
        try {
            c = (Float2BooleanArrayMap)super.clone();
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
            s.writeFloat(this.key[i]);
            s.writeBoolean(this.value[i]);
        }
    }
    
    private void readObject(final ObjectInputStream s) throws IOException, ClassNotFoundException {
        s.defaultReadObject();
        this.key = new float[this.size];
        this.value = new boolean[this.size];
        for (int i = 0; i < this.size; ++i) {
            this.key[i] = s.readFloat();
            this.value[i] = s.readBoolean();
        }
    }
    
    private final class EntrySet extends AbstractObjectSet<Float2BooleanMap.Entry> implements Float2BooleanMap.FastEntrySet
    {
        @Override
        public ObjectIterator<Float2BooleanMap.Entry> iterator() {
            return new ObjectIterator<Float2BooleanMap.Entry>() {
                int curr = -1;
                int next = 0;
                
                @Override
                public boolean hasNext() {
                    return this.next < Float2BooleanArrayMap.this.size;
                }
                
                @Override
                public Float2BooleanMap.Entry next() {
                    if (!this.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    final float[] key = Float2BooleanArrayMap.this.key;
                    final int next = this.next;
                    this.curr = next;
                    return new BasicEntry(key[next], Float2BooleanArrayMap.this.value[this.next++]);
                }
                
                @Override
                public void remove() {
                    if (this.curr == -1) {
                        throw new IllegalStateException();
                    }
                    this.curr = -1;
                    final int tail = Float2BooleanArrayMap.this.size-- - this.next--;
                    System.arraycopy(Float2BooleanArrayMap.this.key, this.next + 1, Float2BooleanArrayMap.this.key, this.next, tail);
                    System.arraycopy(Float2BooleanArrayMap.this.value, this.next + 1, Float2BooleanArrayMap.this.value, this.next, tail);
                }
                
                @Override
                public void forEachRemaining(final Consumer<? super Float2BooleanMap.Entry> action) {
                    final int max = Float2BooleanArrayMap.this.size;
                    while (this.next < max) {
                        final float[] key = Float2BooleanArrayMap.this.key;
                        final int next = this.next;
                        this.curr = next;
                        action.accept(new BasicEntry(key[next], Float2BooleanArrayMap.this.value[this.next++]));
                    }
                }
            };
        }
        
        @Override
        public ObjectIterator<Float2BooleanMap.Entry> fastIterator() {
            return new ObjectIterator<Float2BooleanMap.Entry>() {
                int next = 0;
                int curr = -1;
                final BasicEntry entry = new BasicEntry();
                
                @Override
                public boolean hasNext() {
                    return this.next < Float2BooleanArrayMap.this.size;
                }
                
                @Override
                public Float2BooleanMap.Entry next() {
                    if (!this.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    final BasicEntry entry = this.entry;
                    final float[] key = Float2BooleanArrayMap.this.key;
                    final int next = this.next;
                    this.curr = next;
                    entry.key = key[next];
                    this.entry.value = Float2BooleanArrayMap.this.value[this.next++];
                    return this.entry;
                }
                
                @Override
                public void remove() {
                    if (this.curr == -1) {
                        throw new IllegalStateException();
                    }
                    this.curr = -1;
                    final int tail = Float2BooleanArrayMap.this.size-- - this.next--;
                    System.arraycopy(Float2BooleanArrayMap.this.key, this.next + 1, Float2BooleanArrayMap.this.key, this.next, tail);
                    System.arraycopy(Float2BooleanArrayMap.this.value, this.next + 1, Float2BooleanArrayMap.this.value, this.next, tail);
                }
                
                @Override
                public void forEachRemaining(final Consumer<? super Float2BooleanMap.Entry> action) {
                    final int max = Float2BooleanArrayMap.this.size;
                    while (this.next < max) {
                        final BasicEntry entry = this.entry;
                        final float[] key = Float2BooleanArrayMap.this.key;
                        final int next = this.next;
                        this.curr = next;
                        entry.key = key[next];
                        this.entry.value = Float2BooleanArrayMap.this.value[this.next++];
                        action.accept(this.entry);
                    }
                }
            };
        }
        
        @Override
        public ObjectSpliterator<Float2BooleanMap.Entry> spliterator() {
            return new EntrySetSpliterator(0, Float2BooleanArrayMap.this.size);
        }
        
        @Override
        public void forEach(final Consumer<? super Float2BooleanMap.Entry> action) {
            for (int i = 0, max = Float2BooleanArrayMap.this.size; i < max; ++i) {
                action.accept(new BasicEntry(Float2BooleanArrayMap.this.key[i], Float2BooleanArrayMap.this.value[i]));
            }
        }
        
        @Override
        public void fastForEach(final Consumer<? super Float2BooleanMap.Entry> action) {
            final BasicEntry entry = new BasicEntry();
            for (int i = 0, max = Float2BooleanArrayMap.this.size; i < max; ++i) {
                entry.key = Float2BooleanArrayMap.this.key[i];
                entry.value = Float2BooleanArrayMap.this.value[i];
                action.accept(entry);
            }
        }
        
        @Override
        public int size() {
            return Float2BooleanArrayMap.this.size;
        }
        
        @Override
        public boolean contains(final Object o) {
            if (!(o instanceof Map.Entry)) {
                return false;
            }
            final Map.Entry<?, ?> e = (Map.Entry<?, ?>)o;
            if (e.getKey() == null || !(e.getKey() instanceof Float)) {
                return false;
            }
            if (e.getValue() == null || !(e.getValue() instanceof Boolean)) {
                return false;
            }
            final float k = (float)e.getKey();
            return Float2BooleanArrayMap.this.containsKey(k) && Float2BooleanArrayMap.this.get(k) == (boolean)e.getValue();
        }
        
        @Override
        public boolean remove(final Object o) {
            if (!(o instanceof Map.Entry)) {
                return false;
            }
            final Map.Entry<?, ?> e = (Map.Entry<?, ?>)o;
            if (e.getKey() == null || !(e.getKey() instanceof Float)) {
                return false;
            }
            if (e.getValue() == null || !(e.getValue() instanceof Boolean)) {
                return false;
            }
            final float k = (float)e.getKey();
            final boolean v = (boolean)e.getValue();
            final int oldPos = Float2BooleanArrayMap.this.findKey(k);
            if (oldPos == -1 || v != Float2BooleanArrayMap.this.value[oldPos]) {
                return false;
            }
            final int tail = Float2BooleanArrayMap.this.size - oldPos - 1;
            System.arraycopy(Float2BooleanArrayMap.this.key, oldPos + 1, Float2BooleanArrayMap.this.key, oldPos, tail);
            System.arraycopy(Float2BooleanArrayMap.this.value, oldPos + 1, Float2BooleanArrayMap.this.value, oldPos, tail);
            final Float2BooleanArrayMap this$0 = Float2BooleanArrayMap.this;
            --this$0.size;
            return true;
        }
        
        final class EntrySetSpliterator extends ObjectSpliterators.EarlyBindingSizeIndexBasedSpliterator<Float2BooleanMap.Entry> implements ObjectSpliterator<Float2BooleanMap.Entry>
        {
            EntrySetSpliterator(final int pos, final int maxPos) {
                super(pos, maxPos);
            }
            
            @Override
            public int characteristics() {
                return 16465;
            }
            
            @Override
            protected final Float2BooleanMap.Entry get(final int location) {
                return new BasicEntry(Float2BooleanArrayMap.this.key[location], Float2BooleanArrayMap.this.value[location]);
            }
            
            @Override
            protected final EntrySetSpliterator makeForSplit(final int pos, final int maxPos) {
                return new EntrySetSpliterator(pos, maxPos);
            }
        }
    }
    
    private final class KeySet extends AbstractFloatSet
    {
        @Override
        public boolean contains(final float k) {
            return Float2BooleanArrayMap.this.findKey(k) != -1;
        }
        
        @Override
        public boolean remove(final float k) {
            final int oldPos = Float2BooleanArrayMap.this.findKey(k);
            if (oldPos == -1) {
                return false;
            }
            final int tail = Float2BooleanArrayMap.this.size - oldPos - 1;
            System.arraycopy(Float2BooleanArrayMap.this.key, oldPos + 1, Float2BooleanArrayMap.this.key, oldPos, tail);
            System.arraycopy(Float2BooleanArrayMap.this.value, oldPos + 1, Float2BooleanArrayMap.this.value, oldPos, tail);
            final Float2BooleanArrayMap this$0 = Float2BooleanArrayMap.this;
            --this$0.size;
            return true;
        }
        
        @Override
        public FloatIterator iterator() {
            return new FloatIterator() {
                int pos = 0;
                
                @Override
                public boolean hasNext() {
                    return this.pos < Float2BooleanArrayMap.this.size;
                }
                
                @Override
                public float nextFloat() {
                    if (!this.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    return Float2BooleanArrayMap.this.key[this.pos++];
                }
                
                @Override
                public void remove() {
                    if (this.pos == 0) {
                        throw new IllegalStateException();
                    }
                    final int tail = Float2BooleanArrayMap.this.size - this.pos;
                    System.arraycopy(Float2BooleanArrayMap.this.key, this.pos, Float2BooleanArrayMap.this.key, this.pos - 1, tail);
                    System.arraycopy(Float2BooleanArrayMap.this.value, this.pos, Float2BooleanArrayMap.this.value, this.pos - 1, tail);
                    final Float2BooleanArrayMap this$0 = Float2BooleanArrayMap.this;
                    --this$0.size;
                    --this.pos;
                }
                
                @Override
                public void forEachRemaining(final FloatConsumer action) {
                    final int max = Float2BooleanArrayMap.this.size;
                    while (this.pos < max) {
                        action.accept(Float2BooleanArrayMap.this.key[this.pos++]);
                    }
                }
            };
        }
        
        @Override
        public FloatSpliterator spliterator() {
            return new KeySetSpliterator(0, Float2BooleanArrayMap.this.size);
        }
        
        @Override
        public void forEach(final FloatConsumer action) {
            for (int i = 0, max = Float2BooleanArrayMap.this.size; i < max; ++i) {
                action.accept(Float2BooleanArrayMap.this.key[i]);
            }
        }
        
        @Override
        public int size() {
            return Float2BooleanArrayMap.this.size;
        }
        
        @Override
        public void clear() {
            Float2BooleanArrayMap.this.clear();
        }
        
        final class KeySetSpliterator extends FloatSpliterators.EarlyBindingSizeIndexBasedSpliterator implements FloatSpliterator
        {
            KeySetSpliterator(final int pos, final int maxPos) {
                super(pos, maxPos);
            }
            
            @Override
            public int characteristics() {
                return 16721;
            }
            
            @Override
            protected final float get(final int location) {
                return Float2BooleanArrayMap.this.key[location];
            }
            
            @Override
            protected final KeySetSpliterator makeForSplit(final int pos, final int maxPos) {
                return new KeySetSpliterator(pos, maxPos);
            }
            
            @Override
            public void forEachRemaining(final FloatConsumer action) {
                final int max = Float2BooleanArrayMap.this.size;
                while (this.pos < max) {
                    action.accept(Float2BooleanArrayMap.this.key[this.pos++]);
                }
            }
        }
    }
    
    private final class ValuesCollection extends AbstractBooleanCollection
    {
        @Override
        public boolean contains(final boolean v) {
            return Float2BooleanArrayMap.this.containsValue(v);
        }
        
        @Override
        public BooleanIterator iterator() {
            return new BooleanIterator() {
                int pos = 0;
                
                @Override
                public boolean hasNext() {
                    return this.pos < Float2BooleanArrayMap.this.size;
                }
                
                @Override
                public boolean nextBoolean() {
                    if (!this.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    return Float2BooleanArrayMap.this.value[this.pos++];
                }
                
                @Override
                public void remove() {
                    if (this.pos == 0) {
                        throw new IllegalStateException();
                    }
                    final int tail = Float2BooleanArrayMap.this.size - this.pos;
                    System.arraycopy(Float2BooleanArrayMap.this.key, this.pos, Float2BooleanArrayMap.this.key, this.pos - 1, tail);
                    System.arraycopy(Float2BooleanArrayMap.this.value, this.pos, Float2BooleanArrayMap.this.value, this.pos - 1, tail);
                    final Float2BooleanArrayMap this$0 = Float2BooleanArrayMap.this;
                    --this$0.size;
                    --this.pos;
                }
                
                @Override
                public void forEachRemaining(final BooleanConsumer action) {
                    final int max = Float2BooleanArrayMap.this.size;
                    while (this.pos < max) {
                        action.accept(Float2BooleanArrayMap.this.value[this.pos++]);
                    }
                }
            };
        }
        
        @Override
        public BooleanSpliterator spliterator() {
            return new ValuesSpliterator(0, Float2BooleanArrayMap.this.size);
        }
        
        @Override
        public void forEach(final BooleanConsumer action) {
            for (int i = 0, max = Float2BooleanArrayMap.this.size; i < max; ++i) {
                action.accept(Float2BooleanArrayMap.this.value[i]);
            }
        }
        
        @Override
        public int size() {
            return Float2BooleanArrayMap.this.size;
        }
        
        @Override
        public void clear() {
            Float2BooleanArrayMap.this.clear();
        }
        
        final class ValuesSpliterator extends BooleanSpliterators.EarlyBindingSizeIndexBasedSpliterator implements BooleanSpliterator
        {
            ValuesSpliterator(final int pos, final int maxPos) {
                super(pos, maxPos);
            }
            
            @Override
            public int characteristics() {
                return 16720;
            }
            
            @Override
            protected final boolean get(final int location) {
                return Float2BooleanArrayMap.this.value[location];
            }
            
            @Override
            protected final ValuesSpliterator makeForSplit(final int pos, final int maxPos) {
                return new ValuesSpliterator(pos, maxPos);
            }
            
            @Override
            public void forEachRemaining(final BooleanConsumer action) {
                final int max = Float2BooleanArrayMap.this.size;
                while (this.pos < max) {
                    action.accept(Float2BooleanArrayMap.this.value[this.pos++]);
                }
            }
        }
    }
}
