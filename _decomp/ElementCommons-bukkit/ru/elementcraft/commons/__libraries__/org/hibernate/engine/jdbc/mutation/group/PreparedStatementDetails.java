// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.group;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.sql.CallableStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Expectation;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.TableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface PreparedStatementDetails
{
    TableMapping getMutatingTableDetails();
    
    String getSqlString();
    
    PreparedStatement getStatement();
    
    PreparedStatement resolveStatement();
    
    Expectation getExpectation();
    
    default boolean isCallable() {
        return this.getStatement() instanceof CallableStatement;
    }
    
    void releaseStatement(final SharedSessionContractImplementor p0);
}
