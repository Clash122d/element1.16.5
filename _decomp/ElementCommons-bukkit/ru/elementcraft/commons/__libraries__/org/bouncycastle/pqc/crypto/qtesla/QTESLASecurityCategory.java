// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.qtesla;

public class QTESLASecurityCategory
{
    public static final int PROVABLY_SECURE_I = 5;
    public static final int PROVABLY_SECURE_III = 6;
    
    private QTESLASecurityCategory() {
    }
    
    static void validate(final int i) {
        switch (i) {
            case 5:
            case 6: {
                return;
            }
            default: {
                throw new IllegalArgumentException("unknown security category: " + i);
            }
        }
    }
    
    static int getPrivateSize(final int i) {
        switch (i) {
            case 5: {
                return 5224;
            }
            case 6: {
                return 12392;
            }
            default: {
                throw new IllegalArgumentException("unknown security category: " + i);
            }
        }
    }
    
    static int getPublicSize(final int i) {
        switch (i) {
            case 5: {
                return 14880;
            }
            case 6: {
                return 38432;
            }
            default: {
                throw new IllegalArgumentException("unknown security category: " + i);
            }
        }
    }
    
    static int getSignatureSize(final int i) {
        switch (i) {
            case 5: {
                return 2592;
            }
            case 6: {
                return 5664;
            }
            default: {
                throw new IllegalArgumentException("unknown security category: " + i);
            }
        }
    }
    
    public static String getName(final int i) {
        switch (i) {
            case 5: {
                return "qTESLA-p-I";
            }
            case 6: {
                return "qTESLA-p-III";
            }
            default: {
                throw new IllegalArgumentException("unknown security category: " + i);
            }
        }
    }
}
