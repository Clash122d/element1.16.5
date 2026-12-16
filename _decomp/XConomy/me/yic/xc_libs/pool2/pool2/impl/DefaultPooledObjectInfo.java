// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.pool2.pool2.impl;

import java.text.SimpleDateFormat;
import java.io.Writer;
import java.io.PrintWriter;
import java.io.StringWriter;
import me.yic.xc_libs.pool2.pool2.PooledObject;

public class DefaultPooledObjectInfo implements DefaultPooledObjectInfoMBean
{
    private static final String PATTERN = "yyyy-MM-dd HH:mm:ss Z";
    private final PooledObject<?> pooledObject;
    
    public DefaultPooledObjectInfo(final PooledObject<?> pooledObject) {
        this.pooledObject = pooledObject;
    }
    
    @Override
    public long getBorrowedCount() {
        return this.pooledObject.getBorrowedCount();
    }
    
    @Override
    public long getCreateTime() {
        return this.pooledObject.getCreateInstant().toEpochMilli();
    }
    
    @Override
    public String getCreateTimeFormatted() {
        return this.getTimeFormatted(this.getCreateTime());
    }
    
    @Override
    public long getLastBorrowTime() {
        return this.pooledObject.getLastBorrowInstant().toEpochMilli();
    }
    
    @Override
    public String getLastBorrowTimeFormatted() {
        return this.getTimeFormatted(this.getLastBorrowTime());
    }
    
    @Override
    public String getLastBorrowTrace() {
        final StringWriter sw = new StringWriter();
        this.pooledObject.printStackTrace(new PrintWriter(sw));
        return sw.toString();
    }
    
    @Override
    public long getLastReturnTime() {
        return this.pooledObject.getLastReturnInstant().toEpochMilli();
    }
    
    @Override
    public String getLastReturnTimeFormatted() {
        return this.getTimeFormatted(this.getLastReturnTime());
    }
    
    @Override
    public String getPooledObjectToString() {
        return this.pooledObject.getObject().toString();
    }
    
    @Override
    public String getPooledObjectType() {
        return this.pooledObject.getObject().getClass().getName();
    }
    
    private String getTimeFormatted(final long millis) {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss Z").format(millis);
    }
    
    @Override
    public String toString() {
        final StringBuilder builder = new StringBuilder();
        builder.append("DefaultPooledObjectInfo [pooledObject=");
        builder.append(this.pooledObject);
        builder.append("]");
        return builder.toString();
    }
}
