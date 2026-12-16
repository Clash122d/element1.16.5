// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc;

import java.util.Objects;
import java.util.Arrays;
import javax.transaction.xa.Xid;

public class MariaDbXid implements Xid
{
    private final int formatId;
    private final byte[] globalTransactionId;
    private final byte[] branchQualifier;
    
    public MariaDbXid(final int formatId, final byte[] globalTransactionId, final byte[] branchQualifier) {
        this.formatId = formatId;
        this.globalTransactionId = globalTransactionId;
        this.branchQualifier = branchQualifier;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj instanceof Xid) {
            final Xid other = (Xid)obj;
            return this.formatId == other.getFormatId() && Arrays.equals(this.globalTransactionId, other.getGlobalTransactionId()) && Arrays.equals(this.branchQualifier, other.getBranchQualifier());
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int result = Objects.hash(this.formatId);
        result = 31 * result + Arrays.hashCode(this.globalTransactionId);
        result = 31 * result + Arrays.hashCode(this.branchQualifier);
        return result;
    }
    
    @Override
    public int getFormatId() {
        return this.formatId;
    }
    
    @Override
    public byte[] getGlobalTransactionId() {
        return this.globalTransactionId;
    }
    
    @Override
    public byte[] getBranchQualifier() {
        return this.branchQualifier;
    }
}
