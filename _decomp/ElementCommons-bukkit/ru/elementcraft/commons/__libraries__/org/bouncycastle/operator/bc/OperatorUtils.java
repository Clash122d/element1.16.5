// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.bc;

import java.security.Key;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.GenericKey;

class OperatorUtils
{
    static byte[] getKeyBytes(final GenericKey genericKey) {
        if (genericKey.getRepresentation() instanceof Key) {
            return ((Key)genericKey.getRepresentation()).getEncoded();
        }
        if (genericKey.getRepresentation() instanceof byte[]) {
            return (byte[])genericKey.getRepresentation();
        }
        throw new IllegalArgumentException("unknown generic key type");
    }
}
