// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.Generator;

public interface BulkInsertionCapableIdentifierGenerator extends Generator
{
    default boolean supportsBulkInsertionIdentifierGeneration() {
        return true;
    }
    
    default String determineBulkInsertionIdentifierGenerationSelectFragment(final SqlStringGenerationContext context) {
        return null;
    }
}
