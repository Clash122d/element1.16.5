// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mvstore.rtree;

import ru.elementcraft.commons.__libraries__.h2.mvstore.CursorPos;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.mvstore.RootReference;
import java.util.Collection;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.mvstore.Page;
import ru.elementcraft.commons.__libraries__.h2.mvstore.type.DataType;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.h2.mvstore.MVMap;

public final class MVRTreeMap<V> extends MVMap<Spatial, V>
{
    private final SpatialDataType keyType;
    private boolean quadraticSplit;
    
    public MVRTreeMap(final Map<String, Object> map, final SpatialDataType keyType, final DataType<V> dataType) {
        super(map, (DataType<Object>)keyType, dataType);
        this.keyType = keyType;
        this.quadraticSplit = Boolean.parseBoolean(String.valueOf(map.get("quadraticSplit")));
    }
    
    private MVRTreeMap(final MVRTreeMap<V> mvrTreeMap) {
        super(mvrTreeMap);
        this.keyType = mvrTreeMap.keyType;
        this.quadraticSplit = mvrTreeMap.quadraticSplit;
    }
    
    public MVRTreeMap<V> cloneIt() {
        return new MVRTreeMap<V>(this);
    }
    
    public RTreeCursor<V> findIntersectingKeys(final Spatial spatial) {
        return new IntersectsRTreeCursor<V>(this.getRootPage(), spatial, this.keyType);
    }
    
    public RTreeCursor<V> findContainedKeys(final Spatial spatial) {
        return new ContainsRTreeCursor<V>(this.getRootPage(), spatial, this.keyType);
    }
    
    private boolean contains(final Page<Spatial, V> page, final int n, final Spatial spatial) {
        return this.keyType.contains(page.getKey(n), spatial);
    }
    
    @Override
    public V get(final Page<Spatial, V> page, final Spatial spatial) {
        final int keyCount = page.getKeyCount();
        if (!page.isLeaf()) {
            for (int i = 0; i < keyCount; ++i) {
                if (this.contains(page, i, spatial)) {
                    final Object value = this.get(page.getChildPage(i), spatial);
                    if (value != null) {
                        return (V)value;
                    }
                }
            }
        }
        else {
            for (int j = 0; j < keyCount; ++j) {
                if (this.keyType.equals((Spatial)page.getKey(j), spatial)) {
                    return (V)page.getValue(j);
                }
            }
        }
        return null;
    }
    
    @Override
    public V remove(final Object o) {
        return this.operate((Spatial)o, null, DecisionMaker.REMOVE);
    }
    
    @Override
    public V operate(final Spatial spatial, final V v, final DecisionMaker<? super V> decisionMaker) {
        int n = 0;
        final ArrayList list = this.isPersistent() ? new ArrayList() : null;
        while (true) {
            final RootReference<Spatial, V> flushAndGetRoot = this.flushAndGetRoot();
            if (n++ == 0 && !flushAndGetRoot.isLockedByCurrentThread()) {
                this.beforeWrite();
            }
            final Page<K, V> root = (Page<K, V>)flushAndGetRoot.root;
            if (list != null && root.getTotalCount() > 0L) {
                list.add(root);
            }
            Cloneable cloneable = root.copy();
            final Object operate = this.operate((Page<Spatial, Object>)cloneable, spatial, v, (DecisionMaker<? super Object>)decisionMaker, list);
            if (!((Page)cloneable).isLeaf() && ((Page)cloneable).getTotalCount() == 0L) {
                if (list != null) {
                    list.add(cloneable);
                }
                cloneable = this.createEmptyLeaf();
            }
            else if (((Page)cloneable).getKeyCount() > this.store.getKeysPerPage() || (((Page)cloneable).getMemory() > this.store.getMaxPageSize() && ((Page)cloneable).getKeyCount() > 3)) {
                final long totalCount = ((Page)cloneable).getTotalCount();
                final Page<Spatial, V> split = this.split((Page<Spatial, V>)cloneable);
                final Spatial bounds = this.getBounds((Page<Spatial, V>)cloneable);
                final Spatial bounds2 = this.getBounds((Page<Spatial, V>)split);
                final Spatial[] array = ((Page<Spatial, V>)cloneable).createKeyStorage(2);
                array[0] = bounds;
                array[1] = bounds2;
                final Page.PageReference<Spatial, Object>[] refStorage = Page.createRefStorage(3);
                refStorage[0] = new Page.PageReference<Spatial, Object>((Page<Spatial, Object>)cloneable);
                refStorage[1] = new Page.PageReference<Spatial, Object>((Page<Spatial, Object>)split);
                refStorage[2] = Page.PageReference.empty();
                cloneable = Page.createNode((MVMap<Spatial, Object>)this, array, refStorage, totalCount, 0);
                if (this.isPersistent()) {
                    this.store.registerUnsavedMemory(((Page)cloneable).getMemory());
                }
            }
            if (list == null) {
                if (MVMap.updateRoot((RootReference<Object, Object>)flushAndGetRoot, (Page<Object, Object>)cloneable, n)) {
                    return (V)operate;
                }
            }
            else {
                final RootReference<Spatial, V> tryLock = this.tryLock(flushAndGetRoot, n);
                if (tryLock != null) {
                    try {
                        final long version = tryLock.version;
                        int n2 = 0;
                        for (final Page page : list) {
                            if (!page.isRemoved()) {
                                n2 += page.removePage(version);
                            }
                        }
                        if (this.isPersistent()) {
                            this.store.registerUnsavedMemory(n2);
                        }
                    }
                    finally {
                        this.unlockRoot((Page<Spatial, V>)cloneable);
                    }
                    return (V)operate;
                }
                list.clear();
            }
            decisionMaker.reset();
        }
    }
    
    private V operate(final Page<Spatial, V> page, final Spatial spatial, final V v, final DecisionMaker<? super V> decisionMaker, final Collection<Page<Spatial, V>> collection) {
        if (page.isLeaf()) {
            int n = -1;
            for (int keyCount = page.getKeyCount(), i = 0; i < keyCount; ++i) {
                if (this.keyType.equals((Spatial)page.getKey(i), spatial)) {
                    n = i;
                }
            }
            final Object o = (n < 0) ? null : page.getValue(n);
            switch (decisionMaker.decide((V)o, v)) {
                case REMOVE: {
                    if (n >= 0) {
                        page.remove(n);
                        break;
                    }
                    break;
                }
                case PUT: {
                    final V selectValue = decisionMaker.selectValue(o, v);
                    if (n < 0) {
                        page.insertLeaf(page.getKeyCount(), spatial, selectValue);
                        break;
                    }
                    page.setKey(n, spatial);
                    page.setValue(n, selectValue);
                    break;
                }
            }
            return (V)o;
        }
        int n2 = -1;
        for (int j = 0; j < page.getKeyCount(); ++j) {
            if (this.contains(page, j, spatial)) {
                if (this.get(page.getChildPage(j), spatial) != null) {
                    n2 = j;
                    break;
                }
                if (n2 < 0) {
                    n2 = j;
                }
            }
        }
        if (n2 < 0) {
            float n3 = Float.MAX_VALUE;
            for (int k = 0; k < page.getKeyCount(); ++k) {
                final float areaIncrease = this.keyType.getAreaIncrease(page.getKey(k), spatial);
                if (areaIncrease < n3) {
                    n2 = k;
                    n3 = areaIncrease;
                }
            }
        }
        final Page childPage = page.getChildPage(n2);
        if (collection != null) {
            collection.add(childPage);
        }
        final Page copy = childPage.copy();
        Object o2;
        if (copy.getKeyCount() > this.store.getKeysPerPage() || (copy.getMemory() > this.store.getMaxPageSize() && copy.getKeyCount() > 4)) {
            final Page<Spatial, V> split = this.split(copy);
            page.setKey(n2, this.getBounds(copy));
            page.setChild(n2, copy);
            page.insertNode(n2, this.getBounds(split), split);
            o2 = this.operate((Page<Spatial, Object>)page, spatial, v, (DecisionMaker<? super Object>)decisionMaker, (Collection<Page<Spatial, Object>>)collection);
        }
        else {
            o2 = this.operate(copy, spatial, v, (DecisionMaker<? super Object>)decisionMaker, (Collection<Page<Spatial, Object>>)collection);
            final Spatial spatial2 = page.getKey(n2);
            if (!this.keyType.contains(spatial2, spatial)) {
                final Spatial boundingBox = this.keyType.createBoundingBox(spatial2);
                this.keyType.increaseBounds(boundingBox, spatial);
                page.setKey(n2, boundingBox);
            }
            if (copy.getTotalCount() > 0L) {
                page.setChild(n2, copy);
            }
            else {
                page.remove(n2);
            }
        }
        return (V)o2;
    }
    
    private Spatial getBounds(final Page<Spatial, V> page) {
        final Spatial boundingBox = this.keyType.createBoundingBox((Spatial)page.getKey(0));
        for (int keyCount = page.getKeyCount(), i = 1; i < keyCount; ++i) {
            this.keyType.increaseBounds(boundingBox, (Spatial)page.getKey(i));
        }
        return boundingBox;
    }
    
    @Override
    public V put(final Spatial spatial, final V v) {
        return this.operate(spatial, v, DecisionMaker.PUT);
    }
    
    public void add(final Spatial spatial, final V v) {
        this.operate(spatial, v, DecisionMaker.PUT);
    }
    
    private Page<Spatial, V> split(final Page<Spatial, V> page) {
        return this.quadraticSplit ? this.splitQuadratic(page) : this.splitLinear(page);
    }
    
    private Page<Spatial, V> splitLinear(final Page<Spatial, V> page) {
        final int keyCount = page.getKeyCount();
        final ArrayList list = new ArrayList<Spatial>(keyCount);
        for (int i = 0; i < keyCount; ++i) {
            list.add((Spatial)page.getKey(i));
        }
        final int[] extremes = this.keyType.getExtremes((ArrayList<Spatial>)list);
        if (extremes == null) {
            return this.splitQuadratic(page);
        }
        final Page<Spatial, V> page2 = this.newPage(page.isLeaf());
        final Page<Spatial, V> page3 = this.newPage(page.isLeaf());
        move(page, page2, extremes[0]);
        if (extremes[1] > extremes[0]) {
            final int[] array = extremes;
            final int n = 1;
            --array[n];
        }
        move(page, page3, extremes[1]);
        final Spatial boundingBox = this.keyType.createBoundingBox(page2.getKey(0));
        final Spatial boundingBox2 = this.keyType.createBoundingBox(page3.getKey(0));
        while (page.getKeyCount() > 0) {
            final Spatial spatial = page.getKey(0);
            if (this.keyType.getAreaIncrease(boundingBox, spatial) < this.keyType.getAreaIncrease(boundingBox2, spatial)) {
                this.keyType.increaseBounds(boundingBox, spatial);
                move(page, page2, 0);
            }
            else {
                this.keyType.increaseBounds(boundingBox2, spatial);
                move(page, page3, 0);
            }
        }
        while (page3.getKeyCount() > 0) {
            move(page3, page, 0);
        }
        return page2;
    }
    
    private Page<Spatial, V> splitQuadratic(final Page<Spatial, V> page) {
        final Page<Spatial, V> page2 = this.newPage(page.isLeaf());
        final Page<Spatial, V> page3 = this.newPage(page.isLeaf());
        float n = Float.MIN_VALUE;
        int n2 = 0;
        int n3 = 0;
        for (int keyCount = page.getKeyCount(), i = 0; i < keyCount; ++i) {
            final Spatial spatial = page.getKey(i);
            for (int j = 0; j < keyCount; ++j) {
                if (i != j) {
                    final float combinedArea = this.keyType.getCombinedArea(spatial, page.getKey(j));
                    if (combinedArea > n) {
                        n = combinedArea;
                        n2 = i;
                        n3 = j;
                    }
                }
            }
        }
        move(page, page2, n2);
        if (n2 < n3) {
            --n3;
        }
        move(page, page3, n3);
        final Spatial boundingBox = this.keyType.createBoundingBox(page2.getKey(0));
        final Spatial boundingBox2 = this.keyType.createBoundingBox(page3.getKey(0));
        while (page.getKeyCount() > 0) {
            float n4 = 0.0f;
            float n5 = 0.0f;
            float n6 = 0.0f;
            int n7 = 0;
            for (int keyCount2 = page.getKeyCount(), k = 0; k < keyCount2; ++k) {
                final Spatial spatial2 = page.getKey(k);
                final float areaIncrease = this.keyType.getAreaIncrease(boundingBox, spatial2);
                final float areaIncrease2 = this.keyType.getAreaIncrease(boundingBox2, spatial2);
                final float abs = Math.abs(areaIncrease - areaIncrease2);
                if (abs > n4) {
                    n4 = abs;
                    n5 = areaIncrease;
                    n6 = areaIncrease2;
                    n7 = k;
                }
            }
            if (n5 < n6) {
                this.keyType.increaseBounds(boundingBox, (Spatial)page.getKey(n7));
                move(page, page2, n7);
            }
            else {
                this.keyType.increaseBounds(boundingBox2, (Spatial)page.getKey(n7));
                move(page, page3, n7);
            }
        }
        while (page3.getKeyCount() > 0) {
            move(page3, page, 0);
        }
        return page2;
    }
    
    private Page<Spatial, V> newPage(final boolean b) {
        final Page<Spatial, V> page = b ? this.createEmptyLeaf() : this.createEmptyNode();
        if (this.isPersistent()) {
            this.store.registerUnsavedMemory(page.getMemory());
        }
        return page;
    }
    
    private static <V> void move(final Page<Spatial, V> page, final Page<Spatial, V> page2, final int n) {
        final Spatial spatial = page.getKey(n);
        if (page.isLeaf()) {
            page2.insertLeaf(0, spatial, page.getValue(n));
        }
        else {
            page2.insertNode(0, spatial, page.getChildPage(n));
        }
        page.remove(n);
    }
    
    public void addNodeKeys(final ArrayList<Spatial> list, final Page<Spatial, V> page) {
        if (page != null && !page.isLeaf()) {
            for (int keyCount = page.getKeyCount(), i = 0; i < keyCount; ++i) {
                list.add((Spatial)page.getKey(i));
                this.addNodeKeys(list, page.getChildPage(i));
            }
        }
    }
    
    public boolean isQuadraticSplit() {
        return this.quadraticSplit;
    }
    
    public void setQuadraticSplit(final boolean quadraticSplit) {
        this.quadraticSplit = quadraticSplit;
    }
    
    @Override
    protected int getChildPageCount(final Page<Spatial, V> page) {
        return page.getRawChildPageCount() - 1;
    }
    
    @Override
    public String getType() {
        return "rtree";
    }
    
    public abstract static class RTreeCursor<V> implements Iterator<Spatial>
    {
        private final Spatial filter;
        private CursorPos<Spatial, V> pos;
        private Spatial current;
        private final Page<Spatial, V> root;
        private boolean initialized;
        
        protected RTreeCursor(final Page<Spatial, V> root, final Spatial filter) {
            this.root = root;
            this.filter = filter;
        }
        
        @Override
        public boolean hasNext() {
            if (!this.initialized) {
                this.pos = new CursorPos<Spatial, V>(this.root, 0, null);
                this.fetchNext();
                this.initialized = true;
            }
            return this.current != null;
        }
        
        public void skip(long n) {
            while (this.hasNext() && n-- > 0L) {
                this.fetchNext();
            }
        }
        
        @Override
        public Spatial next() {
            if (!this.hasNext()) {
                return null;
            }
            final Spatial current = this.current;
            this.fetchNext();
            return current;
        }
        
        void fetchNext() {
            while (this.pos != null) {
                final Page<Spatial, V> page = this.pos.page;
                if (page.isLeaf()) {
                    while (this.pos.index < page.getKeyCount()) {
                        final Spatial current = page.getKey(this.pos.index++);
                        if (this.filter == null || this.check(true, current, this.filter)) {
                            this.current = current;
                            return;
                        }
                    }
                }
                else {
                    boolean b = false;
                    while (this.pos.index < page.getKeyCount()) {
                        final int n = this.pos.index++;
                        final Spatial spatial = page.getKey(n);
                        if (this.filter == null || this.check(false, spatial, this.filter)) {
                            this.pos = new CursorPos<Spatial, V>((Page<Object, Object>)this.pos.page.getChildPage(n), 0, (CursorPos<Object, Object>)this.pos);
                            b = true;
                            break;
                        }
                    }
                    if (b) {
                        continue;
                    }
                }
                this.pos = this.pos.parent;
            }
            this.current = null;
        }
        
        protected abstract boolean check(final boolean p0, final Spatial p1, final Spatial p2);
    }
    
    private static final class IntersectsRTreeCursor<V> extends RTreeCursor<V>
    {
        private final SpatialDataType keyType;
        
        public IntersectsRTreeCursor(final Page<Spatial, V> page, final Spatial spatial, final SpatialDataType keyType) {
            super(page, spatial);
            this.keyType = keyType;
        }
        
        @Override
        protected boolean check(final boolean b, final Spatial spatial, final Spatial spatial2) {
            return this.keyType.isOverlap(spatial, spatial2);
        }
    }
    
    private static final class ContainsRTreeCursor<V> extends RTreeCursor<V>
    {
        private final SpatialDataType keyType;
        
        public ContainsRTreeCursor(final Page<Spatial, V> page, final Spatial spatial, final SpatialDataType keyType) {
            super(page, spatial);
            this.keyType = keyType;
        }
        
        @Override
        protected boolean check(final boolean b, final Spatial spatial, final Spatial spatial2) {
            return b ? this.keyType.isInside(spatial, spatial2) : this.keyType.isOverlap(spatial, spatial2);
        }
    }
    
    public static class Builder<V> extends BasicBuilder<MVRTreeMap<V>, Spatial, V>
    {
        private int dimensions;
        
        public Builder() {
            this.dimensions = 2;
            this.setKeyType(new SpatialDataType(this.dimensions));
        }
        
        public Builder<V> dimensions(final int dimensions) {
            this.dimensions = dimensions;
            this.setKeyType(new SpatialDataType(dimensions));
            return this;
        }
        
        @Override
        public Builder<V> valueType(final DataType<? super V> valueType) {
            this.setValueType(valueType);
            return this;
        }
        
        public MVRTreeMap<V> create(final Map<String, Object> map) {
            return new MVRTreeMap<V>(map, (SpatialDataType)this.getKeyType(), this.getValueType());
        }
    }
}
