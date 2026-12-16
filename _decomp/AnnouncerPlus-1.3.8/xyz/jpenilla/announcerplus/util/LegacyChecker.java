// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.util;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.util.logging.Logger;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f" }, d2 = { "Lxyz/jpenilla/announcerplus/util/LegacyChecker;", "", "logger", "Ljava/util/logging/Logger;", "<init>", "(Ljava/util/logging/Logger;)V", "legacyCheck", "", "check", "", "message", "Companion", "AnnouncerPlus" })
public final class LegacyChecker
{
    @NotNull
    private static final Companion Companion;
    @NotNull
    private final Logger logger;
    private final boolean legacyCheck;
    @NotNull
    private static final String DISABLE_LEGACY_CHECK_PROPERTY_NAME = "AnnouncerPlus.disableLegacyCheck";
    @NotNull
    private static final String SECTION_SYMBOL_STRING = "§";
    @NotNull
    private static final String EMPTY_STRING = "";
    
    public LegacyChecker(@NotNull final Logger logger) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "logger"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: invokespecial   java/lang/Object.<init>:()V
        //    10: aload_0         /* this */
        //    11: aload_1         /* logger */
        //    12: putfield        xyz/jpenilla/announcerplus/util/LegacyChecker.logger:Ljava/util/logging/Logger;
        //    15: aload_0         /* this */
        //    16: aload_0         /* this */
        //    17: checkcast       Lxyz/jpenilla/announcerplus/util/LegacyChecker;
        //    20: astore_2       
        //    21: astore          5
        //    23: iconst_0       
        //    24: istore_3        /* $i$a$-run-LegacyChecker$legacyCheck$1 */
        //    25: ldc             "AnnouncerPlus.disableLegacyCheck"
        //    27: invokestatic    java/lang/Boolean.getBoolean:(Ljava/lang/String;)Z
        //    30: istore          disableCheck
        //    32: iload           disableCheck
        //    34: ifeq            46
        //    37: aload_2         /* $this$legacyCheck_u24lambda_u240 */
        //    38: getfield        xyz/jpenilla/announcerplus/util/LegacyChecker.logger:Ljava/util/logging/Logger;
        //    41: ldc             "System property 'AnnouncerPlus.disableLegacyCheck' has been set to 'true'. This disables safeguards against unsupported behavior, and as such, you forfeit any support by having this set."
        //    43: invokevirtual   java/util/logging/Logger.warning:(Ljava/lang/String;)V
        //    46: iload           disableCheck
        //    48: ifne            55
        //    51: iconst_1       
        //    52: goto            56
        //    55: iconst_0       
        //    56: istore          6
        //    58: aload           5
        //    60: iload           6
        //    62: nop            
        //    63: putfield        xyz/jpenilla/announcerplus/util/LegacyChecker.legacyCheck:Z
        //    66: return         
        //    StackMapTable: 00 03 FF 00 2E 00 06 07 00 02 07 00 3F 07 00 02 01 01 07 00 02 00 00 08 40 01
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createConstructor(AstBuilder.java:799)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:635)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public final String check(@NotNull final String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (this.legacyCheck && StringsKt__StringsKt.contains$default(message, '§', false, 2, null)) {
            this.logger.warning("Legacy color codes have been detected in a message. This is not supported behavior. Message: '" + StringsKt__StringsJVMKt.replace$default(message, '§', '&', false, 4, null) + '\'');
            return StringsKt__StringsJVMKt.replace$default(message, "§", "", false, 4, null);
        }
        return message;
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b" }, d2 = { "Lxyz/jpenilla/announcerplus/util/LegacyChecker$Companion;", "", "<init>", "()V", "DISABLE_LEGACY_CHECK_PROPERTY_NAME", "", "SECTION_SYMBOL_STRING", "EMPTY_STRING", "AnnouncerPlus" })
    private static final class Companion
    {
    }
}
