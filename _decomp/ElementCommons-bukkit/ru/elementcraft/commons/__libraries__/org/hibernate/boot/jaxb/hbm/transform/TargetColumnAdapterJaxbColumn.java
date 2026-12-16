// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.transform;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbColumn;

public class TargetColumnAdapterJaxbColumn implements TargetColumnAdapter
{
    private final JaxbColumn jaxbColumn;
    
    public TargetColumnAdapterJaxbColumn(final ColumnDefaults columnDefaults) {
        this(new JaxbColumn(), columnDefaults);
    }
    
    public TargetColumnAdapterJaxbColumn(final JaxbColumn jaxbColumn, final ColumnDefaults columnDefaults) {
        (this.jaxbColumn = jaxbColumn).setLength(columnDefaults.getLength());
        this.jaxbColumn.setScale(columnDefaults.getScale());
        this.jaxbColumn.setPrecision(columnDefaults.getPrecision());
        this.jaxbColumn.setNullable(columnDefaults.isNullable());
        this.jaxbColumn.setUnique(columnDefaults.isUnique());
        this.jaxbColumn.setInsertable(columnDefaults.isInsertable());
        this.jaxbColumn.setUpdatable(columnDefaults.isUpdateable());
    }
    
    public JaxbColumn getTargetColumn() {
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
        if (value != null) {
            this.jaxbColumn.setLength(value);
        }
    }
    
    @Override
    public void setPrecision(final Integer value) {
        if (value != null) {
            this.jaxbColumn.setPrecision(value);
        }
    }
    
    @Override
    public void setScale(final Integer value) {
        if (value != null) {
            this.jaxbColumn.setScale(value);
        }
    }
    
    @Override
    public void setColumnDefinition(final String value) {
        this.jaxbColumn.setColumnDefinition(value);
    }
    
    @Override
    public void setDefault(final String value) {
        this.jaxbColumn.setDefault(value);
    }
    
    @Override
    public void setCheck(final String value) {
        this.jaxbColumn.setCheck(value);
    }
    
    @Override
    public void setComment(final String value) {
        this.jaxbColumn.setComment(value);
    }
    
    @Override
    public void setRead(final String value) {
        this.jaxbColumn.setRead(value);
    }
    
    @Override
    public void setWrite(final String value) {
        this.jaxbColumn.setWrite(value);
    }
}
