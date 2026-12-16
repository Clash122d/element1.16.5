// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.config;

import java.util.Map;
import java.util.Set;
import java.security.spec.DSAParameterSpec;
import javax.crypto.spec.DHParameterSpec;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jce.spec.ECParameterSpec;

public interface ProviderConfiguration
{
    ECParameterSpec getEcImplicitlyCa();
    
    DHParameterSpec getDHDefaultParameters(final int p0);
    
    DSAParameterSpec getDSADefaultParameters(final int p0);
    
    Set getAcceptableNamedCurves();
    
    Map getAdditionalECParameters();
}
