// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model;

import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Expectation;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.TableDetails;

public interface TableMapping extends TableDetails
{
    String getTableName();
    
    default boolean containsTableName(final String tableName) {
        return this.getTableName().equals(tableName);
    }
    
    int getRelativePosition();
    
    boolean isOptional();
    
    boolean isInverse();
    
    boolean isIdentifierTable();
    
    MutationDetails getInsertDetails();
    
    MutationDetails getUpdateDetails();
    
    boolean isCascadeDeleteEnabled();
    
    MutationDetails getDeleteDetails();
    
    public static class MutationDetails
    {
        private final MutationType mutationType;
        private final Expectation expectation;
        private final String customSql;
        private final boolean callable;
        private final boolean dynamicMutation;
        
        public MutationDetails(final MutationType mutationType, final Expectation expectation, final String customSql, final boolean callable) {
            this(mutationType, expectation, customSql, callable, false);
        }
        
        public MutationDetails(final MutationType mutationType, final Expectation expectation, final String customSql, final boolean callable, final boolean dynamicMutation) {
            this.mutationType = mutationType;
            this.expectation = expectation;
            this.customSql = customSql;
            this.callable = callable;
            this.dynamicMutation = dynamicMutation;
        }
        
        public MutationType getMutationType() {
            return this.mutationType;
        }
        
        public Expectation getExpectation() {
            return this.expectation;
        }
        
        public String getCustomSql() {
            return this.customSql;
        }
        
        public boolean isCallable() {
            return this.callable;
        }
        
        public boolean isDynamicMutation() {
            return this.dynamicMutation;
        }
    }
}
