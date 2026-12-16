// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.endo;

import java.math.BigInteger;

public class GLVTypeBParameters
{
    protected final BigInteger beta;
    protected final BigInteger lambda;
    protected final ScalarSplitParameters splitParams;
    
    @Deprecated
    public GLVTypeBParameters(final BigInteger beta, final BigInteger lambda, final BigInteger[] array, final BigInteger[] array2, final BigInteger bigInteger, final BigInteger bigInteger2, final int n) {
        this.beta = beta;
        this.lambda = lambda;
        this.splitParams = new ScalarSplitParameters(array, array2, bigInteger, bigInteger2, n);
    }
    
    public GLVTypeBParameters(final BigInteger beta, final BigInteger lambda, final ScalarSplitParameters splitParams) {
        this.beta = beta;
        this.lambda = lambda;
        this.splitParams = splitParams;
    }
    
    public BigInteger getBeta() {
        return this.beta;
    }
    
    public BigInteger getLambda() {
        return this.lambda;
    }
    
    public ScalarSplitParameters getSplitParams() {
        return this.splitParams;
    }
    
    @Deprecated
    public BigInteger getV1A() {
        return this.getSplitParams().getV1A();
    }
    
    @Deprecated
    public BigInteger getV1B() {
        return this.getSplitParams().getV1B();
    }
    
    @Deprecated
    public BigInteger getV2A() {
        return this.getSplitParams().getV2A();
    }
    
    @Deprecated
    public BigInteger getV2B() {
        return this.getSplitParams().getV2B();
    }
    
    @Deprecated
    public BigInteger getG1() {
        return this.getSplitParams().getG1();
    }
    
    @Deprecated
    public BigInteger getG2() {
        return this.getSplitParams().getG2();
    }
    
    @Deprecated
    public int getBits() {
        return this.getSplitParams().getBits();
    }
}
