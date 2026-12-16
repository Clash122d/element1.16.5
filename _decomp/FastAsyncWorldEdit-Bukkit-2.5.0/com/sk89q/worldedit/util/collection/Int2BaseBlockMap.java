// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.collection;

import java.util.function.BiFunction;
import java.util.Iterator;
import javax.annotation.Nonnull;
import java.util.NoSuchElementException;
import com.sk89q.worldedit.bukkit.fastutil.ints.Int2ObjectMaps;
import com.sk89q.worldedit.bukkit.fastutil.ints.Int2IntMaps;
import com.sk89q.worldedit.bukkit.fastutil.objects.ObjectIterator;
import com.sk89q.worldedit.bukkit.fastutil.objects.AbstractObjectSet;
import com.sk89q.worldedit.bukkit.fastutil.objects.ObjectSet;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.bukkit.fastutil.ints.Int2ObjectOpenHashMap;
import com.sk89q.worldedit.internal.block.BlockStateIdAccess;
import com.sk89q.worldedit.bukkit.fastutil.ints.Int2IntOpenHashMap;
import com.sk89q.worldedit.bukkit.fastutil.ints.Int2ObjectMap;
import com.sk89q.worldedit.bukkit.fastutil.ints.Int2IntMap;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.bukkit.fastutil.ints.AbstractInt2ObjectMap;

class Int2BaseBlockMap extends AbstractInt2ObjectMap<BaseBlock>
{
    private final Int2IntMap commonMap;
    private final Int2ObjectMap<BaseBlock> uncommonMap;
    
    Int2BaseBlockMap() {
        (this.commonMap = new Int2IntOpenHashMap(64, 0.9f)).defaultReturnValue(BlockStateIdAccess.invalidId());
        this.uncommonMap = new Int2ObjectOpenHashMap<BaseBlock>(1, 0.75f);
    }
    
    private static int optimizedInternalId(final BaseBlock block) {
        if (block.getNbtReference() != null) {
            return BlockStateIdAccess.invalidId();
        }
        return BlockStateIdAccess.getBlockStateId(block.toImmutableState());
    }
    
    private static BaseBlock assumeAsBlock(final int id) {
        if (!BlockStateIdAccess.isValidInternalId(id)) {
            return null;
        }
        final BlockState state = BlockStateIdAccess.getBlockStateById(id);
        if (state == null) {
            throw new IllegalStateException("No state for ID " + id);
        }
        return state.toBaseBlock();
    }
    
    @Override
    public int size() {
        return this.commonMap.size() + this.uncommonMap.size();
    }
    
    @Override
    public ObjectSet<Int2ObjectMap.Entry<BaseBlock>> int2ObjectEntrySet() {
        return new AbstractObjectSet<Int2ObjectMap.Entry<BaseBlock>>() {
            @Nonnull
            @Override
            public ObjectIterator<Int2ObjectMap.Entry<BaseBlock>> iterator() {
                return new ObjectIterator<Int2ObjectMap.Entry<BaseBlock>>() {
                    private final ObjectIterator<Int2IntMap.Entry> commonIter = Int2IntMaps.fastIterator(Int2BaseBlockMap.this.commonMap);
                    private final ObjectIterator<Int2ObjectMap.Entry<BaseBlock>> uncommonIter = Int2ObjectMaps.fastIterator(Int2BaseBlockMap.this.uncommonMap);
                    private boolean lastNextFromCommon = false;
                    
                    @Override
                    public boolean hasNext() {
                        return this.commonIter.hasNext() || this.uncommonIter.hasNext();
                    }
                    
                    @Override
                    public Int2ObjectMap.Entry<BaseBlock> next() {
                        if (this.commonIter.hasNext()) {
                            final Int2IntMap.Entry e = this.commonIter.next();
                            this.lastNextFromCommon = true;
                            return new BasicEntry<BaseBlock>(e.getIntKey(), Int2BaseBlockMap.assumeAsBlock(e.getIntValue()));
                        }
                        if (this.uncommonIter.hasNext()) {
                            this.lastNextFromCommon = false;
                            return this.uncommonIter.next();
                        }
                        throw new NoSuchElementException();
                    }
                    
                    @Override
                    public void remove() {
                        if (this.lastNextFromCommon) {
                            this.commonIter.remove();
                        }
                        else {
                            this.uncommonIter.remove();
                        }
                    }
                };
            }
            
            @Override
            public int size() {
                return Int2BaseBlockMap.this.size();
            }
        };
    }
    
    @Override
    public BaseBlock get(final int key) {
        final int oldId = this.commonMap.get(key);
        if (!BlockStateIdAccess.isValidInternalId(oldId)) {
            return this.uncommonMap.get(key);
        }
        return assumeAsBlock(oldId);
    }
    
    @Override
    public boolean containsKey(final int k) {
        return this.commonMap.containsKey(k) || this.uncommonMap.containsKey(k);
    }
    
    @Override
    public boolean containsValue(final Object v) {
        final BaseBlock block = (BaseBlock)v;
        final int internalId = optimizedInternalId(block);
        if (!BlockStateIdAccess.isValidInternalId(internalId)) {
            return this.uncommonMap.containsValue(block);
        }
        return this.commonMap.containsValue(internalId);
    }
    
    @Override
    public BaseBlock put(final int key, final BaseBlock value) {
        final int internalId = optimizedInternalId(value);
        if (BlockStateIdAccess.isValidInternalId(internalId)) {
            final int oldId = this.commonMap.put(key, internalId);
            return assumeAsBlock(oldId);
        }
        final BaseBlock old = this.uncommonMap.put(key, value);
        if (old == null) {
            final int oldId2 = this.commonMap.remove(key);
            return assumeAsBlock(oldId2);
        }
        return old;
    }
    
    @Override
    public BaseBlock remove(final int key) {
        final int removed = this.commonMap.remove(key);
        if (!BlockStateIdAccess.isValidInternalId(removed)) {
            return this.uncommonMap.remove(key);
        }
        return assumeAsBlock(removed);
    }
    
    @Override
    public void replaceAll(final BiFunction<? super Integer, ? super BaseBlock, ? extends BaseBlock> function) {
        final ObjectIterator<Int2IntMap.Entry> iter = Int2IntMaps.fastIterator(this.commonMap);
        while (iter.hasNext()) {
            final Int2IntMap.Entry next = iter.next();
            final BaseBlock value = (BaseBlock)function.apply(next.getIntKey(), assumeAsBlock(next.getIntValue()));
            final int internalId = optimizedInternalId(value);
            if (!BlockStateIdAccess.isValidInternalId(internalId)) {
                this.uncommonMap.put(next.getIntKey(), value);
                iter.remove();
            }
            else {
                next.setValue(internalId);
            }
        }
        final ObjectIterator<Int2ObjectMap.Entry<BaseBlock>> iter2 = Int2ObjectMaps.fastIterator(this.uncommonMap);
        while (iter2.hasNext()) {
            final Int2ObjectMap.Entry<BaseBlock> next2 = iter2.next();
            final BaseBlock value = (BaseBlock)function.apply(next2.getIntKey(), next2.getValue());
            final int internalId = optimizedInternalId(value);
            if (!BlockStateIdAccess.isValidInternalId(internalId)) {
                next2.setValue(value);
            }
            else {
                this.commonMap.put(next2.getIntKey(), internalId);
                iter2.remove();
            }
        }
    }
}
