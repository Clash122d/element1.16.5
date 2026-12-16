// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.index;

public class IndexType
{
    private boolean primaryKey;
    private boolean persistent;
    private boolean unique;
    private boolean hash;
    private boolean scan;
    private boolean spatial;
    private boolean belongsToConstraint;
    
    public static IndexType createPrimaryKey(final boolean persistent, final boolean hash) {
        final IndexType indexType = new IndexType();
        indexType.primaryKey = true;
        indexType.persistent = persistent;
        indexType.hash = hash;
        indexType.unique = true;
        return indexType;
    }
    
    public static IndexType createUnique(final boolean persistent, final boolean hash) {
        final IndexType indexType = new IndexType();
        indexType.unique = true;
        indexType.persistent = persistent;
        indexType.hash = hash;
        return indexType;
    }
    
    public static IndexType createNonUnique(final boolean b) {
        return createNonUnique(b, false, false);
    }
    
    public static IndexType createNonUnique(final boolean persistent, final boolean hash, final boolean spatial) {
        final IndexType indexType = new IndexType();
        indexType.persistent = persistent;
        indexType.hash = hash;
        indexType.spatial = spatial;
        return indexType;
    }
    
    public static IndexType createScan(final boolean persistent) {
        final IndexType indexType = new IndexType();
        indexType.persistent = persistent;
        indexType.scan = true;
        return indexType;
    }
    
    public void setBelongsToConstraint(final boolean belongsToConstraint) {
        this.belongsToConstraint = belongsToConstraint;
    }
    
    public boolean getBelongsToConstraint() {
        return this.belongsToConstraint;
    }
    
    public boolean isHash() {
        return this.hash;
    }
    
    public boolean isSpatial() {
        return this.spatial;
    }
    
    public boolean isPersistent() {
        return this.persistent;
    }
    
    public boolean isPrimaryKey() {
        return this.primaryKey;
    }
    
    public boolean isUnique() {
        return this.unique;
    }
    
    public String getSQL() {
        final StringBuilder sb = new StringBuilder();
        if (this.primaryKey) {
            sb.append("PRIMARY KEY");
            if (this.hash) {
                sb.append(" HASH");
            }
        }
        else {
            if (this.unique) {
                sb.append("UNIQUE ");
            }
            if (this.hash) {
                sb.append("HASH ");
            }
            if (this.spatial) {
                sb.append("SPATIAL ");
            }
            sb.append("INDEX");
        }
        return sb.toString();
    }
    
    public boolean isScan() {
        return this.scan;
    }
}
