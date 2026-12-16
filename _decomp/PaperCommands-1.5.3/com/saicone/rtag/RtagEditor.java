// 
// Decompiled by Procyon v0.6.0
// 

package com.saicone.rtag;

import java.util.function.Consumer;
import com.saicone.rtag.util.OptionalType;
import java.util.Map;
import com.saicone.rtag.tag.TagCompound;
import org.jetbrains.annotations.ApiStatus;

public abstract class RtagEditor<T, EditorT extends RtagEditor<T, EditorT>>
{
    protected final Rtag rtag;
    protected final T typeObject;
    protected Object literalObject;
    protected Object tag;
    
    public RtagEditor(final Rtag rtag, final T typeObject) {
        this.rtag = rtag;
        this.typeObject = typeObject;
        this.literalObject = this.getLiteralObject(typeObject);
        this.tag = this.getTag(this.literalObject);
    }
    
    public RtagEditor(final Rtag rtag, final T typeObject, final Object literalObject) {
        this.rtag = rtag;
        this.typeObject = typeObject;
        this.literalObject = literalObject;
        this.tag = this.getTag(literalObject);
    }
    
    public RtagEditor(final Rtag rtag, final T typeObject, final Object literalObject, final Object tag) {
        this.rtag = rtag;
        this.typeObject = typeObject;
        this.literalObject = literalObject;
        this.tag = tag;
    }
    
    protected EditorT getEditor() {
        return (EditorT)this;
    }
    
    public Rtag getRtag() {
        return this.rtag;
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "1.6.0")
    public Object getObject() {
        return this.literalObject;
    }
    
    public T getTypeObject() {
        return this.typeObject;
    }
    
    public Object getLiteralObject() {
        return this.literalObject;
    }
    
    public abstract Object getLiteralObject(final T p0);
    
    public Object getTag() {
        return this.tag;
    }
    
    public abstract Object getTag(final Object p0);
    
    public abstract T load();
    
    public void update() {
        this.update(this.getLiteralObject(this.typeObject));
    }
    
    public void update(final Object object) {
        this.literalObject = object;
        this.set(this.getTag(object));
    }
    
    public boolean hasTag() {
        return this.getTag() != null;
    }
    
    public boolean hasTag(final Object... path) {
        return this.getExact(path) != null;
    }
    
    public boolean notHasTag() {
        return !this.hasTag();
    }
    
    public boolean notHasTag(final Object... path) {
        return !this.hasTag(path);
    }
    
    public <E extends Enum<E>> boolean hasEnum(final E element, final Object... path) {
        return this.hasBitField(this.getBitField(path), element.ordinal());
    }
    
    public <E extends Enum<E>> boolean hasEnum(final E[] elements, final Object... path) {
        return this.hasBitField(this.getBitField(path), this.enumOrdinals(elements));
    }
    
    public boolean hasEnum(final int ordinal, final Object... path) {
        return this.hasBitField(this.getBitField(path), ordinal);
    }
    
    public boolean hasEnum(final int[] ordinals, final Object... path) {
        return this.hasBitField(this.getBitField(path), ordinals);
    }
    
    private boolean hasBitField(final int bitField, final int... ordinals) {
        for (final int ordinal : ordinals) {
            final byte bit = (byte)(1 << ordinal);
            if ((bitField & bit) != bit) {
                return false;
            }
        }
        return bitField > 0;
    }
    
    public boolean add(final Object value, final Object... path) {
        try {
            return this.rtag.add(this.getTag(), value, path);
        }
        catch (final Throwable t) {
            t.printStackTrace();
            return false;
        }
    }
    
    public <E extends Enum<E>> boolean addEnum(final E element, final Object... path) {
        return this.addEnum(new int[] { element.ordinal() }, path);
    }
    
    public <E extends Enum<E>> boolean addEnum(final E[] elements, final Object... path) {
        return this.addEnum(this.enumOrdinals(elements), path);
    }
    
    public boolean addEnum(final int ordinal, final Object... path) {
        return this.addEnum(new int[] { ordinal }, path);
    }
    
    public boolean addEnum(final int[] ordinals, final Object... path) {
        int bitField = this.getBitField(path);
        for (final int ordinal : ordinals) {
            final byte bit = (byte)(1 << ordinal);
            bitField |= bit;
        }
        return this.set(bitField, path);
    }
    
    public boolean set(final Object value) {
        final Object tag = this.rtag.newTag(value);
        if (TagCompound.isTagCompound(tag)) {
            this.tag = tag;
            return true;
        }
        return false;
    }
    
    public boolean set(final Object value, final Object... path) {
        try {
            return this.rtag.set(this.getTag(), value, path);
        }
        catch (final Throwable t) {
            t.printStackTrace();
            return false;
        }
    }
    
    public <E extends Enum<E>> boolean setEnum(final E element, final Object... path) {
        return this.setEnum(new int[] { element.ordinal() }, path);
    }
    
    public <E extends Enum<E>> boolean setEnum(final E[] elements, final Object... path) {
        return this.setEnum(this.enumOrdinals(elements), path);
    }
    
    public boolean setEnum(final int ordinal, final Object... path) {
        return this.setEnum(new int[] { ordinal }, path);
    }
    
    public boolean setEnum(final int[] ordinals, final Object... path) {
        int bitField = 0;
        for (final int ordinal : ordinals) {
            final byte bit = (byte)(1 << ordinal);
            bitField |= bit;
        }
        return this.set(bitField, path);
    }
    
    public boolean merge(final Object value, final boolean replace) {
        return TagCompound.merge(this.getTag(), this.rtag.newTag(value), replace);
    }
    
    public boolean merge(final Object value, final boolean replace, final Object... path) {
        return this.rtag.merge(this.getTag(), value, replace, path);
    }
    
    public boolean deepMerge(final Object value, final boolean replace) {
        return TagCompound.merge(this.getTag(), this.rtag.newTag(value), replace, true);
    }
    
    public boolean deepMerge(final Object value, final boolean replace, final Object... path) {
        return this.rtag.deepMerge(this.getTag(), value, replace, path);
    }
    
    public boolean move(final Object[] from, final Object[] to) {
        return this.rtag.move(this.getTag(), from, to);
    }
    
    public boolean move(final Object[] from, final Object[] to, final boolean clear) {
        return this.rtag.move(this.getTag(), from, to, clear);
    }
    
    public boolean remove(final Object... path) {
        try {
            return this.rtag.set(this.getTag(), null, path);
        }
        catch (final Throwable t) {
            t.printStackTrace();
            return false;
        }
    }
    
    public <E extends Enum<E>> boolean removeEnum(final E element, final Object... path) {
        return this.removeEnum(new int[] { element.ordinal() }, path);
    }
    
    public <E extends Enum<E>> boolean removeEnum(final E[] elements, final Object... path) {
        return this.removeEnum(this.enumOrdinals(elements), path);
    }
    
    public boolean removeEnum(final int ordinal, final Object... path) {
        return this.removeEnum(new int[] { ordinal }, path);
    }
    
    public boolean removeEnum(final int[] ordinals, final Object... path) {
        int bitField = this.getBitField(path);
        if (bitField < 1) {
            return true;
        }
        for (final int ordinal : ordinals) {
            final byte bit = (byte)(1 << ordinal);
            bitField &= ~bit;
        }
        return this.set(bitField, path);
    }
    
    public Map<String, Object> get() {
        return OptionalType.cast(this.rtag.getTagValue(this.tag));
    }
    
    public <V> V get(final Object... path) {
        try {
            return this.rtag.get(this.tag, path);
        }
        catch (final Throwable t) {
            t.printStackTrace();
            return null;
        }
    }
    
    public OptionalType getOptional(final Object... path) {
        Object value;
        try {
            value = this.rtag.getTagValue(this.rtag.getExact(this.tag, path));
        }
        catch (final Throwable t) {
            t.printStackTrace();
            value = null;
        }
        return OptionalType.of(value);
    }
    
    public Object getExact(final Object... path) {
        try {
            return this.rtag.getExact(this.tag, path);
        }
        catch (final Throwable t) {
            t.printStackTrace();
            return null;
        }
    }
    
    public int getBitField(final Object... path) {
        return this.getOptional(path).asInt(0);
    }
    
    public EditorT edit(final Consumer<EditorT> consumer) {
        final EditorT editor = this.getEditor();
        consumer.accept(editor);
        return editor;
    }
    
    private <E extends Enum<E>> int[] enumOrdinals(final E[] elements) {
        final int[] ordinals = new int[elements.length];
        for (int i = 0; i < elements.length; ++i) {
            ordinals[i] = elements[i].ordinal();
        }
        return ordinals;
    }
}
