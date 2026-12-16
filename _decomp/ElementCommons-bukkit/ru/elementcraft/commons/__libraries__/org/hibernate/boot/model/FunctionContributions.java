// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model;

import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionRegistry;

public interface FunctionContributions
{
    SqmFunctionRegistry getFunctionRegistry();
    
    TypeConfiguration getTypeConfiguration();
    
    ServiceRegistry getServiceRegistry();
    
    default Dialect getDialect() {
        return this.getTypeConfiguration().getCurrentBaseSqlTypeIndicators().getDialect();
    }
}
