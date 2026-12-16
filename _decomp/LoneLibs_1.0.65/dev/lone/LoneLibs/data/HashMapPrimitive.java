// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.LoneLibs.data;

import java.util.NoSuchElementException;
import java.util.AbstractCollection;
import java.util.function.Consumer;
import java.util.Spliterator;
import java.util.AbstractSet;
import java.util.Objects;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.ConcurrentModificationException;
import java.util.function.Function;
import java.util.Collection;
import java.lang.reflect.Array;
import java.util.Iterator;
import java.util.Set;
import java.io.Serializable;
import java.util.Map;
import java.util.AbstractMap;

public class HashMapPrimitive<K, V> extends AbstractMap<K, V> implements Map<K, V>, Cloneable, Serializable
{
    private static final long serialVersionUID = 6767664750549425943L;
    static final int DEFAULT_INITIAL_CAPACITY = 16;
    static final int MAXIMUM_CAPACITY = 1073741824;
    static final float DEFAULT_LOAD_FACTOR = 0.75f;
    static final int TREEIFY_THRESHOLD = 8;
    static final int UNTREEIFY_THRESHOLD = 6;
    static final int MIN_TREEIFY_CAPACITY = 64;
    transient Node<K, V>[] table;
    transient Set<Entry<K, V>> entrySet;
    transient int size;
    transient int modCount;
    int threshold;
    final float loadFactor;
    
    static final int hash(final Object key) {
        int h;
        return (key == null) ? 0 : ((h = key.hashCode()) ^ h >>> 16);
    }
    
    static int compareComparables(final Object k, final Object x) {
        return (x == null) ? 0 : ((Comparable)k).compareTo(x);
    }
    
    static final int tableSizeFor(final int cap) {
        final int n = -1 >>> Integer.numberOfLeadingZeros(cap - 1);
        return (n < 0) ? 1 : ((n >= 1073741824) ? 1073741824 : (n + 1));
    }
    
    public HashMapPrimitive(int initialCapacity, final float loadFactor) {
        if (initialCapacity < 0) {
            throw new IllegalArgumentException("Illegal initial capacity: " + initialCapacity);
        }
        if (initialCapacity > 1073741824) {
            initialCapacity = 1073741824;
        }
        if (loadFactor <= 0.0f || Float.isNaN(loadFactor)) {
            throw new IllegalArgumentException("Illegal load factor: " + loadFactor);
        }
        this.loadFactor = loadFactor;
        this.threshold = tableSizeFor(initialCapacity);
    }
    
    public HashMapPrimitive(final int initialCapacity) {
        this(initialCapacity, 0.75f);
    }
    
    public HashMapPrimitive() {
        this.loadFactor = 0.75f;
    }
    
    public HashMapPrimitive(final Map<? extends K, ? extends V> m) {
        this.loadFactor = 0.75f;
        this.putMapEntries(m, false);
    }
    
    final void putMapEntries(final Map<? extends K, ? extends V> m, final boolean evict) {
        final int s = m.size();
        if (s > 0) {
            if (this.table == null) {
                final float ft = s / this.loadFactor + 1.0f;
                final int t = (ft < 1.0737418E9f) ? ((int)ft) : 1073741824;
                if (t > this.threshold) {
                    this.threshold = tableSizeFor(t);
                }
            }
            else {
                while (s > this.threshold && this.table.length < 1073741824) {
                    this.resize();
                }
            }
            for (final Map.Entry<? extends K, ? extends V> e : m.entrySet()) {
                final K key = (K)e.getKey();
                final V value = (V)e.getValue();
                this.putVal(hash(key), key, value, false, evict);
            }
        }
    }
    
    @Override
    public int size() {
        return this.size;
    }
    
    @Override
    public boolean isEmpty() {
        return this.size == 0;
    }
    
    @Override
    public V get(final Object key) {
        final Node<K, V> e;
        return ((e = this.getNode(key)) == null) ? null : e.value;
    }
    
    final Node<K, V> getNode(final Object key) {
        final Node<K, V>[] tab;
        final int n;
        final int hash;
        final Node<K, V> first;
        if ((tab = this.table) != null && (n = tab.length) > 0 && (first = tab[n - 1 & (hash = hash(key))]) != null) {
            K k;
            if (first.hash == hash && ((k = first.key) == key || (key != null && key.equals(k)))) {
                return first;
            }
            Node<K, V> e;
            if ((e = first.next) != null) {
                if (first instanceof TreeNode) {
                    return ((TreeNode)first).getTreeNode(hash, key);
                }
                while (e.hash != hash || ((k = e.key) != key && (key == null || !key.equals(k)))) {
                    if ((e = e.next) == null) {
                        return null;
                    }
                }
                return e;
            }
        }
        return null;
    }
    
    @Override
    public boolean containsKey(final Object key) {
        return this.getNode(key) != null;
    }
    
    @Override
    public V put(final K key, final V value) {
        return this.putVal(hash(key), key, value, false, true);
    }
    
    final V putVal(final int hash, final K key, final V value, final boolean onlyIfAbsent, final boolean evict) {
        Node<K, V>[] tab;
        int n;
        if ((tab = this.table) == null || (n = tab.length) == 0) {
            n = (tab = this.resize()).length;
        }
        final int i;
        Node<K, V> p;
        if ((p = tab[i = (n - 1 & hash)]) == null) {
            tab[i] = this.newNode(hash, key, value, null);
        }
        else {
            Node<K, V> e = null;
            Label_0222: {
                K k;
                if (p.hash == hash && ((k = p.key) == key || (key != null && key.equals(k)))) {
                    e = p;
                }
                else if (p instanceof TreeNode) {
                    e = ((TreeNode)p).putTreeVal(this, tab, hash, key, value);
                }
                else {
                    int binCount;
                    for (binCount = 0; (e = p.next) != null; p = e, ++binCount) {
                        if (e.hash == hash) {
                            if ((k = e.key) == key) {
                                break Label_0222;
                            }
                            if (key != null && key.equals(k)) {
                                break Label_0222;
                            }
                        }
                    }
                    p.next = (Node<K, V>)this.newNode(hash, (K)key, (V)value, (Node<K, V>)null);
                    if (binCount >= 7) {
                        this.treeifyBin(tab, hash);
                    }
                }
            }
            if (e != null) {
                final V oldValue = e.value;
                if (!onlyIfAbsent || oldValue == null) {
                    e.value = value;
                }
                this.afterNodeAccess(e);
                return oldValue;
            }
        }
        ++this.modCount;
        if (++this.size > this.threshold) {
            this.resize();
        }
        this.afterNodeInsertion(evict);
        return null;
    }
    
    final Node<K, V>[] resize() {
        final Node<K, V>[] oldTab = this.table;
        final int oldCap = (oldTab == null) ? 0 : oldTab.length;
        final int oldThr = this.threshold;
        int newThr = 0;
        int newCap;
        if (oldCap > 0) {
            if (oldCap >= 1073741824) {
                this.threshold = Integer.MAX_VALUE;
                return oldTab;
            }
            if ((newCap = oldCap << 1) < 1073741824 && oldCap >= 16) {
                newThr = oldThr << 1;
            }
        }
        else if (oldThr > 0) {
            newCap = oldThr;
        }
        else {
            newCap = 16;
            newThr = 12;
        }
        if (newThr == 0) {
            final float ft = newCap * this.loadFactor;
            newThr = ((newCap < 1073741824 && ft < 1.0737418E9f) ? ((int)ft) : Integer.MAX_VALUE);
        }
        this.threshold = newThr;
        final Node<K, V>[] newTab = new Node[newCap];
        this.table = newTab;
        if (oldTab != null) {
            for (int j = 0; j < oldCap; ++j) {
                Node<K, V> e;
                if ((e = oldTab[j]) != null) {
                    oldTab[j] = null;
                    if (e.next == null) {
                        newTab[e.hash & newCap - 1] = e;
                    }
                    else if (e instanceof TreeNode) {
                        ((TreeNode)e).split(this, newTab, j, oldCap);
                    }
                    else {
                        Node<K, V> loHead = null;
                        Node<K, V> loTail = null;
                        Node<K, V> hiHead = null;
                        Node<K, V> hiTail = null;
                        Node<K, V> next;
                        do {
                            next = e.next;
                            if ((e.hash & oldCap) == 0x0) {
                                if (loTail == null) {
                                    loHead = e;
                                }
                                else {
                                    loTail.next = e;
                                }
                                loTail = e;
                            }
                            else {
                                if (hiTail == null) {
                                    hiHead = e;
                                }
                                else {
                                    hiTail.next = e;
                                }
                                hiTail = e;
                            }
                        } while ((e = next) != null);
                        if (loTail != null) {
                            loTail.next = null;
                            newTab[j] = loHead;
                        }
                        if (hiTail != null) {
                            hiTail.next = null;
                            newTab[j + oldCap] = hiHead;
                        }
                    }
                }
            }
        }
        return newTab;
    }
    
    final void treeifyBin(final Node<K, V>[] tab, final int hash) {
        final int n;
        if (tab == null || (n = tab.length) < 64) {
            this.resize();
        }
        else {
            final int index;
            Node<K, V> e;
            if ((e = tab[index = (n - 1 & hash)]) != null) {
                TreeNode<K, V> hd = null;
                TreeNode<K, V> tl = null;
                do {
                    final TreeNode<K, V> p = this.replacementTreeNode(e, null);
                    if (tl == null) {
                        hd = p;
                    }
                    else {
                        p.prev = tl;
                        tl.next = p;
                    }
                    tl = p;
                } while ((e = e.next) != null);
                if ((tab[index] = hd) != null) {
                    hd.treeify(tab);
                }
            }
        }
    }
    
    @Override
    public void putAll(final Map<? extends K, ? extends V> m) {
        this.putMapEntries(m, true);
    }
    
    @Override
    public V remove(final Object key) {
        final Node<K, V> e;
        return ((e = this.removeNode(hash(key), key, null, false, true)) == null) ? null : e.value;
    }
    
    final Node<K, V> removeNode(final int hash, final Object key, final Object value, final boolean matchValue, final boolean movable) {
        final Node<K, V>[] tab;
        final int n;
        final int index;
        Node<K, V> p;
        if ((tab = this.table) != null && (n = tab.length) > 0 && (p = tab[index = (n - 1 & hash)]) != null) {
            Node<K, V> node = null;
            Label_0171: {
                K k;
                if (p.hash == hash && ((k = p.key) == key || (key != null && key.equals(k)))) {
                    node = p;
                }
                else {
                    Node<K, V> e;
                    if ((e = p.next) != null) {
                        if (p instanceof TreeNode) {
                            node = ((TreeNode)p).getTreeNode(hash, key);
                        }
                        else {
                            while (e.hash != hash || ((k = e.key) != key && (key == null || !key.equals(k)))) {
                                p = e;
                                if ((e = e.next) == null) {
                                    break Label_0171;
                                }
                            }
                            node = e;
                        }
                    }
                }
            }
            final V v;
            if (node != null && (!matchValue || (v = node.value) == value || (value != null && value.equals(v)))) {
                if (node instanceof TreeNode) {
                    ((TreeNode)node).removeTreeNode(this, tab, movable);
                }
                else if (node == p) {
                    tab[index] = node.next;
                }
                else {
                    p.next = node.next;
                }
                ++this.modCount;
                --this.size;
                this.afterNodeRemoval(node);
                return node;
            }
        }
        return null;
    }
    
    @Override
    public void clear() {
        ++this.modCount;
        final Node<K, V>[] tab;
        if ((tab = this.table) != null && this.size > 0) {
            this.size = 0;
            for (int i = 0; i < tab.length; ++i) {
                tab[i] = null;
            }
        }
    }
    
    @Override
    public boolean containsValue(final Object value) {
        final Node<K, V>[] tab;
        if ((tab = this.table) != null && this.size > 0) {
            for (Node<K, V> e : tab) {
                while (e != null) {
                    final V v;
                    if ((v = e.value) == value || (value != null && value.equals(v))) {
                        return true;
                    }
                    e = e.next;
                }
            }
        }
        return false;
    }
    
    @Override
    public Set<K> keySet() {
        throw new RuntimeException("Not implemented!");
    }
    
    final <T> T[] prepareArray(final T[] a) {
        final int size = this.size;
        if (a.length < size) {
            return (T[])Array.newInstance(a.getClass().getComponentType(), size);
        }
        if (a.length > size) {
            a[size] = null;
        }
        return a;
    }
    
     <T> T[] keysToArray(final T[] a) {
        final Object[] r = a;
        int idx = 0;
        final Node<K, V>[] tab;
        if (this.size > 0 && (tab = this.table) != null) {
            for (Node<K, V> e : tab) {
                while (e != null) {
                    r[idx++] = e.key;
                    e = e.next;
                }
            }
        }
        return a;
    }
    
     <T> T[] valuesToArray(final T[] a) {
        final Object[] r = a;
        int idx = 0;
        final Node<K, V>[] tab;
        if (this.size > 0 && (tab = this.table) != null) {
            for (Node<K, V> e : tab) {
                while (e != null) {
                    r[idx++] = e.value;
                    e = e.next;
                }
            }
        }
        return a;
    }
    
    @Override
    public Collection<V> values() {
        throw new RuntimeException("Not implemented!");
    }
    
    @Override
    public Set<Map.Entry<K, V>> entrySet() {
        throw new RuntimeException("Not implemented!");
    }
    
    @Override
    public V getOrDefault(final Object key, final V defaultValue) {
        final Node<K, V> e;
        return ((e = this.getNode(key)) == null) ? defaultValue : e.value;
    }
    
    @Override
    public V putIfAbsent(final K key, final V value) {
        return this.putVal(hash(key), key, value, true, true);
    }
    
    @Override
    public boolean remove(final Object key, final Object value) {
        return this.removeNode(hash(key), key, value, true, true) != null;
    }
    
    @Override
    public boolean replace(final K key, final V oldValue, final V newValue) {
        final Node<K, V> e;
        final V v;
        if ((e = this.getNode(key)) != null && ((v = e.value) == oldValue || (v != null && v.equals(oldValue)))) {
            e.value = newValue;
            this.afterNodeAccess(e);
            return true;
        }
        return false;
    }
    
    @Override
    public V replace(final K key, final V value) {
        final Node<K, V> e;
        if ((e = this.getNode(key)) != null) {
            final V oldValue = e.value;
            e.value = value;
            this.afterNodeAccess(e);
            return oldValue;
        }
        return null;
    }
    
    @Override
    public V computeIfAbsent(final K key, final Function<? super K, ? extends V> mappingFunction) {
        if (mappingFunction == null) {
            throw new NullPointerException();
        }
        final int hash = hash(key);
        int binCount = 0;
        TreeNode<K, V> t = null;
        Node<K, V> old = null;
        Node<K, V>[] tab;
        int n;
        if (this.size > this.threshold || (tab = this.table) == null || (n = tab.length) == 0) {
            n = (tab = this.resize()).length;
        }
        final int i;
        final Node<K, V> first;
        if ((first = tab[i = (n - 1 & hash)]) != null) {
            Label_0169: {
                if (first instanceof TreeNode) {
                    old = (t = (TreeNode)first).getTreeNode(hash, key);
                }
                else {
                    Node<K, V> e = first;
                    K k;
                    while (e.hash != hash || ((k = e.key) != key && (key == null || !key.equals(k)))) {
                        ++binCount;
                        if ((e = e.next) == null) {
                            break Label_0169;
                        }
                    }
                    old = e;
                }
            }
            final V oldValue;
            if (old != null && (oldValue = old.value) != null) {
                this.afterNodeAccess(old);
                return oldValue;
            }
        }
        final int mc = this.modCount;
        final V v = (V)mappingFunction.apply(key);
        if (mc != this.modCount) {
            throw new ConcurrentModificationException();
        }
        if (v == null) {
            return null;
        }
        if (old != null) {
            old.value = v;
            this.afterNodeAccess(old);
            return v;
        }
        if (t != null) {
            t.putTreeVal(this, tab, hash, key, v);
        }
        else {
            tab[i] = this.newNode(hash, key, v, first);
            if (binCount >= 7) {
                this.treeifyBin(tab, hash);
            }
        }
        this.modCount = mc + 1;
        ++this.size;
        this.afterNodeInsertion(true);
        return v;
    }
    
    @Override
    public V computeIfPresent(final K key, final BiFunction<? super K, ? super V, ? extends V> remappingFunction) {
        if (remappingFunction == null) {
            throw new NullPointerException();
        }
        final Node<K, V> e;
        final V oldValue;
        if ((e = this.getNode(key)) != null && (oldValue = e.value) != null) {
            final int mc = this.modCount;
            final V v = (V)remappingFunction.apply((Object)key, (Object)oldValue);
            if (mc != this.modCount) {
                throw new ConcurrentModificationException();
            }
            if (v != null) {
                e.value = v;
                this.afterNodeAccess(e);
                return v;
            }
            final int hash = hash(key);
            this.removeNode(hash, key, null, false, true);
        }
        return null;
    }
    
    @Override
    public V compute(final K key, final BiFunction<? super K, ? super V, ? extends V> remappingFunction) {
        if (remappingFunction == null) {
            throw new NullPointerException();
        }
        final int hash = hash(key);
        int binCount = 0;
        TreeNode<K, V> t = null;
        Node<K, V> old = null;
        Node<K, V>[] tab;
        int n;
        if (this.size > this.threshold || (tab = this.table) == null || (n = tab.length) == 0) {
            n = (tab = this.resize()).length;
        }
        final int i;
        final Node<K, V> first;
        Label_0169: {
            if ((first = tab[i = (n - 1 & hash)]) != null) {
                if (first instanceof TreeNode) {
                    old = (t = (TreeNode)first).getTreeNode(hash, key);
                }
                else {
                    Node<K, V> e = first;
                    K k;
                    while (e.hash != hash || ((k = e.key) != key && (key == null || !key.equals(k)))) {
                        ++binCount;
                        if ((e = e.next) == null) {
                            break Label_0169;
                        }
                    }
                    old = e;
                }
            }
        }
        final V oldValue = (old == null) ? null : old.value;
        final int mc = this.modCount;
        final V v = (V)remappingFunction.apply((Object)key, (Object)oldValue);
        if (mc != this.modCount) {
            throw new ConcurrentModificationException();
        }
        if (old != null) {
            if (v != null) {
                old.value = v;
                this.afterNodeAccess(old);
            }
            else {
                this.removeNode(hash, key, null, false, true);
            }
        }
        else if (v != null) {
            if (t != null) {
                t.putTreeVal(this, tab, hash, key, v);
            }
            else {
                tab[i] = this.newNode(hash, key, v, first);
                if (binCount >= 7) {
                    this.treeifyBin(tab, hash);
                }
            }
            this.modCount = mc + 1;
            ++this.size;
            this.afterNodeInsertion(true);
        }
        return v;
    }
    
    @Override
    public V merge(final K key, final V value, final BiFunction<? super V, ? super V, ? extends V> remappingFunction) {
        if (value == null || remappingFunction == null) {
            throw new NullPointerException();
        }
        final int hash = hash(key);
        int binCount = 0;
        TreeNode<K, V> t = null;
        Node<K, V> old = null;
        Node<K, V>[] tab;
        int n;
        if (this.size > this.threshold || (tab = this.table) == null || (n = tab.length) == 0) {
            n = (tab = this.resize()).length;
        }
        final int i;
        final Node<K, V> first;
        Label_0177: {
            if ((first = tab[i = (n - 1 & hash)]) != null) {
                if (first instanceof TreeNode) {
                    old = (t = (TreeNode)first).getTreeNode(hash, key);
                }
                else {
                    Node<K, V> e = first;
                    K k;
                    while (e.hash != hash || ((k = e.key) != key && (key == null || !key.equals(k)))) {
                        ++binCount;
                        if ((e = e.next) == null) {
                            break Label_0177;
                        }
                    }
                    old = e;
                }
            }
        }
        if (old != null) {
            V v;
            if (old.value != null) {
                final int mc = this.modCount;
                v = (V)remappingFunction.apply((Object)old.value, (Object)value);
                if (mc != this.modCount) {
                    throw new ConcurrentModificationException();
                }
            }
            else {
                v = value;
            }
            if (v != null) {
                old.value = v;
                this.afterNodeAccess(old);
            }
            else {
                this.removeNode(hash, key, null, false, true);
            }
            return v;
        }
        if (t != null) {
            t.putTreeVal(this, tab, hash, key, value);
        }
        else {
            tab[i] = this.newNode(hash, key, value, first);
            if (binCount >= 7) {
                this.treeifyBin(tab, hash);
            }
        }
        ++this.modCount;
        ++this.size;
        this.afterNodeInsertion(true);
        return value;
    }
    
    @Override
    public void forEach(final BiConsumer<? super K, ? super V> action) {
        if (action == null) {
            throw new NullPointerException();
        }
        final Node<K, V>[] tab;
        if (this.size > 0 && (tab = this.table) != null) {
            final int mc = this.modCount;
            for (Node<K, V> e : tab) {
                while (e != null) {
                    action.accept((Object)e.key, (Object)e.value);
                    e = e.next;
                }
            }
            if (this.modCount != mc) {
                throw new ConcurrentModificationException();
            }
        }
    }
    
    @Override
    public void replaceAll(final BiFunction<? super K, ? super V, ? extends V> function) {
        if (function == null) {
            throw new NullPointerException();
        }
        final Node<K, V>[] tab;
        if (this.size > 0 && (tab = this.table) != null) {
            final int mc = this.modCount;
            for (Node<K, V> e : tab) {
                while (e != null) {
                    e.value = (V)function.apply((Object)e.key, (Object)e.value);
                    e = e.next;
                }
            }
            if (this.modCount != mc) {
                throw new ConcurrentModificationException();
            }
        }
    }
    
    public Object clone() {
        HashMapPrimitive<K, V> result;
        try {
            result = (HashMapPrimitive)super.clone();
        }
        catch (final CloneNotSupportedException e) {
            throw new InternalError(e);
        }
        result.reinitialize();
        result.putMapEntries((Map<? extends K, ? extends V>)this, false);
        return result;
    }
    
    final float loadFactor() {
        return this.loadFactor;
    }
    
    final int capacity() {
        return (this.table != null) ? this.table.length : ((this.threshold > 0) ? this.threshold : 16);
    }
    
    Node<K, V> newNode(final int hash, final K key, final V value, final Node<K, V> next) {
        return new Node<K, V>(hash, key, value, next);
    }
    
    Node<K, V> replacementNode(final Node<K, V> p, final Node<K, V> next) {
        return new Node<K, V>(p.hash, p.key, p.value, next);
    }
    
    TreeNode<K, V> newTreeNode(final int hash, final K key, final V value, final Node<K, V> next) {
        return new TreeNode<K, V>(hash, key, value, next);
    }
    
    TreeNode<K, V> replacementTreeNode(final Node<K, V> p, final Node<K, V> next) {
        return new TreeNode<K, V>(p.hash, p.key, p.value, next);
    }
    
    void reinitialize() {
        throw new RuntimeException("Not implemented!");
    }
    
    void afterNodeAccess(final Node<K, V> p) {
    }
    
    void afterNodeInsertion(final boolean evict) {
    }
    
    void afterNodeRemoval(final Node<K, V> p) {
    }
    
    void internalWriteEntries(final ObjectOutputStream s) throws IOException {
        final Node<K, V>[] tab;
        if (this.size > 0 && (tab = this.table) != null) {
            for (Node<K, V> e : tab) {
                while (e != null) {
                    s.writeObject(e.key);
                    s.writeObject(e.value);
                    e = e.next;
                }
            }
        }
    }
    
    static class Node<K, V> implements Map.Entry<K, V>
    {
        final int hash;
        final K key;
        V value;
        Node<K, V> next;
        
        Node(final int hash, final K key, final V value, final Node<K, V> next) {
            this.hash = hash;
            this.key = key;
            this.value = value;
            this.next = next;
        }
        
        @Override
        public final K getKey() {
            return this.key;
        }
        
        @Override
        public final V getValue() {
            return this.value;
        }
        
        @Override
        public final String toString() {
            return this.key + "=" + this.value;
        }
        
        @Override
        public final int hashCode() {
            return Objects.hashCode(this.key) ^ Objects.hashCode(this.value);
        }
        
        @Override
        public final V setValue(final V newValue) {
            final V oldValue = this.value;
            this.value = newValue;
            return oldValue;
        }
        
        @Override
        public final boolean equals(final Object o) {
            if (o == this) {
                return true;
            }
            if (o instanceof Map.Entry) {
                final Map.Entry<?, ?> e = (Map.Entry<?, ?>)o;
                return Objects.equals(this.key, e.getKey()) && Objects.equals(this.value, e.getValue());
            }
            return false;
        }
    }
    
    final class KeySet extends AbstractSet<K>
    {
        @Override
        public final int size() {
            return HashMapPrimitive.this.size;
        }
        
        @Override
        public final void clear() {
            HashMapPrimitive.this.clear();
        }
        
        @Override
        public final Iterator<K> iterator() {
            return new KeyIterator();
        }
        
        @Override
        public final boolean contains(final Object o) {
            return HashMapPrimitive.this.containsKey(o);
        }
        
        @Override
        public final boolean remove(final Object key) {
            return HashMapPrimitive.this.removeNode(HashMapPrimitive.hash(key), key, null, false, true) != null;
        }
        
        @Override
        public final Spliterator<K> spliterator() {
            return new KeySpliterator<K, Object>(HashMapPrimitive.this, 0, -1, 0, 0);
        }
        
        @Override
        public Object[] toArray() {
            return HashMapPrimitive.this.keysToArray(new Object[HashMapPrimitive.this.size]);
        }
        
        @Override
        public <T> T[] toArray(final T[] a) {
            return HashMapPrimitive.this.keysToArray(HashMapPrimitive.this.prepareArray(a));
        }
        
        @Override
        public final void forEach(final Consumer<? super K> action) {
            if (action == null) {
                throw new NullPointerException();
            }
            final Node<K, V>[] tab;
            if (HashMapPrimitive.this.size > 0 && (tab = HashMapPrimitive.this.table) != null) {
                final int mc = HashMapPrimitive.this.modCount;
                for (Node<K, V> e : tab) {
                    while (e != null) {
                        action.accept(e.key);
                        e = e.next;
                    }
                }
                if (HashMapPrimitive.this.modCount != mc) {
                    throw new ConcurrentModificationException();
                }
            }
        }
    }
    
    final class Values extends AbstractCollection<V>
    {
        @Override
        public final int size() {
            return HashMapPrimitive.this.size;
        }
        
        @Override
        public final void clear() {
            HashMapPrimitive.this.clear();
        }
        
        @Override
        public final Iterator<V> iterator() {
            return new ValueIterator();
        }
        
        @Override
        public final boolean contains(final Object o) {
            return HashMapPrimitive.this.containsValue(o);
        }
        
        @Override
        public final Spliterator<V> spliterator() {
            return new ValueSpliterator<Object, V>(HashMapPrimitive.this, 0, -1, 0, 0);
        }
        
        @Override
        public Object[] toArray() {
            return HashMapPrimitive.this.valuesToArray(new Object[HashMapPrimitive.this.size]);
        }
        
        @Override
        public <T> T[] toArray(final T[] a) {
            return HashMapPrimitive.this.valuesToArray(HashMapPrimitive.this.prepareArray(a));
        }
        
        @Override
        public final void forEach(final Consumer<? super V> action) {
            if (action == null) {
                throw new NullPointerException();
            }
            final Node<K, V>[] tab;
            if (HashMapPrimitive.this.size > 0 && (tab = HashMapPrimitive.this.table) != null) {
                final int mc = HashMapPrimitive.this.modCount;
                for (Node<K, V> e : tab) {
                    while (e != null) {
                        action.accept(e.value);
                        e = e.next;
                    }
                }
                if (HashMapPrimitive.this.modCount != mc) {
                    throw new ConcurrentModificationException();
                }
            }
        }
    }
    
    final class EntrySet extends AbstractSet<Map.Entry<K, V>>
    {
        @Override
        public final int size() {
            return HashMapPrimitive.this.size;
        }
        
        @Override
        public final void clear() {
            HashMapPrimitive.this.clear();
        }
        
        @Override
        public final Iterator<Map.Entry<K, V>> iterator() {
            return new EntryIterator();
        }
        
        @Override
        public final boolean contains(final Object o) {
            if (!(o instanceof Map.Entry)) {
                return false;
            }
            final Map.Entry<?, ?> e = (Map.Entry<?, ?>)o;
            final Object key = e.getKey();
            final Node<K, V> candidate = HashMapPrimitive.this.getNode(key);
            return candidate != null && candidate.equals(e);
        }
        
        @Override
        public final boolean remove(final Object o) {
            if (o instanceof Map.Entry) {
                final Map.Entry<?, ?> e = (Map.Entry<?, ?>)o;
                final Object key = e.getKey();
                final Object value = e.getValue();
                return HashMapPrimitive.this.removeNode(HashMapPrimitive.hash(key), key, value, true, true) != null;
            }
            return false;
        }
        
        @Override
        public final Spliterator<Map.Entry<K, V>> spliterator() {
            return new EntrySpliterator<K, V>(HashMapPrimitive.this, 0, -1, 0, 0);
        }
        
        @Override
        public final void forEach(final Consumer<? super Map.Entry<K, V>> action) {
            if (action == null) {
                throw new NullPointerException();
            }
            final Node<K, V>[] tab;
            if (HashMapPrimitive.this.size > 0 && (tab = HashMapPrimitive.this.table) != null) {
                final int mc = HashMapPrimitive.this.modCount;
                for (Node<K, V> e : tab) {
                    while (e != null) {
                        action.accept(e);
                        e = e.next;
                    }
                }
                if (HashMapPrimitive.this.modCount != mc) {
                    throw new ConcurrentModificationException();
                }
            }
        }
    }
    
    abstract class HashIterator
    {
        Node<K, V> next;
        Node<K, V> current;
        int expectedModCount;
        int index;
        
        HashIterator() {
            this.expectedModCount = HashMapPrimitive.this.modCount;
            final Node<K, V>[] t = HashMapPrimitive.this.table;
            final Node<K, V> node = null;
            this.next = node;
            this.current = node;
            this.index = 0;
            if (t != null && HashMapPrimitive.this.size > 0) {
                while (this.index < t.length && (this.next = t[this.index++]) == null) {}
            }
        }
        
        public final boolean hasNext() {
            return this.next != null;
        }
        
        final Node<K, V> nextNode() {
            final Node<K, V> e = this.next;
            if (HashMapPrimitive.this.modCount != this.expectedModCount) {
                throw new ConcurrentModificationException();
            }
            if (e == null) {
                throw new NoSuchElementException();
            }
            final Node<K, V> current = e;
            this.current = current;
            final Node<K, V> next = current.next;
            this.next = next;
            final Node<K, V>[] t;
            if (next == null && (t = HashMapPrimitive.this.table) != null) {
                while (this.index < t.length && (this.next = t[this.index++]) == null) {}
            }
            return e;
        }
        
        public final void remove() {
            final Node<K, V> p = this.current;
            if (p == null) {
                throw new IllegalStateException();
            }
            if (HashMapPrimitive.this.modCount != this.expectedModCount) {
                throw new ConcurrentModificationException();
            }
            this.current = null;
            HashMapPrimitive.this.removeNode(p.hash, p.key, null, false, false);
            this.expectedModCount = HashMapPrimitive.this.modCount;
        }
    }
    
    final class KeyIterator extends HashIterator implements Iterator<K>
    {
        @Override
        public final K next() {
            return this.nextNode().key;
        }
    }
    
    final class ValueIterator extends HashIterator implements Iterator<V>
    {
        @Override
        public final V next() {
            return this.nextNode().value;
        }
    }
    
    final class EntryIterator extends HashIterator implements Iterator<Map.Entry<K, V>>
    {
        @Override
        public final Map.Entry<K, V> next() {
            return this.nextNode();
        }
    }
    
    static class HashNativeSpliterator<K, V>
    {
        final HashMapPrimitive<K, V> map;
        Node<K, V> current;
        int index;
        int fence;
        int est;
        int expectedModCount;
        
        HashNativeSpliterator(final HashMapPrimitive<K, V> m, final int origin, final int fence, final int est, final int expectedModCount) {
            this.map = m;
            this.index = origin;
            this.fence = fence;
            this.est = est;
            this.expectedModCount = expectedModCount;
        }
        
        final int getFence() {
            int hi;
            if ((hi = this.fence) < 0) {
                final HashMapPrimitive<K, V> m = this.map;
                this.est = m.size;
                this.expectedModCount = m.modCount;
                final Node<K, V>[] tab = m.table;
                final int fence = (tab == null) ? 0 : tab.length;
                this.fence = fence;
                hi = fence;
            }
            return hi;
        }
        
        public final long estimateSize() {
            this.getFence();
            return this.est;
        }
    }
    
    static final class KeySpliterator<K, V> extends HashNativeSpliterator<K, V> implements Spliterator<K>
    {
        KeySpliterator(final HashMapPrimitive<K, V> m, final int origin, final int fence, final int est, final int expectedModCount) {
            super(m, origin, fence, est, expectedModCount);
        }
        
        @Override
        public KeySpliterator<K, V> trySplit() {
            final int hi = this.getFence();
            final int lo = this.index;
            final int mid = lo + hi >>> 1;
            KeySpliterator<K, V> keySpliterator;
            if (lo >= mid || this.current != null) {
                keySpliterator = null;
            }
            else {
                final HashMapPrimitive<K, V> map;
                final int origin;
                final int n;
                keySpliterator = new KeySpliterator<K, V>((HashMapPrimitive<Object, Object>)map, origin, n, this.est >>>= 1, this.expectedModCount);
                map = this.map;
                origin = lo;
                n = mid;
                this.index = n;
            }
            return keySpliterator;
        }
        
        @Override
        public void forEachRemaining(final Consumer<? super K> action) {
            if (action == null) {
                throw new NullPointerException();
            }
            final HashMapPrimitive<K, V> m = this.map;
            final Node<K, V>[] tab = m.table;
            int hi;
            int mc;
            if ((hi = this.fence) < 0) {
                final int modCount = m.modCount;
                this.expectedModCount = modCount;
                mc = modCount;
                final int fence = (tab == null) ? 0 : tab.length;
                this.fence = fence;
                hi = fence;
            }
            else {
                mc = this.expectedModCount;
            }
            int i;
            if (tab != null && tab.length >= hi && (i = this.index) >= 0) {
                final int n = i;
                final int index = hi;
                this.index = index;
                if (n < index || this.current != null) {
                    Node<K, V> p = this.current;
                    this.current = null;
                    do {
                        if (p == null) {
                            p = tab[i++];
                        }
                        else {
                            action.accept(p.key);
                            p = p.next;
                        }
                    } while (p != null || i < hi);
                    if (m.modCount != mc) {
                        throw new ConcurrentModificationException();
                    }
                }
            }
        }
        
        @Override
        public boolean tryAdvance(final Consumer<? super K> action) {
            if (action == null) {
                throw new NullPointerException();
            }
            final Node<K, V>[] tab = this.map.table;
            final int hi;
            if (tab != null && tab.length >= (hi = this.getFence()) && this.index >= 0) {
                while (this.current != null || this.index < hi) {
                    if (this.current == null) {
                        this.current = tab[this.index++];
                    }
                    else {
                        final K k = this.current.key;
                        this.current = this.current.next;
                        action.accept(k);
                        if (this.map.modCount != this.expectedModCount) {
                            throw new ConcurrentModificationException();
                        }
                        return true;
                    }
                }
            }
            return false;
        }
        
        @Override
        public int characteristics() {
            return ((this.fence < 0 || this.est == this.map.size) ? 64 : 0) | 0x1;
        }
    }
    
    static final class ValueSpliterator<K, V> extends HashNativeSpliterator<K, V> implements Spliterator<V>
    {
        ValueSpliterator(final HashMapPrimitive<K, V> m, final int origin, final int fence, final int est, final int expectedModCount) {
            super(m, origin, fence, est, expectedModCount);
        }
        
        @Override
        public ValueSpliterator<K, V> trySplit() {
            final int hi = this.getFence();
            final int lo = this.index;
            final int mid = lo + hi >>> 1;
            ValueSpliterator<K, V> valueSpliterator;
            if (lo >= mid || this.current != null) {
                valueSpliterator = null;
            }
            else {
                final HashMapPrimitive<K, V> map;
                final int origin;
                final int n;
                valueSpliterator = new ValueSpliterator<K, V>((HashMapPrimitive<Object, Object>)map, origin, n, this.est >>>= 1, this.expectedModCount);
                map = this.map;
                origin = lo;
                n = mid;
                this.index = n;
            }
            return valueSpliterator;
        }
        
        @Override
        public void forEachRemaining(final Consumer<? super V> action) {
            if (action == null) {
                throw new NullPointerException();
            }
            final HashMapPrimitive<K, V> m = this.map;
            final Node<K, V>[] tab = m.table;
            int hi;
            int mc;
            if ((hi = this.fence) < 0) {
                final int modCount = m.modCount;
                this.expectedModCount = modCount;
                mc = modCount;
                final int fence = (tab == null) ? 0 : tab.length;
                this.fence = fence;
                hi = fence;
            }
            else {
                mc = this.expectedModCount;
            }
            int i;
            if (tab != null && tab.length >= hi && (i = this.index) >= 0) {
                final int n = i;
                final int index = hi;
                this.index = index;
                if (n < index || this.current != null) {
                    Node<K, V> p = this.current;
                    this.current = null;
                    do {
                        if (p == null) {
                            p = tab[i++];
                        }
                        else {
                            action.accept(p.value);
                            p = p.next;
                        }
                    } while (p != null || i < hi);
                    if (m.modCount != mc) {
                        throw new ConcurrentModificationException();
                    }
                }
            }
        }
        
        @Override
        public boolean tryAdvance(final Consumer<? super V> action) {
            if (action == null) {
                throw new NullPointerException();
            }
            final Node<K, V>[] tab = this.map.table;
            final int hi;
            if (tab != null && tab.length >= (hi = this.getFence()) && this.index >= 0) {
                while (this.current != null || this.index < hi) {
                    if (this.current == null) {
                        this.current = tab[this.index++];
                    }
                    else {
                        final V v = this.current.value;
                        this.current = this.current.next;
                        action.accept(v);
                        if (this.map.modCount != this.expectedModCount) {
                            throw new ConcurrentModificationException();
                        }
                        return true;
                    }
                }
            }
            return false;
        }
        
        @Override
        public int characteristics() {
            return (this.fence < 0 || this.est == this.map.size) ? 64 : 0;
        }
    }
    
    static final class EntrySpliterator<K, V> extends HashNativeSpliterator<K, V> implements Spliterator<Map.Entry<K, V>>
    {
        EntrySpliterator(final HashMapPrimitive<K, V> m, final int origin, final int fence, final int est, final int expectedModCount) {
            super(m, origin, fence, est, expectedModCount);
        }
        
        @Override
        public EntrySpliterator<K, V> trySplit() {
            final int hi = this.getFence();
            final int lo = this.index;
            final int mid = lo + hi >>> 1;
            EntrySpliterator<K, V> entrySpliterator;
            if (lo >= mid || this.current != null) {
                entrySpliterator = null;
            }
            else {
                final HashMapPrimitive<K, V> map;
                final int origin;
                final int n;
                entrySpliterator = new EntrySpliterator<K, V>((HashMapPrimitive<Object, Object>)map, origin, n, this.est >>>= 1, this.expectedModCount);
                map = this.map;
                origin = lo;
                n = mid;
                this.index = n;
            }
            return entrySpliterator;
        }
        
        @Override
        public void forEachRemaining(final Consumer<? super Map.Entry<K, V>> action) {
            if (action == null) {
                throw new NullPointerException();
            }
            final HashMapPrimitive<K, V> m = this.map;
            final Node<K, V>[] tab = m.table;
            int hi;
            int mc;
            if ((hi = this.fence) < 0) {
                final int modCount = m.modCount;
                this.expectedModCount = modCount;
                mc = modCount;
                final int fence = (tab == null) ? 0 : tab.length;
                this.fence = fence;
                hi = fence;
            }
            else {
                mc = this.expectedModCount;
            }
            int i;
            if (tab != null && tab.length >= hi && (i = this.index) >= 0) {
                final int n = i;
                final int index = hi;
                this.index = index;
                if (n < index || this.current != null) {
                    Node<K, V> p = this.current;
                    this.current = null;
                    do {
                        if (p == null) {
                            p = tab[i++];
                        }
                        else {
                            action.accept(p);
                            p = p.next;
                        }
                    } while (p != null || i < hi);
                    if (m.modCount != mc) {
                        throw new ConcurrentModificationException();
                    }
                }
            }
        }
        
        @Override
        public boolean tryAdvance(final Consumer<? super Map.Entry<K, V>> action) {
            if (action == null) {
                throw new NullPointerException();
            }
            final Node<K, V>[] tab = this.map.table;
            final int hi;
            if (tab != null && tab.length >= (hi = this.getFence()) && this.index >= 0) {
                while (this.current != null || this.index < hi) {
                    if (this.current == null) {
                        this.current = tab[this.index++];
                    }
                    else {
                        final Node<K, V> e = this.current;
                        this.current = this.current.next;
                        action.accept(e);
                        if (this.map.modCount != this.expectedModCount) {
                            throw new ConcurrentModificationException();
                        }
                        return true;
                    }
                }
            }
            return false;
        }
        
        @Override
        public int characteristics() {
            return ((this.fence < 0 || this.est == this.map.size) ? 64 : 0) | 0x1;
        }
    }
    
    static class Entry<K, V> extends Node<K, V>
    {
        Entry<K, V> before;
        Entry<K, V> after;
        
        Entry(final int hash, final K key, final V value, final Node<K, V> next) {
            super(hash, key, value, next);
        }
    }
    
    static final class TreeNode<K, V> extends Entry<K, V>
    {
        TreeNode<K, V> parent;
        TreeNode<K, V> left;
        TreeNode<K, V> right;
        TreeNode<K, V> prev;
        boolean red;
        
        TreeNode(final int hash, final K key, final V val, final Node<K, V> next) {
            super(hash, key, val, next);
        }
        
        final TreeNode<K, V> root() {
            TreeNode<K, V> r;
            TreeNode<K, V> p;
            for (r = this; (p = r.parent) != null; r = p) {}
            return r;
        }
        
        static <K, V> void moveRootToFront(final Node<K, V>[] tab, final TreeNode<K, V> root) {
            final int n;
            if (root != null && tab != null && (n = tab.length) > 0) {
                final int index = n - 1 & root.hash;
                final TreeNode<K, V> first = (TreeNode)tab[index];
                if (root != first) {
                    tab[index] = root;
                    final TreeNode<K, V> rp = root.prev;
                    final Node<K, V> rn;
                    if ((rn = root.next) != null) {
                        ((TreeNode)rn).prev = (TreeNode<K, V>)rp;
                    }
                    if (rp != null) {
                        rp.next = rn;
                    }
                    if (first != null) {
                        first.prev = root;
                    }
                    root.next = first;
                    root.prev = null;
                }
                assert checkInvariants(root);
            }
        }
        
        final TreeNode<K, V> find(final int h, final Object k, Class<?> kc) {
            TreeNode<K, V> p = this;
            do {
                final TreeNode<K, V> pl = p.left;
                final TreeNode<K, V> pr = p.right;
                final int ph;
                if ((ph = p.hash) > h) {
                    p = pl;
                }
                else if (ph < h) {
                    p = pr;
                }
                else {
                    final K pk;
                    if ((pk = p.key) == k || (k != null && k.equals(pk))) {
                        return p;
                    }
                    if (pl == null) {
                        p = pr;
                    }
                    else if (pr == null) {
                        p = pl;
                    }
                    else {
                        final int dir;
                        if ((kc != null || (kc = ((k != null) ? k.getClass() : null)) != null) && (dir = HashMapPrimitive.compareComparables(k, pk)) != 0) {
                            p = ((dir < 0) ? pl : pr);
                        }
                        else {
                            final TreeNode<K, V> q;
                            if ((q = pr.find(h, k, kc)) != null) {
                                return q;
                            }
                            p = pl;
                        }
                    }
                }
            } while (p != null);
            return null;
        }
        
        final TreeNode<K, V> getTreeNode(final int h, final Object k) {
            return ((this.parent != null) ? this.root() : this).find(h, k, null);
        }
        
        static int tieBreakOrder(final Object a, final Object b) {
            int d;
            if (a == null || b == null || (d = a.getClass().getName().compareTo(b.getClass().getName())) == 0) {
                d = ((System.identityHashCode(a) <= System.identityHashCode(b)) ? -1 : 1);
            }
            return d;
        }
        
        final void treeify(final Node<K, V>[] tab) {
            TreeNode<K, V> root = null;
            TreeNode<K, V> next;
            for (TreeNode<K, V> x = this; x != null; x = next) {
                next = (TreeNode)x.next;
                final TreeNode<K, V> treeNode = x;
                final TreeNode<K, V> treeNode2 = x;
                final TreeNode<K, V> treeNode3 = null;
                treeNode2.right = treeNode3;
                treeNode.left = treeNode3;
                if (root == null) {
                    x.parent = null;
                    x.red = false;
                    root = x;
                }
                else {
                    final K k = x.key;
                    final int h = x.hash;
                    Class<?> kc = null;
                    TreeNode<K, V> p = root;
                    int dir;
                    TreeNode<K, V> xp;
                    do {
                        final K pk = p.key;
                        final int ph;
                        if ((ph = p.hash) > h) {
                            dir = -1;
                        }
                        else if (ph < h) {
                            dir = 1;
                        }
                        else if ((kc == null && (kc = k.getClass()) == null) || (dir = HashMapPrimitive.compareComparables(k, pk)) == 0) {
                            dir = tieBreakOrder(k, pk);
                        }
                        xp = p;
                    } while ((p = ((dir <= 0) ? p.left : p.right)) != null);
                    x.parent = xp;
                    if (dir <= 0) {
                        xp.left = x;
                    }
                    else {
                        xp.right = x;
                    }
                    root = balanceInsertion(root, x);
                }
            }
            moveRootToFront(tab, root);
        }
        
        final Node<K, V> untreeify(final HashMapPrimitive<K, V> map) {
            Node<K, V> hd = null;
            Node<K, V> tl = null;
            for (Node<K, V> q = this; q != null; q = q.next) {
                final Node<K, V> p = map.replacementNode(q, null);
                if (tl == null) {
                    hd = p;
                }
                else {
                    tl.next = p;
                }
                tl = p;
            }
            return hd;
        }
        
        final TreeNode<K, V> putTreeVal(final HashMapPrimitive<K, V> map, final Node<K, V>[] tab, final int h, final K k, final V v) {
            Class<?> kc = null;
            boolean searched = false;
            TreeNode<K, V> p;
            final TreeNode<K, V> root = p = ((this.parent != null) ? this.root() : this);
            while (true) {
                final int ph;
                int dir;
                if ((ph = p.hash) > h) {
                    dir = -1;
                }
                else if (ph < h) {
                    dir = 1;
                }
                else {
                    final K pk;
                    if ((pk = p.key) == k || (k != null && k.equals(pk))) {
                        return p;
                    }
                    if ((kc == null && (kc = k.getClass()) == null) || (dir = HashMapPrimitive.compareComparables(k, pk)) == 0) {
                        if (!searched) {
                            searched = true;
                            TreeNode<K, V> ch;
                            TreeNode<K, V> q;
                            if (((ch = p.left) != null && (q = ch.find(h, k, kc)) != null) || ((ch = p.right) != null && (q = ch.find(h, k, kc)) != null)) {
                                return q;
                            }
                        }
                        dir = tieBreakOrder(k, pk);
                    }
                }
                final TreeNode<K, V> xp = p;
                if ((p = ((dir <= 0) ? p.left : p.right)) == null) {
                    final Node<K, V> xpn = xp.next;
                    final TreeNode<K, V> x = map.newTreeNode(h, k, v, xpn);
                    if (dir <= 0) {
                        xp.left = x;
                    }
                    else {
                        xp.right = x;
                    }
                    xp.next = x;
                    final TreeNode<K, V> treeNode = x;
                    final TreeNode<K, V> treeNode2 = x;
                    final TreeNode<K, V> treeNode3 = xp;
                    treeNode2.prev = treeNode3;
                    treeNode.parent = treeNode3;
                    if (xpn != null) {
                        ((TreeNode)xpn).prev = x;
                    }
                    moveRootToFront(tab, (TreeNode<K, V>)balanceInsertion((TreeNode<K, V>)root, (TreeNode<K, V>)x));
                    return null;
                }
            }
        }
        
        final void removeTreeNode(final HashMapPrimitive<K, V> map, final Node<K, V>[] tab, final boolean movable) {
            final int n;
            if (tab == null || (n = tab.length) == 0) {
                return;
            }
            final int index = n - 1 & this.hash;
            TreeNode<K, V> root;
            TreeNode<K, V> first = root = (TreeNode)tab[index];
            final TreeNode<K, V> succ = (TreeNode)this.next;
            final TreeNode<K, V> pred = this.prev;
            if (pred == null) {
                first = (TreeNode<K, V>)(tab[index] = succ);
            }
            else {
                pred.next = succ;
            }
            if (succ != null) {
                succ.prev = pred;
            }
            if (first == null) {
                return;
            }
            if (root.parent != null) {
                root = root.root();
            }
            final TreeNode<K, V> rl;
            if (root == null || (movable && (root.right == null || (rl = root.left) == null || rl.left == null))) {
                tab[index] = first.untreeify(map);
                return;
            }
            final TreeNode<K, V> p = this;
            final TreeNode<K, V> pl = this.left;
            final TreeNode<K, V> pr = this.right;
            TreeNode<K, V> replacement;
            if (pl != null && pr != null) {
                TreeNode<K, V> s;
                TreeNode<K, V> sl;
                for (s = pr; (sl = s.left) != null; s = sl) {}
                final boolean c = s.red;
                s.red = p.red;
                p.red = c;
                final TreeNode<K, V> sr = s.right;
                final TreeNode<K, V> pp = p.parent;
                if (s == pr) {
                    p.parent = s;
                    s.right = p;
                }
                else {
                    final TreeNode<K, V> sp = s.parent;
                    if ((p.parent = sp) != null) {
                        if (s == sp.left) {
                            sp.left = p;
                        }
                        else {
                            sp.right = p;
                        }
                    }
                    if ((s.right = pr) != null) {
                        pr.parent = s;
                    }
                }
                p.left = null;
                if ((p.right = sr) != null) {
                    sr.parent = p;
                }
                if ((s.left = pl) != null) {
                    pl.parent = s;
                }
                if ((s.parent = pp) == null) {
                    root = s;
                }
                else if (p == pp.left) {
                    pp.left = s;
                }
                else {
                    pp.right = s;
                }
                if (sr != null) {
                    replacement = sr;
                }
                else {
                    replacement = p;
                }
            }
            else if (pl != null) {
                replacement = pl;
            }
            else if (pr != null) {
                replacement = pr;
            }
            else {
                replacement = p;
            }
            if (replacement != p) {
                final TreeNode<K, V> treeNode = replacement;
                final TreeNode<K, V> parent = p.parent;
                treeNode.parent = parent;
                final TreeNode<K, V> pp2 = parent;
                if (pp2 == null) {
                    (root = replacement).red = false;
                }
                else if (p == pp2.left) {
                    pp2.left = replacement;
                }
                else {
                    pp2.right = replacement;
                }
                final TreeNode<K, V> treeNode2 = p;
                final TreeNode<K, V> treeNode3 = p;
                final TreeNode<K, V> treeNode4 = p;
                final TreeNode<K, V> left = null;
                treeNode4.parent = left;
                treeNode3.right = left;
                treeNode2.left = left;
            }
            final TreeNode<K, V> r = p.red ? root : balanceDeletion(root, replacement);
            if (replacement == p) {
                final TreeNode<K, V> pp3 = p.parent;
                p.parent = null;
                if (pp3 != null) {
                    if (p == pp3.left) {
                        pp3.left = null;
                    }
                    else if (p == pp3.right) {
                        pp3.right = null;
                    }
                }
            }
            if (movable) {
                moveRootToFront(tab, r);
            }
        }
        
        final void split(final HashMapPrimitive<K, V> map, final Node<K, V>[] tab, final int index, final int bit) {
            final TreeNode<K, V> b = this;
            TreeNode<K, V> loHead = null;
            TreeNode<K, V> loTail = null;
            TreeNode<K, V> hiHead = null;
            TreeNode<K, V> hiTail = null;
            int lc = 0;
            int hc = 0;
            TreeNode<K, V> next;
            for (TreeNode<K, V> e = b; e != null; e = next) {
                next = (TreeNode)e.next;
                e.next = null;
                if ((e.hash & bit) == 0x0) {
                    if ((e.prev = loTail) == null) {
                        loHead = e;
                    }
                    else {
                        loTail.next = e;
                    }
                    loTail = e;
                    ++lc;
                }
                else {
                    if ((e.prev = hiTail) == null) {
                        hiHead = e;
                    }
                    else {
                        hiTail.next = e;
                    }
                    hiTail = e;
                    ++hc;
                }
            }
            if (loHead != null) {
                if (lc <= 6) {
                    tab[index] = loHead.untreeify(map);
                }
                else {
                    tab[index] = loHead;
                    if (hiHead != null) {
                        loHead.treeify(tab);
                    }
                }
            }
            if (hiHead != null) {
                if (hc <= 6) {
                    tab[index + bit] = hiHead.untreeify(map);
                }
                else {
                    tab[index + bit] = hiHead;
                    if (loHead != null) {
                        hiHead.treeify(tab);
                    }
                }
            }
        }
        
        static <K, V> TreeNode<K, V> rotateLeft(TreeNode<K, V> root, final TreeNode<K, V> p) {
            final TreeNode<K, V> r;
            if (p != null && (r = p.right) != null) {
                final TreeNode<K, V> left = r.left;
                p.right = left;
                final TreeNode<K, V> rl;
                if ((rl = left) != null) {
                    rl.parent = p;
                }
                final TreeNode<K, V> treeNode = r;
                final TreeNode<K, V> parent = p.parent;
                treeNode.parent = parent;
                final TreeNode<K, V> pp;
                if ((pp = parent) == null) {
                    (root = r).red = false;
                }
                else if (pp.left == p) {
                    pp.left = r;
                }
                else {
                    pp.right = r;
                }
                r.left = p;
                p.parent = r;
            }
            return root;
        }
        
        static <K, V> TreeNode<K, V> rotateRight(TreeNode<K, V> root, final TreeNode<K, V> p) {
            final TreeNode<K, V> l;
            if (p != null && (l = p.left) != null) {
                final TreeNode<K, V> right = l.right;
                p.left = right;
                final TreeNode<K, V> lr;
                if ((lr = right) != null) {
                    lr.parent = p;
                }
                final TreeNode<K, V> treeNode = l;
                final TreeNode<K, V> parent = p.parent;
                treeNode.parent = parent;
                final TreeNode<K, V> pp;
                if ((pp = parent) == null) {
                    (root = l).red = false;
                }
                else if (pp.right == p) {
                    pp.right = l;
                }
                else {
                    pp.left = l;
                }
                l.right = p;
                p.parent = l;
            }
            return root;
        }
        
        static <K, V> TreeNode<K, V> balanceInsertion(TreeNode<K, V> root, TreeNode<K, V> x) {
            x.red = true;
            TreeNode<K, V> xp;
            while ((xp = x.parent) != null) {
                TreeNode<K, V> xpp;
                if (!xp.red || (xpp = xp.parent) == null) {
                    return root;
                }
                final TreeNode<K, V> xppl;
                if (xp == (xppl = xpp.left)) {
                    final TreeNode<K, V> xppr;
                    if ((xppr = xpp.right) != null && xppr.red) {
                        xppr.red = false;
                        xp.red = false;
                        xpp.red = true;
                        x = xpp;
                    }
                    else {
                        if (x == xp.right) {
                            root = (TreeNode<K, V>)rotateLeft((TreeNode<Object, Object>)root, (TreeNode<Object, Object>)(x = xp));
                            xpp = (((xp = x.parent) == null) ? null : xp.parent);
                        }
                        if (xp == null) {
                            continue;
                        }
                        xp.red = false;
                        if (xpp == null) {
                            continue;
                        }
                        xpp.red = true;
                        root = (TreeNode<K, V>)rotateRight((TreeNode<Object, Object>)root, (TreeNode<Object, Object>)xpp);
                    }
                }
                else if (xppl != null && xppl.red) {
                    xppl.red = false;
                    xp.red = false;
                    xpp.red = true;
                    x = xpp;
                }
                else {
                    if (x == xp.left) {
                        root = (TreeNode<K, V>)rotateRight((TreeNode<Object, Object>)root, (TreeNode<Object, Object>)(x = xp));
                        xpp = (((xp = x.parent) == null) ? null : xp.parent);
                    }
                    if (xp == null) {
                        continue;
                    }
                    xp.red = false;
                    if (xpp == null) {
                        continue;
                    }
                    xpp.red = true;
                    root = (TreeNode<K, V>)rotateLeft((TreeNode<Object, Object>)root, (TreeNode<Object, Object>)xpp);
                }
            }
            x.red = false;
            return x;
        }
        
        static <K, V> TreeNode<K, V> balanceDeletion(TreeNode<K, V> root, TreeNode<K, V> x) {
            while (x != null && x != root) {
                TreeNode<K, V> xp;
                if ((xp = x.parent) == null) {
                    x.red = false;
                    return x;
                }
                if (x.red) {
                    x.red = false;
                    return root;
                }
                TreeNode<K, V> xpl;
                if ((xpl = xp.left) == x) {
                    TreeNode<K, V> xpr;
                    if ((xpr = xp.right) != null && xpr.red) {
                        xpr.red = false;
                        xp.red = true;
                        root = (TreeNode<K, V>)rotateLeft((TreeNode<Object, Object>)root, (TreeNode<Object, Object>)xp);
                        xpr = (((xp = x.parent) == null) ? null : xp.right);
                    }
                    if (xpr == null) {
                        x = xp;
                    }
                    else {
                        final TreeNode<K, V> sl = xpr.left;
                        TreeNode<K, V> sr = xpr.right;
                        if ((sr == null || !sr.red) && (sl == null || !sl.red)) {
                            xpr.red = true;
                            x = xp;
                        }
                        else {
                            if (sr == null || !sr.red) {
                                if (sl != null) {
                                    sl.red = false;
                                }
                                xpr.red = true;
                                root = (TreeNode<K, V>)rotateRight((TreeNode<Object, Object>)root, (TreeNode<Object, Object>)xpr);
                                xpr = (((xp = x.parent) == null) ? null : xp.right);
                            }
                            if (xpr != null) {
                                xpr.red = (xp != null && xp.red);
                                if ((sr = xpr.right) != null) {
                                    sr.red = false;
                                }
                            }
                            if (xp != null) {
                                xp.red = false;
                                root = (TreeNode<K, V>)rotateLeft((TreeNode<Object, Object>)root, (TreeNode<Object, Object>)xp);
                            }
                            x = root;
                        }
                    }
                }
                else {
                    if (xpl != null && xpl.red) {
                        xpl.red = false;
                        xp.red = true;
                        root = (TreeNode<K, V>)rotateRight((TreeNode<Object, Object>)root, (TreeNode<Object, Object>)xp);
                        xpl = (((xp = x.parent) == null) ? null : xp.left);
                    }
                    if (xpl == null) {
                        x = xp;
                    }
                    else {
                        TreeNode<K, V> sl = xpl.left;
                        final TreeNode<K, V> sr = xpl.right;
                        if ((sl == null || !sl.red) && (sr == null || !sr.red)) {
                            xpl.red = true;
                            x = xp;
                        }
                        else {
                            if (sl == null || !sl.red) {
                                if (sr != null) {
                                    sr.red = false;
                                }
                                xpl.red = true;
                                root = (TreeNode<K, V>)rotateLeft((TreeNode<Object, Object>)root, (TreeNode<Object, Object>)xpl);
                                xpl = (((xp = x.parent) == null) ? null : xp.left);
                            }
                            if (xpl != null) {
                                xpl.red = (xp != null && xp.red);
                                if ((sl = xpl.left) != null) {
                                    sl.red = false;
                                }
                            }
                            if (xp != null) {
                                xp.red = false;
                                root = (TreeNode<K, V>)rotateRight((TreeNode<Object, Object>)root, (TreeNode<Object, Object>)xp);
                            }
                            x = root;
                        }
                    }
                }
            }
            return root;
        }
        
        static <K, V> boolean checkInvariants(final TreeNode<K, V> t) {
            final TreeNode<K, V> tp = t.parent;
            final TreeNode<K, V> tl = t.left;
            final TreeNode<K, V> tr = t.right;
            final TreeNode<K, V> tb = t.prev;
            final TreeNode<K, V> tn = (TreeNode)t.next;
            return (tb == null || tb.next == t) && (tn == null || tn.prev == t) && (tp == null || t == tp.left || t == tp.right) && (tl == null || (tl.parent == t && tl.hash <= t.hash)) && (tr == null || (tr.parent == t && tr.hash >= t.hash)) && (!t.red || tl == null || !tl.red || tr == null || !tr.red) && (tl == null || checkInvariants((TreeNode<Object, Object>)tl)) && (tr == null || checkInvariants((TreeNode<Object, Object>)tr));
        }
    }
}
