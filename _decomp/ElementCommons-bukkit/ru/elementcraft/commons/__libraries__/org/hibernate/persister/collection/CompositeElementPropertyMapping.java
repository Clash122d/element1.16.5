// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CompositeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.Remove;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.AbstractPropertyMapping;

@Deprecated(since = "6", forRemoval = true)
@Remove
public class CompositeElementPropertyMapping extends AbstractPropertyMapping
{
    private final CompositeType compositeType;
    
    public CompositeElementPropertyMapping(final String[] elementColumns, final String[] elementColumnReaders, final String[] elementColumnReaderTemplates, final String[] elementFormulaTemplates, final CompositeType compositeType, final Metadata factory) throws MappingException {
        this.initComponentPropertyPaths(null, this.compositeType = compositeType, elementColumns, elementColumnReaders, elementColumnReaderTemplates, elementFormulaTemplates, factory);
    }
    
    public Type getType() {
        return this.compositeType;
    }
    
    @Override
    protected String getEntityName() {
        return this.compositeType.getName();
    }
}
