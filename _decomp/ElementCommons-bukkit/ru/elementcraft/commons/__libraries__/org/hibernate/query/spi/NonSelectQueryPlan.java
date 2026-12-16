// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.spi;

public interface NonSelectQueryPlan extends QueryPlan
{
    int executeUpdate(final DomainQueryExecutionContext p0);
}
