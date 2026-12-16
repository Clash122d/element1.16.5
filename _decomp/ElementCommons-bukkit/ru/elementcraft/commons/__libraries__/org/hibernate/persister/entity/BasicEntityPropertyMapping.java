// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity;

import ru.elementcraft.commons.__libraries__.org.hibernate.Remove;

@Deprecated(since = "6", forRemoval = true)
@Remove
public class BasicEntityPropertyMapping extends AbstractPropertyMapping
{
    private final AbstractEntityPersister persister;
    
    public BasicEntityPropertyMapping(final AbstractEntityPersister persister) {
        this.persister = persister;
    }
    
    @Override
    public String[] getIdentifierColumnNames() {
        return this.persister.getIdentifierColumnNames();
    }
    
    @Override
    public String[] getIdentifierColumnReaders() {
        return this.persister.getIdentifierColumnReaders();
    }
    
    @Override
    public String[] getIdentifierColumnReaderTemplates() {
        return this.persister.getIdentifierColumnReaderTemplates();
    }
    
    @Override
    protected String getEntityName() {
        return this.persister.getEntityName();
    }
}
