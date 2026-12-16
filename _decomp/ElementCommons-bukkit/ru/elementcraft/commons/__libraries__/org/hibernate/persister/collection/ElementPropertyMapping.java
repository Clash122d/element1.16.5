// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection;

import ru.elementcraft.commons.__libraries__.org.hibernate.QueryException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.Remove;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.PropertyMapping;

@Deprecated(since = "6", forRemoval = true)
@Remove
public class ElementPropertyMapping implements PropertyMapping
{
    private final String[] elementColumns;
    private final Type type;
    
    public ElementPropertyMapping(final String[] elementColumns, final Type type) {
        this.elementColumns = elementColumns;
        this.type = type;
    }
    
    @Override
    public Type toType(final String propertyName) throws QueryException {
        if (propertyName == null || "id".equals(propertyName)) {
            return this.type;
        }
        throw new QueryException("Cannot dereference scalar collection element: " + propertyName);
    }
    
    @Override
    public String[] toColumns(final String propertyName) {
        throw new UnsupportedOperationException("References to collections must define an SQL alias");
    }
    
    public Type getType() {
        return this.type;
    }
}
