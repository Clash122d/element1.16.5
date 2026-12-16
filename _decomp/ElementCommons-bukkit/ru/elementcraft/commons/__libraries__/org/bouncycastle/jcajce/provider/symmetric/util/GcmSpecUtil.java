// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.symmetric.util;

import java.security.InvalidAlgorithmParameterException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.AEADParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.KeyParameter;
import java.security.spec.InvalidParameterSpecException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Integers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.GCMParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import java.security.spec.AlgorithmParameterSpec;
import java.security.PrivilegedActionException;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.lang.reflect.Method;

public class GcmSpecUtil
{
    static final Class gcmSpecClass;
    static final Method tLen;
    static final Method iv;
    
    private static Method extractMethod(final String s) {
        try {
            return AccessController.doPrivileged((PrivilegedExceptionAction<Method>)new PrivilegedExceptionAction() {
                public Object run() throws Exception {
                    return GcmSpecUtil.gcmSpecClass.getDeclaredMethod(s, (Class[])new Class[0]);
                }
            });
        }
        catch (final PrivilegedActionException ex) {
            return null;
        }
    }
    
    public static boolean gcmSpecExists() {
        return GcmSpecUtil.gcmSpecClass != null;
    }
    
    public static boolean isGcmSpec(final AlgorithmParameterSpec algorithmParameterSpec) {
        return GcmSpecUtil.gcmSpecClass != null && GcmSpecUtil.gcmSpecClass.isInstance(algorithmParameterSpec);
    }
    
    public static boolean isGcmSpec(final Class clazz) {
        return GcmSpecUtil.gcmSpecClass == clazz;
    }
    
    public static AlgorithmParameterSpec extractGcmSpec(final ASN1Primitive asn1Primitive) throws InvalidParameterSpecException {
        try {
            final GCMParameters instance = GCMParameters.getInstance(asn1Primitive);
            return GcmSpecUtil.gcmSpecClass.getConstructor(Integer.TYPE, byte[].class).newInstance(Integers.valueOf(instance.getIcvLen() * 8), instance.getNonce());
        }
        catch (final NoSuchMethodException ex) {
            throw new InvalidParameterSpecException("No constructor found!");
        }
        catch (final Exception ex2) {
            throw new InvalidParameterSpecException("Construction failed: " + ex2.getMessage());
        }
    }
    
    static AEADParameters extractAeadParameters(final KeyParameter keyParameter, final AlgorithmParameterSpec algorithmParameterSpec) throws InvalidAlgorithmParameterException {
        try {
            return AccessController.doPrivileged((PrivilegedExceptionAction<AEADParameters>)new PrivilegedExceptionAction() {
                public Object run() throws Exception {
                    return new AEADParameters(keyParameter, (int)GcmSpecUtil.tLen.invoke(algorithmParameterSpec, new Object[0]), (byte[])GcmSpecUtil.iv.invoke(algorithmParameterSpec, new Object[0]));
                }
            });
        }
        catch (final Exception ex) {
            throw new InvalidAlgorithmParameterException("Cannot process GCMParameterSpec.");
        }
    }
    
    public static GCMParameters extractGcmParameters(final AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
        try {
            return AccessController.doPrivileged((PrivilegedExceptionAction<GCMParameters>)new PrivilegedExceptionAction() {
                public Object run() throws Exception {
                    return new GCMParameters((byte[])GcmSpecUtil.iv.invoke(algorithmParameterSpec, new Object[0]), (int)GcmSpecUtil.tLen.invoke(algorithmParameterSpec, new Object[0]) / 8);
                }
            });
        }
        catch (final Exception ex) {
            throw new InvalidParameterSpecException("Cannot process GCMParameterSpec");
        }
    }
    
    static {
        gcmSpecClass = ClassUtil.loadClass(GcmSpecUtil.class, "javax.crypto.spec.GCMParameterSpec");
        if (GcmSpecUtil.gcmSpecClass != null) {
            tLen = extractMethod("getTLen");
            iv = extractMethod("getIV");
        }
        else {
            tLen = null;
            iv = null;
        }
    }
}
