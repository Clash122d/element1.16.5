// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.spi;

public class Limit
{
    public static final Limit NONE;
    private Integer firstRow;
    private Integer maxRows;
    
    public Limit() {
    }
    
    public Limit(final Integer firstRow, final Integer maxRows) {
        this.firstRow = firstRow;
        this.maxRows = maxRows;
    }
    
    public boolean isEmpty() {
        return this.firstRow == null && this.maxRows == null;
    }
    
    public Limit makeCopy() {
        return new Limit(this.firstRow, this.maxRows);
    }
    
    public Integer getFirstRow() {
        return this.firstRow;
    }
    
    public int getFirstRowJpa() {
        return (this.firstRow == null) ? 0 : this.firstRow;
    }
    
    public void setFirstRow(final Integer firstRow) {
        this.firstRow = firstRow;
    }
    
    public Integer getMaxRows() {
        return this.maxRows;
    }
    
    public int getMaxRowsJpa() {
        return (this.maxRows == null) ? Integer.MAX_VALUE : this.maxRows;
    }
    
    public void setMaxRows(final int maxRows) {
        if (maxRows < 0) {
            this.maxRows = null;
        }
        else {
            this.maxRows = maxRows;
        }
    }
    
    public void setMaxRows(final Integer maxRows) {
        if (maxRows != null && maxRows < 0) {
            this.maxRows = null;
        }
        else {
            this.maxRows = maxRows;
        }
    }
    
    public boolean isCompatible(final Limit limit) {
        if (limit == null) {
            return this.isEmpty();
        }
        if (this == limit) {
            return true;
        }
        if (this.firstRow != null) {
            if (this.firstRow.equals(limit.firstRow)) {
                return (this.maxRows != null) ? this.maxRows.equals(limit.maxRows) : (limit.maxRows == null);
            }
        }
        else if (limit.firstRow == null) {
            return (this.maxRows != null) ? this.maxRows.equals(limit.maxRows) : (limit.maxRows == null);
        }
        return false;
    }
    
    static {
        NONE = new Limit();
    }
}
