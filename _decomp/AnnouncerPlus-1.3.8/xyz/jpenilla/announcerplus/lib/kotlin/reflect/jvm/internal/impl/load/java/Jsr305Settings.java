// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.Lazy;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import java.util.Map;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nJsr305Settings.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Jsr305Settings.kt\norg/jetbrains/kotlin/load/java/Jsr305Settings\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,26:1\n1#2:27\n216#3,2:28\n37#4,2:30\n*S KotlinDebug\n*F\n+ 1 Jsr305Settings.kt\norg/jetbrains/kotlin/load/java/Jsr305Settings\n*L\n19#1:28,2\n20#1:30,2\n*E\n" })
public final class Jsr305Settings
{
    @NotNull
    private final ReportLevel globalLevel;
    @Nullable
    private final ReportLevel migrationLevel;
    @NotNull
    private final Map<FqName, ReportLevel> userDefinedLevelForSpecificAnnotation;
    @NotNull
    private final Lazy description$delegate;
    private final boolean isDisabled;
    
    public Jsr305Settings(@NotNull final ReportLevel globalLevel, @Nullable final ReportLevel migrationLevel, @NotNull final Map<FqName, ? extends ReportLevel> userDefinedLevelForSpecificAnnotation) {
        Intrinsics.checkNotNullParameter(globalLevel, "globalLevel");
        Intrinsics.checkNotNullParameter(userDefinedLevelForSpecificAnnotation, "userDefinedLevelForSpecificAnnotation");
        this.globalLevel = globalLevel;
        this.migrationLevel = migrationLevel;
        this.userDefinedLevelForSpecificAnnotation = (Map<FqName, ReportLevel>)userDefinedLevelForSpecificAnnotation;
        this.description$delegate = LazyKt__LazyJVMKt.lazy((Function0<?>)new Jsr305Settings$$Lambda$0(this));
        this.isDisabled = (this.globalLevel == ReportLevel.IGNORE && this.migrationLevel == ReportLevel.IGNORE && this.userDefinedLevelForSpecificAnnotation.isEmpty());
    }
    
    @NotNull
    public final ReportLevel getGlobalLevel() {
        return this.globalLevel;
    }
    
    @Nullable
    public final ReportLevel getMigrationLevel() {
        return this.migrationLevel;
    }
    
    @NotNull
    public final Map<FqName, ReportLevel> getUserDefinedLevelForSpecificAnnotation() {
        return this.userDefinedLevelForSpecificAnnotation;
    }
    
    public final boolean isDisabled() {
        return this.isDisabled;
    }
    
    @NotNull
    @Override
    public String toString() {
        return "Jsr305Settings(globalLevel=" + this.globalLevel + ", migrationLevel=" + this.migrationLevel + ", userDefinedLevelForSpecificAnnotation=" + this.userDefinedLevelForSpecificAnnotation + ')';
    }
    
    @Override
    public int hashCode() {
        int result = this.globalLevel.hashCode();
        result = result * 31 + ((this.migrationLevel == null) ? 0 : this.migrationLevel.hashCode());
        result = result * 31 + this.userDefinedLevelForSpecificAnnotation.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Jsr305Settings)) {
            return false;
        }
        final Jsr305Settings jsr305Settings = (Jsr305Settings)other;
        return this.globalLevel == jsr305Settings.globalLevel && this.migrationLevel == jsr305Settings.migrationLevel && Intrinsics.areEqual(this.userDefinedLevelForSpecificAnnotation, jsr305Settings.userDefinedLevelForSpecificAnnotation);
    }
    
    private static final String[] description_delegate$lambda$3(final Jsr305Settings this$0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "this$0"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.createListBuilder:()Ljava/util/List;
        //     9: astore_1       
        //    10: aload_1        
        //    11: astore_2        /* $this$description_delegate_u24lambda_u243_u24lambda_u242 */
        //    12: iconst_0       
        //    13: istore_3        /* $i$a$-buildList-Jsr305Settings$description$2$1 */
        //    14: aload_2         /* $this$description_delegate_u24lambda_u243_u24lambda_u242 */
        //    15: aload_0         /* this$0 */
        //    16: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/Jsr305Settings.globalLevel:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/ReportLevel;
        //    19: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/ReportLevel.getDescription:()Ljava/lang/String;
        //    22: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //    27: pop            
        //    28: aload_0         /* this$0 */
        //    29: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/Jsr305Settings.migrationLevel:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/ReportLevel;
        //    32: dup            
        //    33: ifnull          74
        //    36: astore          it
        //    38: iconst_0       
        //    39: istore          $i$a$-let-Jsr305Settings$description$2$1$1
        //    41: aload_2         /* $this$description_delegate_u24lambda_u243_u24lambda_u242 */
        //    42: new             Ljava/lang/StringBuilder;
        //    45: dup            
        //    46: invokespecial   java/lang/StringBuilder.<init>:()V
        //    49: ldc             "under-migration:"
        //    51: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    54: aload           it
        //    56: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/ReportLevel.getDescription:()Ljava/lang/String;
        //    59: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    62: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    65: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //    70: pop            
        //    71: goto            76
        //    74: pop            
        //    75: nop            
        //    76: aload_0         /* this$0 */
        //    77: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/Jsr305Settings.userDefinedLevelForSpecificAnnotation:Ljava/util/Map;
        //    80: astore          $this$forEach$iv
        //    82: iconst_0       
        //    83: istore          $i$f$forEach
        //    85: aload           $this$forEach$iv
        //    87: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //    92: invokeinterface java/util/Set.iterator:()Ljava/util/Iterator;
        //    97: astore          4
        //    99: aload           4
        //   101: invokeinterface java/util/Iterator.hasNext:()Z
        //   106: ifeq            185
        //   109: aload           4
        //   111: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   116: checkcast       Ljava/util/Map$Entry;
        //   119: astore          element$iv
        //   121: aload           element$iv
        //   123: astore          it
        //   125: iconst_0       
        //   126: istore          $i$a$-forEach-Jsr305Settings$description$2$1$2
        //   128: aload_2         /* $this$description_delegate_u24lambda_u243_u24lambda_u242 */
        //   129: new             Ljava/lang/StringBuilder;
        //   132: dup            
        //   133: invokespecial   java/lang/StringBuilder.<init>:()V
        //   136: bipush          64
        //   138: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   141: aload           it
        //   143: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   148: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   151: bipush          58
        //   153: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   156: aload           it
        //   158: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   163: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/ReportLevel;
        //   166: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/ReportLevel.getDescription:()Ljava/lang/String;
        //   169: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   172: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   175: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   180: pop            
        //   181: nop            
        //   182: goto            99
        //   185: nop            
        //   186: nop            
        //   187: aload_1        
        //   188: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.build:(Ljava/util/List;)Ljava/util/List;
        //   191: checkcast       Ljava/util/Collection;
        //   194: astore_1       
        //   195: nop            
        //   196: iconst_0       
        //   197: istore_2        /* $i$f$toTypedArray */
        //   198: aload_1         /* $this$toTypedArray$iv */
        //   199: astore_3        /* thisCollection$iv */
        //   200: aload_3         /* thisCollection$iv */
        //   201: iconst_0       
        //   202: anewarray       Ljava/lang/String;
        //   205: invokeinterface java/util/Collection.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //   210: checkcast       [Ljava/lang/String;
        //   213: areturn        
        //    StackMapTable: 00 04 FF 00 4A 00 03 07 00 02 07 00 8A 07 00 8A 00 01 07 00 3C 01 FF 00 16 00 05 00 07 00 8A 07 00 8A 00 07 00 9B 00 00 F8 00 55
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
