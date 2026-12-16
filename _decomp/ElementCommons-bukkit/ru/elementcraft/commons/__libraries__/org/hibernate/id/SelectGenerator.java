// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id;

import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.internal.NaturalIdHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.factory.spi.StandardGenerator;

public class SelectGenerator implements PostInsertIdentifierGenerator, BulkInsertionCapableIdentifierGenerator, StandardGenerator
{
    public static final String KEY = "key";
    private String uniqueKeyPropertyName;
    
    @Override
    public void configure(final Type type, final Properties parameters, final ServiceRegistry serviceRegistry) {
        this.uniqueKeyPropertyName = parameters.getProperty("key");
    }
    
    @Override
    public String[] getUniqueKeyPropertyNames(final EntityPersister persister) {
        return (this.uniqueKeyPropertyName != null) ? new String[] { this.uniqueKeyPropertyName } : NaturalIdHelper.getNaturalIdPropertyNames(persister);
    }
    
    @Override
    public boolean referenceColumnsInSql(final Dialect dialect) {
        return false;
    }
    
    @Override
    public String[] getReferencedColumnValues(final Dialect dialect) {
        return null;
    }
}
