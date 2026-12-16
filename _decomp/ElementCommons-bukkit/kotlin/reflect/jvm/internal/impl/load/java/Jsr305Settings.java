// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.Lazy;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import java.util.Map;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nJsr305Settings.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Jsr305Settings.kt\norg/jetbrains/kotlin/load/java/Jsr305Settings\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,26:1\n1#2:27\n216#3,2:28\n37#4:30\n36#4,3:31\n*S KotlinDebug\n*F\n+ 1 Jsr305Settings.kt\norg/jetbrains/kotlin/load/java/Jsr305Settings\n*L\n19#1:28,2\n20#1:30\n20#1:31,3\n*E\n" })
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
        //     3: astore_1       
        //     4: aload_1        
        //     5: astore_2        /* $this$description_delegate_u24lambda_u243_u24lambda_u242 */
        //     6: iconst_0       
        //     7: istore_3        /* $i$a$-buildList-Jsr305Settings$description$2$1 */
        //     8: aload_2         /* $this$description_delegate_u24lambda_u243_u24lambda_u242 */
        //     9: aload_0         /* this$0 */
        //    10: getfield        kotlin/reflect/jvm/internal/impl/load/java/Jsr305Settings.globalLevel:Lkotlin/reflect/jvm/internal/impl/load/java/ReportLevel;
        //    13: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/ReportLevel.getDescription:()Ljava/lang/String;
        //    16: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //    21: pop            
        //    22: aload_0         /* this$0 */
        //    23: getfield        kotlin/reflect/jvm/internal/impl/load/java/Jsr305Settings.migrationLevel:Lkotlin/reflect/jvm/internal/impl/load/java/ReportLevel;
        //    26: dup            
        //    27: ifnull          68
        //    30: astore          it
        //    32: iconst_0       
        //    33: istore          $i$a$-let-Jsr305Settings$description$2$1$1
        //    35: aload_2         /* $this$description_delegate_u24lambda_u243_u24lambda_u242 */
        //    36: new             Ljava/lang/StringBuilder;
        //    39: dup            
        //    40: invokespecial   java/lang/StringBuilder.<init>:()V
        //    43: ldc             "under-migration:"
        //    45: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    48: aload           it
        //    50: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/ReportLevel.getDescription:()Ljava/lang/String;
        //    53: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    56: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    59: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //    64: pop            
        //    65: goto            70
        //    68: pop            
        //    69: nop            
        //    70: aload_0         /* this$0 */
        //    71: getfield        kotlin/reflect/jvm/internal/impl/load/java/Jsr305Settings.userDefinedLevelForSpecificAnnotation:Ljava/util/Map;
        //    74: astore          $this$forEach$iv
        //    76: iconst_0       
        //    77: istore          $i$f$forEach
        //    79: aload           $this$forEach$iv
        //    81: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //    86: invokeinterface java/util/Set.iterator:()Ljava/util/Iterator;
        //    91: astore          4
        //    93: aload           4
        //    95: invokeinterface java/util/Iterator.hasNext:()Z
        //   100: ifeq            179
        //   103: aload           4
        //   105: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   110: checkcast       Ljava/util/Map$Entry;
        //   113: astore          element$iv
        //   115: aload           element$iv
        //   117: astore          it
        //   119: iconst_0       
        //   120: istore          $i$a$-forEach-Jsr305Settings$description$2$1$2
        //   122: aload_2         /* $this$description_delegate_u24lambda_u243_u24lambda_u242 */
        //   123: new             Ljava/lang/StringBuilder;
        //   126: dup            
        //   127: invokespecial   java/lang/StringBuilder.<init>:()V
        //   130: bipush          64
        //   132: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   135: aload           it
        //   137: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   142: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   145: bipush          58
        //   147: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   150: aload           it
        //   152: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   157: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/ReportLevel;
        //   160: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/ReportLevel.getDescription:()Ljava/lang/String;
        //   163: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   166: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   169: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   174: pop            
        //   175: nop            
        //   176: goto            93
        //   179: nop            
        //   180: nop            
        //   181: aload_1        
        //   182: invokestatic    kotlin/collections/CollectionsKt.build:(Ljava/util/List;)Ljava/util/List;
        //   185: checkcast       Ljava/util/Collection;
        //   188: astore_1       
        //   189: nop            
        //   190: iconst_0       
        //   191: istore_2        /* $i$f$toTypedArray */
        //   192: aload_1         /* $this$toTypedArray$iv */
        //   193: astore_3        /* thisCollection$iv */
        //   194: aload_3         /* thisCollection$iv */
        //   195: iconst_0       
        //   196: anewarray       Ljava/lang/String;
        //   199: invokeinterface java/util/Collection.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //   204: checkcast       [Ljava/lang/String;
        //   207: areturn        
        //    StackMapTable: 00 04 FF 00 44 00 03 07 00 02 07 00 88 07 00 88 00 01 07 00 3C 01 FF 00 16 00 05 00 07 00 88 07 00 88 00 07 00 99 00 00 F8 00 55
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
