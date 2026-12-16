// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface SelectableMapping extends SqlTypedMapping
{
    String getContainingTableExpression();
    
    String getSelectionExpression();
    
    default String getSelectableName() {
        return this.getSelectionExpression();
    }
    
    default SelectablePath getSelectablePath() {
        return new SelectablePath(this.getSelectableName());
    }
    
    String getCustomReadExpression();
    
    String getCustomWriteExpression();
    
    default String getWriteExpression() {
        final String customWriteExpression = this.getCustomWriteExpression();
        return (customWriteExpression != null) ? customWriteExpression : "?";
    }
    
    boolean isFormula();
    
    boolean isNullable();
    
    boolean isInsertable();
    
    boolean isUpdateable();
    
    boolean isPartitioned();
}
