// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal;

import java.util.HashMap;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TupleElement;

public final class TupleMetadata
{
    private final TupleElement<?>[] elements;
    private final String[] aliases;
    private Map<String, Integer> nameIndex;
    private Map<TupleElement<?>, Integer> elementIndex;
    private List<TupleElement<?>> list;
    
    public TupleMetadata(final TupleElement<?>[] elements, final String[] aliases) {
        this.elements = elements;
        this.aliases = aliases;
    }
    
    public Integer get(final TupleElement<?> element) {
        if (this.elementIndex == null) {
            final Map<TupleElement<?>, Integer> map = new IdentityHashMap<TupleElement<?>, Integer>(this.elements.length);
            for (int i = 0; i < this.elements.length; ++i) {
                map.put(this.elements[i], i);
            }
            this.elementIndex = Collections.unmodifiableMap((Map<? extends TupleElement<?>, ? extends Integer>)map);
        }
        return this.elementIndex.get(element);
    }
    
    public Integer get(final String name) {
        if (this.nameIndex == null) {
            final Map<String, Integer> map = new HashMap<String, Integer>(this.aliases.length);
            for (int i = 0; i < this.aliases.length; ++i) {
                map.put(this.aliases[i], i);
            }
            this.nameIndex = Collections.unmodifiableMap((Map<? extends String, ? extends Integer>)map);
        }
        return this.nameIndex.get(name);
    }
    
    public List<TupleElement<?>> getList() {
        if (this.list == null) {
            this.list = List.of(this.elements);
        }
        return this.list;
    }
}
