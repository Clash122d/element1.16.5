// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.lms;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.AsymmetricKeyParameter;

public abstract class LMSKeyParameters extends AsymmetricKeyParameter implements Encodable
{
    protected LMSKeyParameters(final boolean b) {
        super(b);
    }
    
    public abstract byte[] getEncoded() throws IOException;
}
