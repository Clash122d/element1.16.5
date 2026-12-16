// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.transform;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmColumnType;

public class SourceColumnAdapterJaxbHbmColumnType implements SourceColumnAdapter
{
    private final JaxbHbmColumnType hbmColumn;
    
    public SourceColumnAdapterJaxbHbmColumnType(final JaxbHbmColumnType hbmColumn) {
        this.hbmColumn = hbmColumn;
    }
    
    @Override
    public String getName() {
        return this.hbmColumn.getName();
    }
    
    @Override
    public Boolean isNotNull() {
        return this.hbmColumn.isNotNull();
    }
    
    @Override
    public Boolean isUnique() {
        return this.hbmColumn.isUnique();
    }
    
    @Override
    public Integer getLength() {
        return this.hbmColumn.getLength();
    }
    
    @Override
    public Integer getPrecision() {
        return this.hbmColumn.getPrecision();
    }
    
    @Override
    public Integer getScale() {
        return this.hbmColumn.getScale();
    }
    
    @Override
    public String getSqlType() {
        return this.hbmColumn.getSqlType();
    }
    
    @Override
    public String getComment() {
        return this.hbmColumn.getComment();
    }
    
    @Override
    public String getCheck() {
        return this.hbmColumn.getCheck();
    }
    
    @Override
    public String getDefault() {
        return this.hbmColumn.getDefault();
    }
    
    @Override
    public String getIndex() {
        return this.hbmColumn.getIndex();
    }
    
    @Override
    public String getUniqueKey() {
        return this.hbmColumn.getUniqueKey();
    }
    
    @Override
    public String getRead() {
        return this.hbmColumn.getRead();
    }
    
    @Override
    public String getWrite() {
        return this.hbmColumn.getWrite();
    }
}
