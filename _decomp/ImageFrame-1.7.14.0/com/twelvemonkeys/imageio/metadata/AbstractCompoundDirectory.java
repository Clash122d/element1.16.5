// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.metadata;

import java.util.Iterator;
import com.twelvemonkeys.lang.Validate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public abstract class AbstractCompoundDirectory extends AbstractDirectory implements CompoundDirectory
{
    private final List<Directory> directories;
    
    protected AbstractCompoundDirectory(final Collection<? extends Directory> collection) {
        super(null);
        this.directories = new ArrayList<Directory>();
        if (collection != null) {
            this.directories.addAll(Validate.noNullElements(collection));
        }
    }
    
    @Override
    public Directory getDirectory(final int n) {
        return this.directories.get(n);
    }
    
    @Override
    public int directoryCount() {
        return this.directories.size();
    }
    
    @Override
    public Entry getEntryById(final Object o) {
        final Iterator<Directory> iterator = this.directories.iterator();
        while (iterator.hasNext()) {
            final Entry entryById = iterator.next().getEntryById(o);
            if (entryById != null) {
                return entryById;
            }
        }
        return null;
    }
    
    @Override
    public Entry getEntryByFieldName(final String s) {
        final Iterator<Directory> iterator = this.directories.iterator();
        while (iterator.hasNext()) {
            final Entry entryByFieldName = iterator.next().getEntryByFieldName(s);
            if (entryByFieldName != null) {
                return entryByFieldName;
            }
        }
        return null;
    }
    
    @Override
    public Iterator<Entry> iterator() {
        return new Iterator<Entry>() {
            Iterator<Directory> directoryIterator = AbstractCompoundDirectory.this.directories.iterator();
            Iterator<Entry> current;
            
            @Override
            public boolean hasNext() {
                if (this.current == null || !this.current.hasNext()) {
                    if (this.directoryIterator.hasNext()) {
                        final Iterator<Entry> iterator = this.directoryIterator.next().iterator();
                        this.current = iterator;
                        if (iterator.hasNext()) {
                            return true;
                        }
                    }
                    return false;
                }
                return true;
            }
            
            @Override
            public Entry next() {
                this.hasNext();
                return this.current.next();
            }
            
            @Override
            public void remove() {
                this.current.remove();
            }
        };
    }
    
    @Override
    public boolean add(final Entry entry) {
        throw new UnsupportedOperationException("Directory is read-only");
    }
    
    @Override
    public boolean remove(final Object o) {
        throw new UnsupportedOperationException("Directory is read-only");
    }
    
    @Override
    public boolean isReadOnly() {
        return true;
    }
    
    @Override
    public int size() {
        int n = 0;
        final Iterator<Directory> iterator = this.directories.iterator();
        while (iterator.hasNext()) {
            n += iterator.next().size();
        }
        return n;
    }
    
    @Override
    public String toString() {
        return String.format("%s%s", this.getClass().getSimpleName(), this.directories.toString());
    }
    
    @Override
    public int hashCode() {
        int n = 0;
        final Iterator<Directory> iterator = this.directories.iterator();
        while (iterator.hasNext()) {
            n ^= iterator.next().hashCode();
        }
        return n;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (o == null) {
            return false;
        }
        if (o.getClass() != this.getClass()) {
            return false;
        }
        final CompoundDirectory compoundDirectory = (CompoundDirectory)o;
        if (this.directoryCount() != compoundDirectory.directoryCount()) {
            return false;
        }
        for (int i = 0; i < this.directoryCount(); ++i) {
            if (!this.getDirectory(i).equals(compoundDirectory.getDirectory(i))) {
                return false;
            }
        }
        return true;
    }
}
