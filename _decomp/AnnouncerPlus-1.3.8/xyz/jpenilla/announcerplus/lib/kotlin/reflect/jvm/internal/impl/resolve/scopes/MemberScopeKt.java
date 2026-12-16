// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nMemberScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MemberScope.kt\norg/jetbrains/kotlin/resolve/scopes/MemberScopeKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 addToStdlib.kt\norg/jetbrains/kotlin/utils/addToStdlib/AddToStdlibKt\n*L\n1#1,261:1\n230#2,2:262\n295#2,2:264\n774#2:271\n865#2,2:272\n206#3,5:266\n*S KotlinDebug\n*F\n+ 1 MemberScope.kt\norg/jetbrains/kotlin/resolve/scopes/MemberScopeKt\n*L\n71#1:262,2\n74#1:264,2\n87#1:271\n87#1:272,2\n77#1:266,5\n*E\n" })
public final class MemberScopeKt
{
    @Nullable
    public static final Set<Name> flatMapClassifierNamesOrNull(@NotNull final Iterable<? extends MemberScope> $this$flatMapClassifierNamesOrNull) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* $this$flatMapClassifierNamesOrNull */
        //     7: astore_1       
        //     8: new             Ljava/util/HashSet;
        //    11: dup            
        //    12: invokespecial   java/util/HashSet.<init>:()V
        //    15: checkcast       Ljava/util/Collection;
        //    18: astore_2       
        //    19: nop            
        //    20: iconst_0       
        //    21: istore_3        /* $i$f$flatMapToNullable */
        //    22: aload_1         /* $this$flatMapToNullable$iv */
        //    23: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    28: astore          4
        //    30: aload           4
        //    32: invokeinterface java/util/Iterator.hasNext:()Z
        //    37: ifeq            90
        //    40: aload           4
        //    42: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    47: astore          element$iv
        //    49: aload           element$iv
        //    51: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //    54: astore          p0
        //    56: iconst_0       
        //    57: istore          $i$a$-flatMapToNullable-MemberScopeKt$flatMapClassifierNamesOrNull$1
        //    59: aload           p0
        //    61: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope.getClassifierNames:()Ljava/util/Set;
        //    66: checkcast       Ljava/lang/Iterable;
        //    69: dup            
        //    70: ifnonnull       78
        //    73: pop            
        //    74: aconst_null    
        //    75: goto            91
        //    78: astore          list$iv
        //    80: aload_2         /* destination$iv */
        //    81: aload           list$iv
        //    83: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
        //    86: pop            
        //    87: goto            30
        //    90: aload_2         /* destination$iv */
        //    91: checkcast       Ljava/util/Set;
        //    94: areturn        
        //    Signature:
        //  (Ljava/lang/Iterable<+Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;>;)Ljava/util/Set<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;>;
        //    StackMapTable: 00 04 FF 00 1E 00 05 00 00 07 00 22 00 07 00 2A 00 00 6F 07 00 24 F9 00 0B FF 00 00 00 00 00 01 07 00 22
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
