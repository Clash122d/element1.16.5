// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.internal;

import java.util.function.Predicate;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.group.PreparedStatementDetails;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.group.PreparedStatementGroup;

public class PreparedStatementGroupNone implements PreparedStatementGroup
{
    public static final PreparedStatementGroupNone GROUP_OF_NONE;
    
    @Override
    public int getNumberOfStatements() {
        return 0;
    }
    
    @Override
    public int getNumberOfActiveStatements() {
        return 0;
    }
    
    @Override
    public PreparedStatementDetails getSingleStatementDetails() {
        return null;
    }
    
    @Override
    public void forEachStatement(final BiConsumer<String, PreparedStatementDetails> action) {
    }
    
    @Override
    public PreparedStatementDetails resolvePreparedStatementDetails(final String tableName) {
        return null;
    }
    
    @Override
    public PreparedStatementDetails getPreparedStatementDetails(final String tableName) {
        return null;
    }
    
    @Override
    public boolean hasMatching(final Predicate<PreparedStatementDetails> filter) {
        return false;
    }
    
    @Override
    public void release() {
    }
    
    static {
        GROUP_OF_NONE = new PreparedStatementGroupNone();
    }
}
