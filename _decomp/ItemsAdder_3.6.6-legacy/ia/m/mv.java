// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

public enum mV
{
    SUCCESS("SUCCESS"), 
    CONSUME("CONSUME"), 
    PASS("PASS"), 
    FAIL("FAIL");
    
    final String str;
    
    private mV(final String str) {
        this.str = str;
    }
    
    public static <T extends Enum> mV a(final T t) {
        if (t == null) {
            return null;
        }
        for (final mV mv : values()) {
            if (mv.str.equals(t.toString())) {
                return mv;
            }
        }
        return null;
    }
}
