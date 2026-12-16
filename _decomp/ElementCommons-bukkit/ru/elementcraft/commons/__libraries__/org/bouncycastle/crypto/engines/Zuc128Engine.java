// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.engines;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Memoable;

public final class Zuc128Engine extends Zuc128CoreEngine
{
    public Zuc128Engine() {
    }
    
    private Zuc128Engine(final Zuc128Engine zuc128Engine) {
        super(zuc128Engine);
    }
    
    @Override
    public Memoable copy() {
        return new Zuc128Engine(this);
    }
}
