// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.id.IdentifierGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.Generator;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.factory.IdentifierGeneratorFactory;

public interface KeyValue extends Value
{
    ForeignKey createForeignKeyOfEntity(final String p0);
    
    boolean isCascadeDeleteEnabled();
    
    String getNullValue();
    
    boolean isUpdateable();
    
    Generator createGenerator(final IdentifierGeneratorFactory p0, final Dialect p1, final RootClass p2);
    
    @Deprecated(since = "6.2", forRemoval = true)
    default IdentifierGenerator createIdentifierGenerator(final IdentifierGeneratorFactory identifierGeneratorFactory, final Dialect dialect, final String defaultCatalog, final String defaultSchema, final RootClass rootClass) {
        final Generator generator = this.createGenerator(identifierGeneratorFactory, dialect, rootClass);
        return (generator instanceof IdentifierGenerator) ? ((IdentifierGenerator)generator) : null;
    }
    
    @Deprecated(since = "6.2", forRemoval = true)
    default IdentifierGenerator createIdentifierGenerator(final IdentifierGeneratorFactory identifierGeneratorFactory, final Dialect dialect, final RootClass rootClass) {
        final Generator generator = this.createGenerator(identifierGeneratorFactory, dialect, rootClass);
        return (generator instanceof IdentifierGenerator) ? ((IdentifierGenerator)generator) : null;
    }
}
