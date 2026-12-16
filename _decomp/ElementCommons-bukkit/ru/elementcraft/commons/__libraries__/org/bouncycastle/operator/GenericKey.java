// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.operator;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class GenericKey
{
    private AlgorithmIdentifier algorithmIdentifier;
    private Object representation;
    
    @Deprecated
    public GenericKey(final Object representation) {
        this.algorithmIdentifier = null;
        this.representation = representation;
    }
    
    public GenericKey(final AlgorithmIdentifier algorithmIdentifier, final byte[] representation) {
        this.algorithmIdentifier = algorithmIdentifier;
        this.representation = representation;
    }
    
    protected GenericKey(final AlgorithmIdentifier algorithmIdentifier, final Object representation) {
        this.algorithmIdentifier = algorithmIdentifier;
        this.representation = representation;
    }
    
    public AlgorithmIdentifier getAlgorithmIdentifier() {
        return this.algorithmIdentifier;
    }
    
    public Object getRepresentation() {
        return this.representation;
    }
}
