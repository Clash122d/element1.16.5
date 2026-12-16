// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.classmate;

import java.util.Collection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.lang.annotation.Annotation;
import java.io.Serializable;

public class Annotations implements Serializable, Iterable<Annotation>
{
    private final Annotation[] NO_ANNOTATIONS;
    protected LinkedHashMap<Class<? extends Annotation>, Annotation> _annotations;
    
    public Annotations() {
        this.NO_ANNOTATIONS = new Annotation[0];
    }
    
    public void add(final Annotation override) {
        if (this._annotations == null) {
            this._annotations = new LinkedHashMap<Class<? extends Annotation>, Annotation>();
        }
        this._annotations.put(override.annotationType(), override);
    }
    
    public void addAll(final Annotations overrides) {
        if (this._annotations == null) {
            this._annotations = new LinkedHashMap<Class<? extends Annotation>, Annotation>();
        }
        for (final Annotation override : overrides._annotations.values()) {
            this._annotations.put(override.annotationType(), override);
        }
    }
    
    public void addAsDefault(final Annotation defValue) {
        final Class<? extends Annotation> type = defValue.annotationType();
        if (this._annotations == null) {
            (this._annotations = new LinkedHashMap<Class<? extends Annotation>, Annotation>()).put(type, defValue);
        }
        else if (!this._annotations.containsKey(type)) {
            this._annotations.put(type, defValue);
        }
    }
    
    @Override
    public Iterator<Annotation> iterator() {
        if (this._annotations == null) {
            this._annotations = new LinkedHashMap<Class<? extends Annotation>, Annotation>();
        }
        return this._annotations.values().iterator();
    }
    
    public int size() {
        return (this._annotations == null) ? 0 : this._annotations.size();
    }
    
    public <A extends Annotation> A get(final Class<A> cls) {
        if (this._annotations == null) {
            return null;
        }
        return (A)this._annotations.get(cls);
    }
    
    public Annotation[] asArray() {
        if (this._annotations == null || this._annotations.isEmpty()) {
            return this.NO_ANNOTATIONS;
        }
        return this._annotations.values().toArray(new Annotation[0]);
    }
    
    public List<Annotation> asList() {
        if (this._annotations == null || this._annotations.isEmpty()) {
            return Collections.emptyList();
        }
        final List<Annotation> l = new ArrayList<Annotation>(this._annotations.size());
        l.addAll(this._annotations.values());
        return l;
    }
    
    @Override
    public String toString() {
        if (this._annotations == null) {
            return "[null]";
        }
        return this._annotations.toString();
    }
}
