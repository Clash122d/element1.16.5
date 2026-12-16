// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.updatechecker;

public enum UpdateChecker$UpdateCheckerStatus
{
    public static final UpdateChecker$UpdateCheckerStatus OUTDATED;
    public static final UpdateChecker$UpdateCheckerStatus PRE_RELEASE;
    public static final UpdateChecker$UpdateCheckerStatus UP_TO_DATE;
    public static final UpdateChecker$UpdateCheckerStatus FAILED;
    private static final UpdateChecker$UpdateCheckerStatus[] $VALUES;
    private static int Vulcan_k;
    
    private UpdateChecker$UpdateCheckerStatus(final String name, final int ordinal) {
    }
    
    static {
        OUTDATED = new UpdateChecker$UpdateCheckerStatus("OUTDATED", 0);
        PRE_RELEASE = new UpdateChecker$UpdateCheckerStatus("PRE_RELEASE", 1);
        UP_TO_DATE = new UpdateChecker$UpdateCheckerStatus("UP_TO_DATE", 2);
        FAILED = new UpdateChecker$UpdateCheckerStatus("FAILED", 3);
        final int n = 0;
        $VALUES = new UpdateChecker$UpdateCheckerStatus[] { UpdateChecker$UpdateCheckerStatus.OUTDATED, UpdateChecker$UpdateCheckerStatus.PRE_RELEASE, UpdateChecker$UpdateCheckerStatus.UP_TO_DATE, UpdateChecker$UpdateCheckerStatus.FAILED };
        Vulcan_I(n);
    }
    
    public static void Vulcan_I(final int vulcan_k) {
        UpdateChecker$UpdateCheckerStatus.Vulcan_k = vulcan_k;
    }
    
    public static int Vulcan_X() {
        return UpdateChecker$UpdateCheckerStatus.Vulcan_k;
    }
    
    public static int Vulcan_u() {
        final int vulcan_X = Vulcan_X();
        try {
            if (vulcan_X == 0) {
                return 81;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return 0;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
