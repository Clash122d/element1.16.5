// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.xmss;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.Digest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1ObjectIdentifier;

final class WOTSPlusParameters
{
    private final XMSSOid oid;
    private final int digestSize;
    private final int winternitzParameter;
    private final int len;
    private final int len1;
    private final int len2;
    private final ASN1ObjectIdentifier treeDigest;
    
    protected WOTSPlusParameters(final ASN1ObjectIdentifier treeDigest) {
        if (treeDigest == null) {
            throw new NullPointerException("treeDigest == null");
        }
        this.treeDigest = treeDigest;
        final Digest digest = DigestUtil.getDigest(treeDigest);
        this.digestSize = XMSSUtil.getDigestSize(digest);
        this.winternitzParameter = 16;
        this.len1 = (int)Math.ceil(8 * this.digestSize / (double)XMSSUtil.log2(this.winternitzParameter));
        this.len2 = (int)Math.floor(XMSSUtil.log2(this.len1 * (this.winternitzParameter - 1)) / XMSSUtil.log2(this.winternitzParameter)) + 1;
        this.len = this.len1 + this.len2;
        this.oid = WOTSPlusOid.lookup(digest.getAlgorithmName(), this.digestSize, this.winternitzParameter, this.len);
        if (this.oid == null) {
            throw new IllegalArgumentException("cannot find OID for digest algorithm: " + digest.getAlgorithmName());
        }
    }
    
    protected XMSSOid getOid() {
        return this.oid;
    }
    
    protected int getTreeDigestSize() {
        return this.digestSize;
    }
    
    protected int getWinternitzParameter() {
        return this.winternitzParameter;
    }
    
    protected int getLen() {
        return this.len;
    }
    
    protected int getLen1() {
        return this.len1;
    }
    
    protected int getLen2() {
        return this.len2;
    }
    
    public ASN1ObjectIdentifier getTreeDigest() {
        return this.treeDigest;
    }
}
