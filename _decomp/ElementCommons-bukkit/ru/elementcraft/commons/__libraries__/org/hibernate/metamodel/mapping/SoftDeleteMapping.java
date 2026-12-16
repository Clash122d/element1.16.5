// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

public interface SoftDeleteMapping extends SelectableMapping, VirtualModelPart, SqlExpressible
{
    String getColumnName();
    
    String getTableName();
    
    Object getDeletedLiteralValue();
    
    String getDeletedLiteralText();
    
    Object getNonDeletedLiteralValue();
    
    String getNonDeletedLiteralText();
    
    default String getSelectionExpression() {
        return this.getColumnName();
    }
    
    default String getSelectableName() {
        return this.getColumnName();
    }
    
    default String getWriteExpression() {
        return this.getNonDeletedLiteralText();
    }
    
    default String getContainingTableExpression() {
        return this.getTableName();
    }
    
    default String getCustomReadExpression() {
        return null;
    }
    
    default String getCustomWriteExpression() {
        return null;
    }
    
    default boolean isFormula() {
        return false;
    }
    
    default boolean isNullable() {
        return false;
    }
    
    default boolean isInsertable() {
        return true;
    }
    
    default boolean isUpdateable() {
        return true;
    }
    
    default boolean isPartitioned() {
        return false;
    }
    
    default String getColumnDefinition() {
        return null;
    }
    
    default Long getLength() {
        return null;
    }
    
    default Integer getPrecision() {
        return null;
    }
    
    default Integer getScale() {
        return null;
    }
    
    default Integer getTemporalPrecision() {
        return null;
    }
}
