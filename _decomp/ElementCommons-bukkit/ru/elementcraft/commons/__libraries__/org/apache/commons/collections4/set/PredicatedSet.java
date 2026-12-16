// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.set;

import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.Predicate;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.collection.PredicatedCollection;

public class PredicatedSet<E> extends PredicatedCollection<E> implements Set<E>
{
    private static final long serialVersionUID = -684521469108685117L;
    
    public static <E> PredicatedSet<E> predicatedSet(final Set<E> set, final Predicate<? super E> predicate) {
        return new PredicatedSet<E>(set, predicate);
    }
    
    protected PredicatedSet(final Set<E> set, final Predicate<? super E> predicate) {
        super(set, predicate);
    }
    
    @Override
    protected Set<E> decorated() {
        return (Set)super.decorated();
    }
    
    @Override
    public boolean equals(final Object object) {
        return object == this || this.decorated().equals(object);
    }
    
    @Override
    public int hashCode() {
        return this.decorated().hashCode();
    }
}
