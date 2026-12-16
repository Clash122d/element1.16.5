// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.aggregate;

public final class ListaggArguments
{
    private String separator;
    private boolean onOverflowTruncate;
    private String filter;
    private boolean withoutCount;
    
    public void setSeparator(final String s) {
        this.separator = ((s != null) ? s : "");
    }
    
    public String getSeparator() {
        return this.separator;
    }
    
    public String getEffectiveSeparator() {
        return (this.separator != null) ? this.separator : ",";
    }
    
    public void setOnOverflowTruncate(final boolean onOverflowTruncate) {
        this.onOverflowTruncate = onOverflowTruncate;
    }
    
    public boolean getOnOverflowTruncate() {
        return this.onOverflowTruncate;
    }
    
    public void setFilter(final String s) {
        this.filter = ((s != null) ? s : "");
    }
    
    public String getFilter() {
        return this.filter;
    }
    
    public String getEffectiveFilter() {
        return (this.filter != null) ? this.filter : "...";
    }
    
    public void setWithoutCount(final boolean withoutCount) {
        this.withoutCount = withoutCount;
    }
    
    public boolean isWithoutCount() {
        return this.withoutCount;
    }
}
