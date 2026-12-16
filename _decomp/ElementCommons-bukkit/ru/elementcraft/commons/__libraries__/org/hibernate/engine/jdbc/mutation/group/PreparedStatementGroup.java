// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.group;

import java.util.function.Predicate;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface PreparedStatementGroup
{
    int getNumberOfStatements();
    
    int getNumberOfActiveStatements();
    
    PreparedStatementDetails getSingleStatementDetails();
    
    void forEachStatement(final BiConsumer<String, PreparedStatementDetails> p0);
    
    PreparedStatementDetails resolvePreparedStatementDetails(final String p0);
    
    PreparedStatementDetails getPreparedStatementDetails(final String p0);
    
    void release();
    
    boolean hasMatching(final Predicate<PreparedStatementDetails> p0);
}
