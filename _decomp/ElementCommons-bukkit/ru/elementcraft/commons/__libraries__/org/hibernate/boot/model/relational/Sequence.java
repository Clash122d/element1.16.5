// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;

public class Sequence implements ContributableDatabaseObject
{
    private final QualifiedSequenceName name;
    private final String exportIdentifier;
    private final String contributor;
    private int initialValue;
    private int incrementSize;
    
    public Sequence(final String contributor, final Identifier catalogName, final Identifier schemaName, final Identifier sequenceName) {
        this.initialValue = 1;
        this.incrementSize = 1;
        this.contributor = contributor;
        this.name = new QualifiedSequenceName(catalogName, schemaName, sequenceName);
        this.exportIdentifier = this.name.render();
    }
    
    public Sequence(final String contributor, final Identifier catalogName, final Identifier schemaName, final Identifier sequenceName, final int initialValue, final int incrementSize) {
        this(contributor, catalogName, schemaName, sequenceName);
        this.initialValue = initialValue;
        this.incrementSize = incrementSize;
    }
    
    public QualifiedSequenceName getName() {
        return this.name;
    }
    
    @Override
    public String getExportIdentifier() {
        return this.exportIdentifier;
    }
    
    @Override
    public String getContributor() {
        return this.contributor;
    }
    
    public int getInitialValue() {
        return this.initialValue;
    }
    
    public int getIncrementSize() {
        return this.incrementSize;
    }
    
    public void validate(final int initialValue, final int incrementSize) {
        if (this.initialValue != initialValue) {
            throw new HibernateException(String.format("Multiple references to database sequence [%s] were encountered attempting to set conflicting values for 'initial value'.  Found [%s] and [%s]", this.exportIdentifier, this.initialValue, initialValue));
        }
        if (this.incrementSize != incrementSize) {
            throw new HibernateException(String.format("Multiple references to database sequence [%s] were encountered attempting to set conflicting values for 'increment size'.  Found [%s] and [%s]", this.exportIdentifier, this.incrementSize, incrementSize));
        }
    }
    
    public static class Name extends QualifiedNameParser.NameParts
    {
        public Name(final Identifier catalogIdentifier, final Identifier schemaIdentifier, final Identifier nameIdentifier) {
            super(catalogIdentifier, schemaIdentifier, nameIdentifier);
        }
    }
}
