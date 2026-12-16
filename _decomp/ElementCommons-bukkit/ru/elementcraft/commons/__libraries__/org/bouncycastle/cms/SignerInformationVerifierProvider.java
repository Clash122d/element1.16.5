// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cms;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.OperatorCreationException;

public interface SignerInformationVerifierProvider
{
    SignerInformationVerifier get(final SignerId p0) throws OperatorCreationException;
}
