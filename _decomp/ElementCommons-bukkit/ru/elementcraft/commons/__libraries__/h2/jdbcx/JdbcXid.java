// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.jdbcx;

import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.util.Base64;
import javax.transaction.xa.Xid;
import ru.elementcraft.commons.__libraries__.h2.message.TraceObject;

public final class JdbcXid extends TraceObject implements Xid
{
    private static final String PREFIX = "XID";
    private static final Base64.Encoder ENCODER;
    private final int formatId;
    private final byte[] branchQualifier;
    private final byte[] globalTransactionId;
    
    JdbcXid(final JdbcDataSourceFactory jdbcDataSourceFactory, final int n, final String s) {
        this.setTrace(jdbcDataSourceFactory.getTrace(), 15, n);
        try {
            final String[] split = s.split("\\|");
            if (split.length == 4 && "XID".equals(split[0])) {
                this.formatId = Integer.parseInt(split[1]);
                final Base64.Decoder urlDecoder = Base64.getUrlDecoder();
                this.branchQualifier = urlDecoder.decode(split[2]);
                this.globalTransactionId = urlDecoder.decode(split[3]);
                return;
            }
        }
        catch (final IllegalArgumentException ex) {}
        throw DbException.get(90101, s);
    }
    
    static StringBuilder toString(final StringBuilder sb, final Xid xid) {
        return sb.append("XID").append('|').append(xid.getFormatId()).append('|').append(JdbcXid.ENCODER.encodeToString(xid.getBranchQualifier())).append('|').append(JdbcXid.ENCODER.encodeToString(xid.getGlobalTransactionId()));
    }
    
    @Override
    public int getFormatId() {
        this.debugCodeCall("getFormatId");
        return this.formatId;
    }
    
    @Override
    public byte[] getBranchQualifier() {
        this.debugCodeCall("getBranchQualifier");
        return this.branchQualifier;
    }
    
    @Override
    public byte[] getGlobalTransactionId() {
        this.debugCodeCall("getGlobalTransactionId");
        return this.globalTransactionId;
    }
    
    static {
        ENCODER = Base64.getUrlEncoder().withoutPadding();
    }
}
