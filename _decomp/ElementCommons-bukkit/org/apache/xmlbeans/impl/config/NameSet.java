// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.config;

import java.util.Collections;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

public class NameSet
{
    public static final NameSet EMPTY;
    public static final NameSet EVERYTHING;
    private boolean _isFinite;
    private Set<String> _finiteSet;
    
    private NameSet(final boolean isFinite, final Set<String> finiteSet) {
        this._isFinite = isFinite;
        this._finiteSet = finiteSet;
    }
    
    static NameSet newInstance(final boolean isFinite, final Set<String> finiteSet) {
        if (finiteSet.size() != 0) {
            final Set<String> fs = new HashSet<String>();
            fs.addAll(finiteSet);
            return new NameSet(isFinite, fs);
        }
        if (isFinite) {
            return NameSet.EMPTY;
        }
        return NameSet.EVERYTHING;
    }
    
    private static Set<String> intersectFiniteSets(final Set<String> a, final Set<String> b) {
        final Set<String> intersection = new HashSet<String>();
        while (a.iterator().hasNext()) {
            final String name = a.iterator().next();
            if (b.contains(name)) {
                intersection.add(name);
            }
        }
        return intersection;
    }
    
    public NameSet union(final NameSet with) {
        if (this._isFinite) {
            if (with._isFinite) {
                final Set<String> union = new HashSet<String>();
                union.addAll(this._finiteSet);
                union.addAll(with._finiteSet);
                return newInstance(true, union);
            }
            final Set<String> subst = new HashSet<String>();
            subst.addAll(with._finiteSet);
            subst.removeAll(this._finiteSet);
            return newInstance(false, subst);
        }
        else {
            if (with._isFinite) {
                final Set<String> subst = new HashSet<String>();
                subst.addAll(this._finiteSet);
                subst.removeAll(with._finiteSet);
                return newInstance(false, subst);
            }
            return newInstance(false, intersectFiniteSets(this._finiteSet, with._finiteSet));
        }
    }
    
    public NameSet intersect(final NameSet with) {
        if (this._isFinite) {
            if (with._isFinite) {
                return newInstance(true, intersectFiniteSets(this._finiteSet, with._finiteSet));
            }
            final Set<String> subst = new HashSet<String>();
            subst.addAll(this._finiteSet);
            subst.removeAll(with._finiteSet);
            return newInstance(false, subst);
        }
        else {
            if (with._isFinite) {
                final Set<String> subst = new HashSet<String>();
                subst.addAll(with._finiteSet);
                subst.removeAll(this._finiteSet);
                return newInstance(true, subst);
            }
            final Set<String> union = new HashSet<String>();
            union.addAll(this._finiteSet);
            union.addAll(with._finiteSet);
            return newInstance(false, union);
        }
    }
    
    public NameSet substractFrom(final NameSet from) {
        return from.substract(this);
    }
    
    public NameSet substract(final NameSet what) {
        if (this._isFinite) {
            if (what._isFinite) {
                final Set<String> subst = new HashSet<String>();
                subst.addAll(this._finiteSet);
                subst.removeAll(what._finiteSet);
                return newInstance(true, subst);
            }
            return newInstance(true, intersectFiniteSets(this._finiteSet, what._finiteSet));
        }
        else {
            if (what._isFinite) {
                final Set<String> union = new HashSet<String>();
                union.addAll(this._finiteSet);
                union.addAll(what._finiteSet);
                return newInstance(false, union);
            }
            final Set<String> subst = new HashSet<String>();
            subst.addAll(what._finiteSet);
            subst.removeAll(this._finiteSet);
            return newInstance(true, subst);
        }
    }
    
    public NameSet invert() {
        return newInstance(!this._isFinite, this._finiteSet);
    }
    
    public boolean contains(final String name) {
        if (this._isFinite) {
            return this._finiteSet.contains(name);
        }
        return !this._finiteSet.contains(name);
    }
    
    static {
        EMPTY = new NameSet(true, Collections.EMPTY_SET);
        EVERYTHING = new NameSet(false, Collections.EMPTY_SET);
    }
}
