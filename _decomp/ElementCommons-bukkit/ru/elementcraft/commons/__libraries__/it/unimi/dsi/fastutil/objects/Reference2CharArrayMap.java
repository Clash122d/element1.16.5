// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.CharSpliterators;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.CharSpliterator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.CharConsumer;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.CharIterator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.AbstractCharCollection;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.Collection;
import java.io.ObjectInputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.Iterator;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.CharArrays;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.CharCollection;
import java.io.Serializable;

public class Reference2CharArrayMap<K> extends AbstractReference2CharMap<K> implements Serializable, Cloneable
{
    private static final long serialVersionUID = 1L;
    protected transient Object[] key;
    protected transient char[] value;
    protected int size;
    protected transient Reference2CharMap.FastEntrySet<K> entries;
    protected transient ReferenceSet<K> keys;
    protected transient CharCollection values;
    
    public Reference2CharArrayMap(final Object[] key, final char[] value) {
        this.key = key;
        this.value = value;
        this.size = key.length;
        if (key.length != value.length) {
            throw new IllegalArgumentException("Keys and values have different lengths (" + key.length + ", " + value.length + ")");
        }
    }
    
    public Reference2CharArrayMap() {
        this.key = ObjectArrays.EMPTY_ARRAY;
        this.value = CharArrays.EMPTY_ARRAY;
    }
    
    public Reference2CharArrayMap(final int capacity) {
        this.key = new Object[capacity];
        this.value = new char[capacity];
    }
    
    public Reference2CharArrayMap(final Reference2CharMap<K> m) {
        this(m.size());
        int i = 0;
        for (final Reference2CharMap.Entry<K> e : m.reference2CharEntrySet()) {
            this.key[i] = e.getKey();
            this.value[i] = e.getCharValue();
            ++i;
        }
        this.size = i;
    }
    
    public Reference2CharArrayMap(final Map<? extends K, ? extends Character> m) {
        this(m.size());
        int i = 0;
        for (final Map.Entry<? extends K, ? extends Character> e : m.entrySet()) {
            this.key[i] = e.getKey();
            this.value[i] = (char)e.getValue();
            ++i;
        }
        this.size = i;
    }
    
    public Reference2CharArrayMap(final Object[] key, final char[] value, final int size) {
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
    public Reference2CharMap.FastEntrySet<K> reference2CharEntrySet() {
        if (this.entries == null) {
            this.entries = new EntrySet();
        }
        return this.entries;
    }
    
    private int findKey(final Object k) {
        final Object[] key = this.key;
        int i = this.size;
        while (i-- != 0) {
            if (key[i] == k) {
                return i;
            }
        }
        return -1;
    }
    
    @Override
    public char getChar(final Object k) {
        final Object[] key = this.key;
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
        int i = this.size;
        while (i-- != 0) {
            this.key[i] = null;
        }
        this.size = 0;
    }
    
    @Override
    public boolean containsKey(final Object k) {
        return this.findKey(k) != -1;
    }
    
    @Override
    public boolean containsValue(final char v) {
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
    public char put(final K k, final char v) {
        final int oldKey = this.findKey(k);
        if (oldKey != -1) {
            final char oldValue = this.value[oldKey];
            this.value[oldKey] = v;
            return oldValue;
        }
        if (this.size == this.key.length) {
            final Object[] newKey = new Object[(this.size == 0) ? 2 : (this.size * 2)];
            final char[] newValue = new char[(this.size == 0) ? 2 : (this.size * 2)];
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
    public char removeChar(final Object k) {
        final int oldPos = this.findKey(k);
        if (oldPos == -1) {
            return this.defRetValue;
        }
        final char oldValue = this.value[oldPos];
        final int tail = this.size - oldPos - 1;
        System.arraycopy(this.key, oldPos + 1, this.key, oldPos, tail);
        System.arraycopy(this.value, oldPos + 1, this.value, oldPos, tail);
        --this.size;
        this.key[this.size] = null;
        return oldValue;
    }
    
    @Override
    public ReferenceSet<K> keySet() {
        if (this.keys == null) {
            this.keys = new KeySet();
        }
        return this.keys;
    }
    
    @Override
    public CharCollection values() {
        if (this.values == null) {
            this.values = new ValuesCollection();
        }
        return this.values;
    }
    
    public Reference2CharArrayMap<K> clone() {
        Reference2CharArrayMap<K> c;
        try {
            c = (Reference2CharArrayMap)super.clone();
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
            s.writeObject(this.key[i]);
            s.writeChar(this.value[i]);
        }
    }
    
    private void readObject(final ObjectInputStream s) throws IOException, ClassNotFoundException {
        s.defaultReadObject();
        this.key = new Object[this.size];
        this.value = new char[this.size];
        for (int i = 0; i < this.size; ++i) {
            this.key[i] = s.readObject();
            this.value[i] = s.readChar();
        }
    }
    
    private final class EntrySet extends AbstractObjectSet<Reference2CharMap.Entry<K>> implements Reference2CharMap.FastEntrySet<K>
    {
        @Override
        public ObjectIterator<Reference2CharMap.Entry<K>> iterator() {
            return new ObjectIterator<Reference2CharMap.Entry<K>>() {
                int curr = -1;
                int next = 0;
                
                @Override
                public boolean hasNext() {
                    return this.next < Reference2CharArrayMap.this.size;
                }
                
                @Override
                public Reference2CharMap.Entry<K> next() {
                    if (!this.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    final Object[] key = Reference2CharArrayMap.this.key;
                    final int next = this.next;
                    this.curr = next;
                    return new BasicEntry<K>(key[next], Reference2CharArrayMap.this.value[this.next++]);
                }
                
                @Override
                public void remove() {
                    if (this.curr == -1) {
                        throw new IllegalStateException();
                    }
                    this.curr = -1;
                    final int tail = Reference2CharArrayMap.this.size-- - this.next--;
                    System.arraycopy(Reference2CharArrayMap.this.key, this.next + 1, Reference2CharArrayMap.this.key, this.next, tail);
                    System.arraycopy(Reference2CharArrayMap.this.value, this.next + 1, Reference2CharArrayMap.this.value, this.next, tail);
                    Reference2CharArrayMap.this.key[Reference2CharArrayMap.this.size] = null;
                }
                
                @Override
                public void forEachRemaining(final Consumer<? super Reference2CharMap.Entry<K>> action) {
                    final int max = Reference2CharArrayMap.this.size;
                    while (this.next < max) {
                        final Object[] key = Reference2CharArrayMap.this.key;
                        final int next = this.next;
                        this.curr = next;
                        action.accept((Object)new BasicEntry(key[next], Reference2CharArrayMap.this.value[this.next++]));
                    }
                }
            };
        }
        
        @Override
        public ObjectIterator<Reference2CharMap.Entry<K>> fastIterator() {
            return new ObjectIterator<Reference2CharMap.Entry<K>>() {
                int next = 0;
                int curr = -1;
                final BasicEntry<K> entry = new BasicEntry<K>();
                
                @Override
                public boolean hasNext() {
                    return this.next < Reference2CharArrayMap.this.size;
                }
                
                @Override
                public Reference2CharMap.Entry<K> next() {
                    if (!this.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    final BasicEntry<K> entry = this.entry;
                    final Object[] key = Reference2CharArrayMap.this.key;
                    final int next = this.next;
                    this.curr = next;
                    entry.key = (K)key[next];
                    this.entry.value = Reference2CharArrayMap.this.value[this.next++];
                    return this.entry;
                }
                
                @Override
                public void remove() {
                    if (this.curr == -1) {
                        throw new IllegalStateException();
                    }
                    this.curr = -1;
                    final int tail = Reference2CharArrayMap.this.size-- - this.next--;
                    System.arraycopy(Reference2CharArrayMap.this.key, this.next + 1, Reference2CharArrayMap.this.key, this.next, tail);
                    System.arraycopy(Reference2CharArrayMap.this.value, this.next + 1, Reference2CharArrayMap.this.value, this.next, tail);
                    Reference2CharArrayMap.this.key[Reference2CharArrayMap.this.size] = null;
                }
                
                @Override
                public void forEachRemaining(final Consumer<? super Reference2CharMap.Entry<K>> action) {
                    final int max = Reference2CharArrayMap.this.size;
                    while (this.next < max) {
                        final BasicEntry<K> entry = this.entry;
                        final Object[] key = Reference2CharArrayMap.this.key;
                        final int next = this.next;
                        this.curr = next;
                        entry.key = (K)key[next];
                        this.entry.value = Reference2CharArrayMap.this.value[this.next++];
                        action.accept(this.entry);
                    }
                }
            };
        }
        
        @Override
        public ObjectSpliterator<Reference2CharMap.Entry<K>> spliterator() {
            return new EntrySetSpliterator(0, Reference2CharArrayMap.this.size);
        }
        
        @Override
        public void forEach(final Consumer<? super Reference2CharMap.Entry<K>> action) {
            for (int i = 0, max = Reference2CharArrayMap.this.size; i < max; ++i) {
                action.accept((Object)new BasicEntry((K)Reference2CharArrayMap.this.key[i], Reference2CharArrayMap.this.value[i]));
            }
        }
        
        @Override
        public void fastForEach(final Consumer<? super Reference2CharMap.Entry<K>> action) {
            final BasicEntry<K> entry = new BasicEntry<K>();
            for (int i = 0, max = Reference2CharArrayMap.this.size; i < max; ++i) {
                entry.key = (K)Reference2CharArrayMap.this.key[i];
                entry.value = Reference2CharArrayMap.this.value[i];
                action.accept(entry);
            }
        }
        
        @Override
        public int size() {
            return Reference2CharArrayMap.this.size;
        }
        
        @Override
        public boolean contains(final Object o) {
            if (!(o instanceof Map.Entry)) {
                return false;
            }
            final Map.Entry<?, ?> e = (Map.Entry<?, ?>)o;
            if (e.getValue() == null || !(e.getValue() instanceof Character)) {
                return false;
            }
            final K k = (K)e.getKey();
            return Reference2CharArrayMap.this.containsKey(k) && Reference2CharArrayMap.this.getChar(k) == (char)e.getValue();
        }
        
        @Override
        public boolean remove(final Object o) {
            if (!(o instanceof Map.Entry)) {
                return false;
            }
            final Map.Entry<?, ?> e = (Map.Entry<?, ?>)o;
            if (e.getValue() == null || !(e.getValue() instanceof Character)) {
                return false;
            }
            final K k = (K)e.getKey();
            final char v = (char)e.getValue();
            final int oldPos = Reference2CharArrayMap.this.findKey(k);
            if (oldPos == -1 || v != Reference2CharArrayMap.this.value[oldPos]) {
                return false;
            }
            final int tail = Reference2CharArrayMap.this.size - oldPos - 1;
            System.arraycopy(Reference2CharArrayMap.this.key, oldPos + 1, Reference2CharArrayMap.this.key, oldPos, tail);
            System.arraycopy(Reference2CharArrayMap.this.value, oldPos + 1, Reference2CharArrayMap.this.value, oldPos, tail);
            final Reference2CharArrayMap this$0 = Reference2CharArrayMap.this;
            --this$0.size;
            Reference2CharArrayMap.this.key[Reference2CharArrayMap.this.size] = null;
            return true;
        }
        
        final class EntrySetSpliterator extends ObjectSpliterators.EarlyBindingSizeIndexBasedSpliterator<Reference2CharMap.Entry<K>> implements ObjectSpliterator<Reference2CharMap.Entry<K>>
        {
            EntrySetSpliterator(final int pos, final int maxPos) {
                super(pos, maxPos);
            }
            
            @Override
            public int characteristics() {
                return 16465;
            }
            
            @Override
            protected final Reference2CharMap.Entry<K> get(final int location) {
                return new BasicEntry<K>((K)Reference2CharArrayMap.this.key[location], Reference2CharArrayMap.this.value[location]);
            }
            
            @Override
            protected final EntrySetSpliterator makeForSplit(final int pos, final int maxPos) {
                return new EntrySetSpliterator(pos, maxPos);
            }
        }
    }
    
    private final class KeySet extends AbstractReferenceSet<K>
    {
        @Override
        public boolean contains(final Object k) {
            return Reference2CharArrayMap.this.findKey(k) != -1;
        }
        
        @Override
        public boolean remove(final Object k) {
            final int oldPos = Reference2CharArrayMap.this.findKey(k);
            if (oldPos == -1) {
                return false;
            }
            final int tail = Reference2CharArrayMap.this.size - oldPos - 1;
            System.arraycopy(Reference2CharArrayMap.this.key, oldPos + 1, Reference2CharArrayMap.this.key, oldPos, tail);
            System.arraycopy(Reference2CharArrayMap.this.value, oldPos + 1, Reference2CharArrayMap.this.value, oldPos, tail);
            final Reference2CharArrayMap this$0 = Reference2CharArrayMap.this;
            --this$0.size;
            Reference2CharArrayMap.this.key[Reference2CharArrayMap.this.size] = null;
            return true;
        }
        
        @Override
        public ObjectIterator<K> iterator() {
            return new ObjectIterator<K>() {
                int pos = 0;
                
                @Override
                public boolean hasNext() {
                    return this.pos < Reference2CharArrayMap.this.size;
                }
                
                @Override
                public K next() {
                    if (!this.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    return (K)Reference2CharArrayMap.this.key[this.pos++];
                }
                
                @Override
                public void remove() {
                    if (this.pos == 0) {
                        throw new IllegalStateException();
                    }
                    final int tail = Reference2CharArrayMap.this.size - this.pos;
                    System.arraycopy(Reference2CharArrayMap.this.key, this.pos, Reference2CharArrayMap.this.key, this.pos - 1, tail);
                    System.arraycopy(Reference2CharArrayMap.this.value, this.pos, Reference2CharArrayMap.this.value, this.pos - 1, tail);
                    final Reference2CharArrayMap this$0 = Reference2CharArrayMap.this;
                    --this$0.size;
                    --this.pos;
                    Reference2CharArrayMap.this.key[Reference2CharArrayMap.this.size] = null;
                }
                
                @Override
                public void forEachRemaining(final Consumer<? super K> action) {
                    final int max = Reference2CharArrayMap.this.size;
                    while (this.pos < max) {
                        action.accept((Object)Reference2CharArrayMap.this.key[this.pos++]);
                    }
                }
            };
        }
        
        @Override
        public ObjectSpliterator<K> spliterator() {
            return new KeySetSpliterator(0, Reference2CharArrayMap.this.size);
        }
        
        @Override
        public void forEach(final Consumer<? super K> action) {
            for (int i = 0, max = Reference2CharArrayMap.this.size; i < max; ++i) {
                action.accept((Object)Reference2CharArrayMap.this.key[i]);
            }
        }
        
        @Override
        public int size() {
            return Reference2CharArrayMap.this.size;
        }
        
        @Override
        public void clear() {
            Reference2CharArrayMap.this.clear();
        }
        
        final class KeySetSpliterator extends ObjectSpliterators.EarlyBindingSizeIndexBasedSpliterator<K> implements ObjectSpliterator<K>
        {
            KeySetSpliterator(final int pos, final int maxPos) {
                super(pos, maxPos);
            }
            
            @Override
            public int characteristics() {
                return 16465;
            }
            
            @Override
            protected final K get(final int location) {
                return (K)Reference2CharArrayMap.this.key[location];
            }
            
            @Override
            protected final KeySetSpliterator makeForSplit(final int pos, final int maxPos) {
                return new KeySetSpliterator(pos, maxPos);
            }
            
            @Override
            public void forEachRemaining(final Consumer<? super K> action) {
                final int max = Reference2CharArrayMap.this.size;
                while (this.pos < max) {
                    action.accept((Object)Reference2CharArrayMap.this.key[this.pos++]);
                }
            }
        }
    }
    
    private final class ValuesCollection extends AbstractCharCollection
    {
        @Override
        public boolean contains(final char v) {
            return Reference2CharArrayMap.this.containsValue(v);
        }
        
        @Override
        public CharIterator iterator() {
            return new CharIterator() {
                int pos = 0;
                
                @Override
                public boolean hasNext() {
                    return this.pos < Reference2CharArrayMap.this.size;
                }
                
                @Override
                public char nextChar() {
                    if (!this.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    return Reference2CharArrayMap.this.value[this.pos++];
                }
                
                @Override
                public void remove() {
                    if (this.pos == 0) {
                        throw new IllegalStateException();
                    }
                    final int tail = Reference2CharArrayMap.this.size - this.pos;
                    System.arraycopy(Reference2CharArrayMap.this.key, this.pos, Reference2CharArrayMap.this.key, this.pos - 1, tail);
                    System.arraycopy(Reference2CharArrayMap.this.value, this.pos, Reference2CharArrayMap.this.value, this.pos - 1, tail);
                    final Reference2CharArrayMap this$0 = Reference2CharArrayMap.this;
                    --this$0.size;
                    --this.pos;
                    Reference2CharArrayMap.this.key[Reference2CharArrayMap.this.size] = null;
                }
                
                @Override
                public void forEachRemaining(final CharConsumer action) {
                    final int max = Reference2CharArrayMap.this.size;
                    while (this.pos < max) {
                        action.accept(Reference2CharArrayMap.this.value[this.pos++]);
                    }
                }
            };
        }
        
        @Override
        public CharSpliterator spliterator() {
            return new ValuesSpliterator(0, Reference2CharArrayMap.this.size);
        }
        
        @Override
        public void forEach(final CharConsumer action) {
            for (int i = 0, max = Reference2CharArrayMap.this.size; i < max; ++i) {
                action.accept(Reference2CharArrayMap.this.value[i]);
            }
        }
        
        @Override
        public int size() {
            return Reference2CharArrayMap.this.size;
        }
        
        @Override
        public void clear() {
            Reference2CharArrayMap.this.clear();
        }
        
        final class ValuesSpliterator extends CharSpliterators.EarlyBindingSizeIndexBasedSpliterator implements CharSpliterator
        {
            ValuesSpliterator(final int pos, final int maxPos) {
                super(pos, maxPos);
            }
            
            @Override
            public int characteristics() {
                return 16720;
            }
            
            @Override
            protected final char get(final int location) {
                return Reference2CharArrayMap.this.value[location];
            }
            
            @Override
            protected final ValuesSpliterator makeForSplit(final int pos, final int maxPos) {
                return new ValuesSpliterator(pos, maxPos);
            }
            
            @Override
            public void forEachRemaining(final CharConsumer action) {
                final int max = Reference2CharArrayMap.this.size;
                while (this.pos < max) {
                    action.accept(Reference2CharArrayMap.this.value[this.pos++]);
                }
            }
        }
    }
}
