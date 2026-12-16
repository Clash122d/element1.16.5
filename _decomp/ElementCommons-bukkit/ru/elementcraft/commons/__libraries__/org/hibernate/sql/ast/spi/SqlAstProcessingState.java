// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi;

public interface SqlAstProcessingState
{
    SqlAstProcessingState getParentState();
    
    SqlExpressionResolver getSqlExpressionResolver();
    
    SqlAstCreationState getSqlAstCreationState();
    
    default boolean isTopLevel() {
        return this.getParentState() == null;
    }
}
