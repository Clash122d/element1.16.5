// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id.enhanced;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Database;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedName;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.ExportableProducer;

public interface DatabaseStructure extends ExportableProducer
{
    QualifiedName getPhysicalName();
    
    int getTimesAccessed();
    
    int getInitialValue();
    
    int getIncrementSize();
    
    AccessCallback buildCallback(final SharedSessionContractImplementor p0);
    
    @Deprecated
    default void prepare(final Optimizer optimizer) {
    }
    
    default void configure(final Optimizer optimizer) {
        this.prepare(optimizer);
    }
    
    void registerExportables(final Database p0);
    
    default void initialize(final SqlStringGenerationContext context) {
    }
    
    boolean isPhysicalSequence();
    
    @Deprecated
    default String[] getAllSqlForTests() {
        return new String[0];
    }
}
