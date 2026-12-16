// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupProducer;

public interface SqlAliasBase
{
    String getAliasStem();
    
    String generateNewAlias();
    
    default SqlAliasBase from(final SqlAliasBase explicitBase, final String explicitSourceAlias, final TableGroupProducer producer, final SqlAliasBaseGenerator generator) {
        if (explicitBase != null) {
            return explicitBase;
        }
        final String baseName = producer.getSqlAliasStem();
        return generator.createSqlAliasBase(baseName);
    }
}
