// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.authentication.standard.ed25519.spec;

import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.authentication.standard.ed25519.math.GroupElement;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.authentication.standard.ed25519.math.ScalarOps;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.authentication.standard.ed25519.math.Curve;

public class EdDSANamedCurveSpec extends EdDSAParameterSpec
{
    private static final long serialVersionUID = -4080022735829727073L;
    private final String name;
    
    public EdDSANamedCurveSpec(final String name, final Curve curve, final String hashAlgo, final ScalarOps sc, final GroupElement B) {
        super(curve, hashAlgo, sc, B);
        this.name = name;
    }
    
    public String getName() {
        return this.name;
    }
}
