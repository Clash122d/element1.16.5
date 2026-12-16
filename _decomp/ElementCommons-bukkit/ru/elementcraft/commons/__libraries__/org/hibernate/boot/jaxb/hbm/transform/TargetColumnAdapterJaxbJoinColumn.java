// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.transform;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbJoinColumn;

public class TargetColumnAdapterJaxbJoinColumn implements TargetColumnAdapter
{
    private final JaxbJoinColumn jaxbColumn;
    
    public TargetColumnAdapterJaxbJoinColumn(final ColumnDefaults columnDefaults) {
        this(new JaxbJoinColumn(), columnDefaults);
    }
    
    public TargetColumnAdapterJaxbJoinColumn(final JaxbJoinColumn jaxbColumn, final ColumnDefaults columnDefaults) {
        (this.jaxbColumn = jaxbColumn).setNullable(columnDefaults.isNullable());
        this.jaxbColumn.setUnique(columnDefaults.isUnique());
        this.jaxbColumn.setInsertable(columnDefaults.isInsertable());
        this.jaxbColumn.setUpdatable(columnDefaults.isUpdateable());
    }
    
    public JaxbJoinColumn getTargetColumn() {
        return this.jaxbColumn;
    }
    
    @Override
    public void setName(final String value) {
        this.jaxbColumn.setName(value);
    }
    
    @Override
    public void setTable(final String value) {
        this.jaxbColumn.setTable(value);
    }
    
    @Override
    public void setNullable(final Boolean value) {
        if (value != null) {
            this.jaxbColumn.setNullable(value);
        }
    }
    
    @Override
    public void setUnique(final Boolean value) {
        if (value != null) {
            this.jaxbColumn.setUnique(value);
        }
    }
    
    @Override
    public void setInsertable(final Boolean value) {
        if (value != null) {
            this.jaxbColumn.setInsertable(value);
        }
    }
    
    @Override
    public void setUpdatable(final Boolean value) {
        if (value != null) {
            this.jaxbColumn.setUpdatable(value);
        }
    }
    
    @Override
    public void setLength(final Integer value) {
    }
    
    @Override
    public void setPrecision(final Integer value) {
    }
    
    @Override
    public void setScale(final Integer value) {
    }
    
    @Override
    public void setColumnDefinition(final String value) {
        this.jaxbColumn.setColumnDefinition(value);
    }
    
    @Override
    public void setDefault(final String value) {
    }
    
    @Override
    public void setCheck(final String value) {
    }
    
    @Override
    public void setComment(final String value) {
    }
    
    @Override
    public void setRead(final String value) {
    }
    
    @Override
    public void setWrite(final String value) {
    }
}
