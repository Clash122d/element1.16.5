// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.DotIdentifierSequence;
import java.io.Serializable;

@Incubating
public class SelectablePath implements Serializable, DotIdentifierSequence
{
    private final SelectablePath parent;
    private final String name;
    private final int index;
    
    public SelectablePath(final String root) {
        this.parent = null;
        this.name = root.intern();
        this.index = 0;
    }
    
    private SelectablePath(final SelectablePath parent, final String name) {
        this.parent = parent;
        this.name = name;
        this.index = parent.index + 1;
    }
    
    public static SelectablePath parse(final String path) {
        if (path == null || path.isEmpty()) {
            return null;
        }
        final String[] parts = path.split("\\.");
        SelectablePath selectablePath = new SelectablePath(parts[0]);
        for (int i = 1; i < parts.length; ++i) {
            selectablePath = selectablePath.append(parts[i]);
        }
        return selectablePath;
    }
    
    @Override
    public SelectablePath[] getParts() {
        final SelectablePath[] array = new SelectablePath[this.index + 1];
        this.parts(array);
        return array;
    }
    
    private void parts(final SelectablePath[] array) {
        if (this.parent != null) {
            this.parent.parts(array);
        }
        array[this.index] = this;
    }
    
    public SelectablePath[] relativize(final SelectablePath basePath) {
        final SelectablePath[] array = new SelectablePath[this.index - basePath.index];
        this.relativize(array, basePath);
        return array;
    }
    
    private boolean relativize(final SelectablePath[] array, final SelectablePath basePath) {
        if (this.equals(basePath)) {
            return true;
        }
        if (this.parent != null && this.parent.relativize(array, basePath)) {
            array[this.index - basePath.index - 1] = this;
            return true;
        }
        return false;
    }
    
    public String getSelectableName() {
        return this.name;
    }
    
    @Override
    public SelectablePath getParent() {
        return this.parent;
    }
    
    @Override
    public SelectablePath append(final String selectableName) {
        return new SelectablePath(this, selectableName);
    }
    
    @Override
    public String getLocalName() {
        return this.name;
    }
    
    @Override
    public String getFullPath() {
        return this.toString();
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder(this.name.length() * this.index);
        this.toString(sb);
        return sb.toString();
    }
    
    private void toString(final StringBuilder sb) {
        if (this.parent != null) {
            this.parent.toString(sb);
            sb.append('.');
        }
        sb.append(this.name);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final SelectablePath that = (SelectablePath)o;
        return Objects.equals(this.parent, that.parent) && this.name.equals(that.name);
    }
    
    @Override
    public int hashCode() {
        int result = (this.parent != null) ? this.parent.hashCode() : 0;
        result = 31 * result + this.name.hashCode();
        return result;
    }
}
