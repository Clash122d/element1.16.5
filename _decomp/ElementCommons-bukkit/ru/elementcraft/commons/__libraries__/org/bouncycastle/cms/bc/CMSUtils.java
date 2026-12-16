// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.bc;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.KeyParameter;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CipherParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.GenericKey;

class CMSUtils
{
    static CipherParameters getBcKey(final GenericKey genericKey) {
        if (genericKey.getRepresentation() instanceof CipherParameters) {
            return (CipherParameters)genericKey.getRepresentation();
        }
        if (genericKey.getRepresentation() instanceof byte[]) {
            return new KeyParameter((byte[])genericKey.getRepresentation());
        }
        throw new IllegalArgumentException("unknown generic key type");
    }
}
