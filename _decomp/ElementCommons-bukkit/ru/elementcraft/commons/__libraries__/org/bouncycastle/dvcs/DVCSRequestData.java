// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.dvcs;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.dvcs.Data;

public abstract class DVCSRequestData
{
    protected Data data;
    
    protected DVCSRequestData(final Data data) {
        this.data = data;
    }
    
    public Data toASN1Structure() {
        return this.data;
    }
}
