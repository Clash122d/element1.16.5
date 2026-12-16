// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.authentication.standard.ed25519.spec;

import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.authentication.standard.ed25519.math.ScalarOps;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.authentication.standard.ed25519.math.ed25519.Ed25519ScalarOps;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.authentication.standard.ed25519.math.Encoding;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.authentication.standard.ed25519.math.ed25519.Ed25519LittleEndianEncoding;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.authentication.standard.ed25519.Utils;
import java.util.Locale;
import java.util.Map;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.authentication.standard.ed25519.math.Curve;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.authentication.standard.ed25519.math.Field;

public class EdDSANamedCurveTable
{
    public static final String ED_25519 = "Ed25519";
    private static final Field ed25519field;
    private static final Curve ed25519curve;
    public static final EdDSANamedCurveSpec ED_25519_CURVE_SPEC;
    private static volatile HashMap<String, EdDSANamedCurveSpec> curves;
    
    private static synchronized void putCurve(final String name, final EdDSANamedCurveSpec curve) {
        final HashMap<String, EdDSANamedCurveSpec> newCurves = new HashMap<String, EdDSANamedCurveSpec>(EdDSANamedCurveTable.curves);
        newCurves.put(name, curve);
        EdDSANamedCurveTable.curves = newCurves;
    }
    
    public static void defineCurve(final EdDSANamedCurveSpec curve) {
        putCurve(curve.getName().toLowerCase(Locale.ENGLISH), curve);
    }
    
    public static EdDSANamedCurveSpec getByName(final String name) {
        return EdDSANamedCurveTable.curves.get(name.toLowerCase(Locale.ENGLISH));
    }
    
    static {
        ed25519field = new Field(256, Utils.hexToBytes("edffffffffffffffffffffffffffffffffffffffffffffffffffffffffffff7f"), new Ed25519LittleEndianEncoding());
        ed25519curve = new Curve(EdDSANamedCurveTable.ed25519field, Utils.hexToBytes("a3785913ca4deb75abd841414d0a700098e879777940c78c73fe6f2bee6c0352"), EdDSANamedCurveTable.ed25519field.fromByteArray(Utils.hexToBytes("b0a00e4a271beec478e42fad0618432fa7d7fb3d99004d2b0bdfc14f8024832b")));
        ED_25519_CURVE_SPEC = new EdDSANamedCurveSpec("Ed25519", EdDSANamedCurveTable.ed25519curve, "SHA-512", new Ed25519ScalarOps(), EdDSANamedCurveTable.ed25519curve.createPoint(Utils.hexToBytes("5866666666666666666666666666666666666666666666666666666666666666"), true));
        EdDSANamedCurveTable.curves = new HashMap<String, EdDSANamedCurveSpec>();
        defineCurve(EdDSANamedCurveTable.ED_25519_CURVE_SPEC);
    }
}
