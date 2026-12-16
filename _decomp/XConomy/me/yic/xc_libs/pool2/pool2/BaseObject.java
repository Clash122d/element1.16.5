// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.pool2.pool2;

public abstract class BaseObject
{
    @Override
    public String toString() {
        final StringBuilder builder = new StringBuilder();
        builder.append(this.getClass().getSimpleName());
        builder.append(" [");
        this.toStringAppendFields(builder);
        builder.append("]");
        return builder.toString();
    }
    
    protected void toStringAppendFields(final StringBuilder builder) {
    }
}
