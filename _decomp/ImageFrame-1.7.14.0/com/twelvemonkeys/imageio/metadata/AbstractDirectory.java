// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.metadata;

import java.util.Iterator;
import com.twelvemonkeys.lang.Validate;
import java.util.Collections;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public abstract class AbstractDirectory implements Directory
{
    private final List<Entry> entries;
    private final List<Entry> unmodifiable;
    
    protected AbstractDirectory(final Collection<? extends Entry> collection) {
        this.entries = new ArrayList<Entry>();
        this.unmodifiable = Collections.unmodifiableList((List<? extends Entry>)this.entries);
        if (collection != null) {
            this.entries.addAll(Validate.noNullElements(collection));
        }
    }
    
    @Override
    public Entry getEntryById(final Object obj) {
        for (final Entry entry : this) {
            if (entry.getIdentifier().equals(obj)) {
                return entry;
            }
        }
        return null;
    }
    
    @Override
    public Entry getEntryByFieldName(final String anObject) {
        for (final Entry entry : this) {
            if (entry.getFieldName() != null && entry.getFieldName().equals(anObject)) {
                return entry;
            }
        }
        return null;
    }
    
    @Override
    public Iterator<Entry> iterator() {
        return this.isReadOnly() ? this.unmodifiable.iterator() : this.entries.iterator();
    }
    
    protected final void assertMutable() {
        if (this.isReadOnly()) {
            throw new UnsupportedOperationException("Directory is read-only");
        }
    }
    
    @Override
    public boolean add(final Entry entry) {
        this.assertMutable();
        return this.entries.add(entry);
    }
    
    @Override
    public boolean remove(final Object o) {
        this.assertMutable();
        return this.entries.remove(o);
    }
    
    @Override
    public int size() {
        return this.entries.size();
    }
    
    @Override
    public boolean isReadOnly() {
        return true;
    }
    
    @Override
    public int hashCode() {
        return this.entries.hashCode();
    }
    
    @Override
    public boolean equals(final Object o) {
        return this == o || (o != null && this.getClass() == o.getClass() && this.entries.equals(((AbstractDirectory)o).entries));
    }
    
    @Override
    public String toString() {
        return String.format("%s%s", this.getClass().getSimpleName(), this.entries.toString());
    }
}
