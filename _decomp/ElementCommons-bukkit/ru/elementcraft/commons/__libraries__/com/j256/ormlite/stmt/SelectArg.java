// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;

public class SelectArg extends BaseArgumentHolder
{
    private boolean hasBeenSet;
    private Object value;
    
    public SelectArg() {
        this.hasBeenSet = false;
        this.value = null;
    }
    
    public SelectArg(final String columnName, final Object value) {
        super(columnName);
        this.hasBeenSet = false;
        this.value = null;
        this.setValue(value);
    }
    
    public SelectArg(final SqlType sqlType, final Object value) {
        super(sqlType);
        this.hasBeenSet = false;
        this.value = null;
        this.setValue(value);
    }
    
    public SelectArg(final SqlType sqlType) {
        super(sqlType);
        this.hasBeenSet = false;
        this.value = null;
    }
    
    public SelectArg(final Object value) {
        this.hasBeenSet = false;
        this.value = null;
        this.setValue(value);
    }
    
    @Override
    protected Object getValue() {
        return this.value;
    }
    
    @Override
    public void setValue(final Object value) {
        this.hasBeenSet = true;
        this.value = value;
    }
    
    @Override
    protected boolean isValueSet() {
        return this.hasBeenSet;
    }
}
