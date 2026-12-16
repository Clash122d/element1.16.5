// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;

public interface DiscriminatorMapping extends VirtualModelPart, BasicValuedModelPart, Fetchable
{
    DiscriminatorConverter<?, ?> getValueConverter();
    
    default DiscriminatorValueDetails resolveDiscriminatorValue(final Object discriminatorValue) {
        return this.getValueConverter().getDetailsForDiscriminatorValue(discriminatorValue);
    }
    
    JdbcMapping getUnderlyingJdbcMapping();
    
    default JavaType<?> getDomainJavaType() {
        return this.getValueConverter().getDomainJavaType();
    }
    
    default JavaType<?> getRelationalJavaType() {
        return this.getValueConverter().getRelationalJavaType();
    }
    
    Expression resolveSqlExpression(final NavigablePath p0, final JdbcMapping p1, final TableGroup p2, final SqlAstCreationState p3);
    
    BasicFetch<?> generateFetch(final FetchParent p0, final NavigablePath p1, final FetchTiming p2, final boolean p3, final String p4, final DomainResultCreationState p5);
}
