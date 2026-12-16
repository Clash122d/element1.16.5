// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

final class Vulcan_Qi extends Vulcan_Qz
{
    private static final long serialVersionUID = 1L;
    
    Vulcan_Qi() {
        this.Vulcan_HE(new Object[] { new Boolean(true) });
        this.Vulcan__(new Object[] { new Boolean(false) });
    }
    
    private Object readResolve() {
        return Vulcan_Qz.Vulcan_J;
    }
}
