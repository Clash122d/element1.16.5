// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow.StateFlow;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow.MutableStateFlow;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u0000*\f\b\u0000\u0010\u0001*\u0006\u0012\u0002\b\u00030\u00022\u00060\u0003j\u0002`\u0004B\u0005¢\u0006\u0002\u0010\u0005J\r\u0010\u0018\u001a\u00028\u0000H\u0004¢\u0006\u0002\u0010\u0019J\r\u0010\u001a\u001a\u00028\u0000H$¢\u0006\u0002\u0010\u0019J\u001d\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u000e2\u0006\u0010\u001c\u001a\u00020\bH$¢\u0006\u0002\u0010\u001dJ\u001d\u0010\u001e\u001a\u00020\u001f2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u001f0!H\u0084\bJ\u0015\u0010\"\u001a\u00020\u001f2\u0006\u0010#\u001a\u00028\u0000H\u0004¢\u0006\u0002\u0010$R\u0016\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b@BX\u0084\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R:\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u000e2\u0010\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u000e@BX\u0084\u000e¢\u0006\u0010\n\u0002\u0010\u0013\u0012\u0004\b\u0010\u0010\u0005\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u00158F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006%" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/AbstractSharedFlow;", "S", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/AbstractSharedFlowSlot;", "", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/SynchronizedObject;", "()V", "_subscriptionCount", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/MutableStateFlow;", "", "<set-?>", "nCollectors", "getNCollectors", "()I", "nextIndex", "", "slots", "getSlots$annotations", "getSlots", "()[Lkotlinx/coroutines/flow/internal/AbstractSharedFlowSlot;", "[Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/AbstractSharedFlowSlot;", "subscriptionCount", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/StateFlow;", "getSubscriptionCount", "()Lkotlinx/coroutines/flow/StateFlow;", "allocateSlot", "()Lkotlinx/coroutines/flow/internal/AbstractSharedFlowSlot;", "createSlot", "createSlotArray", "size", "(I)[Lkotlinx/coroutines/flow/internal/AbstractSharedFlowSlot;", "forEachSlotLocked", "", "block", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "freeSlot", "slot", "(Lkotlinx/coroutines/flow/internal/AbstractSharedFlowSlot;)V", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public abstract class AbstractSharedFlow<S extends AbstractSharedFlowSlot<?>>
{
    @Nullable
    private S[] slots;
    private int nCollectors;
    private int nextIndex;
    private MutableStateFlow<Integer> _subscriptionCount;
    
    @Nullable
    protected final S[] getSlots() {
        return this.slots;
    }
    
    protected final int getNCollectors() {
        return this.nCollectors;
    }
    
    @NotNull
    public final StateFlow<Integer> getSubscriptionCount() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_1        /* lock$iv */
        //     2: iconst_0       
        //     3: istore_2        /* $i$f$synchronized */
        //     4: iconst_0       
        //     5: istore_3       
        //     6: iconst_0       
        //     7: istore          4
        //     9: aload_1         /* lock$iv */
        //    10: monitorenter   
        //    11: nop            
        //    12: iconst_0       
        //    13: istore          $i$a$-synchronized-AbstractSharedFlow$subscriptionCount$1
        //    15: aload_0         /* this */
        //    16: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/AbstractSharedFlow._subscriptionCount:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/MutableStateFlow;
        //    19: dup            
        //    20: ifnull          26
        //    23: goto            61
        //    26: pop            
        //    27: aload_0         /* this */
        //    28: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/AbstractSharedFlow.nCollectors:I
        //    31: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //    34: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/StateFlowKt.MutableStateFlow:(Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/MutableStateFlow;
        //    37: astore          6
        //    39: iconst_0       
        //    40: istore          7
        //    42: iconst_0       
        //    43: istore          8
        //    45: aload           6
        //    47: astore          it
        //    49: iconst_0       
        //    50: istore          $i$a$-also-AbstractSharedFlow$subscriptionCount$1$1
        //    52: aload_0         /* this */
        //    53: aload           it
        //    55: putfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/AbstractSharedFlow._subscriptionCount:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/MutableStateFlow;
        //    58: nop            
        //    59: aload           6
        //    61: astore          4
        //    63: aload_1         /* lock$iv */
        //    64: monitorexit    
        //    65: aload           4
        //    67: goto            77
        //    70: astore          4
        //    72: aload_1         /* lock$iv */
        //    73: monitorexit    
        //    74: aload           4
        //    76: athrow         
        //    77: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/StateFlow;
        //    80: areturn        
        //    Signature:
        //  ()Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/StateFlow<Ljava/lang/Integer;>;
        //    StackMapTable: 00 04 FF 00 1A 00 06 07 00 02 07 00 02 01 01 01 01 00 01 07 00 46 62 07 00 46 FF 00 08 00 04 07 00 02 07 00 02 01 01 00 01 07 00 54 FF 00 06 00 06 07 00 02 07 00 02 01 01 07 00 46 01 00 01 07 00 46
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  11     63     70     77     Any
        //  70     72     70     77     Any
        // 
        // The error that occurred was:
        // 
        // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
        //     at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
        //     at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
        //     at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
        //     at java.base/java.util.Objects.checkIndex(Objects.java:385)
        //     at java.base/java.util.ArrayList.remove(ArrayList.java:551)
        //     at com.strobel.assembler.ir.StackMappingVisitor.pop(StackMappingVisitor.java:267)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.execute(StackMappingVisitor.java:599)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visit(StackMappingVisitor.java:398)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2086)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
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
    protected abstract S createSlot();
    
    @NotNull
    protected abstract S[] createSlotArray(final int p0);
    
    @NotNull
    protected final S allocateSlot() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/MutableStateFlow;
        //     4: astore_1        /* subscriptionCount */
        //     5: aload_0         /* this */
        //     6: astore_3        /* lock$iv */
        //     7: iconst_0       
        //     8: istore          $i$f$synchronized
        //    10: iconst_0       
        //    11: istore          5
        //    13: iconst_0       
        //    14: istore          6
        //    16: aload_3         /* lock$iv */
        //    17: monitorenter   
        //    18: nop            
        //    19: iconst_0       
        //    20: istore          $i$a$-synchronized-AbstractSharedFlow$allocateSlot$slot$1
        //    22: aload_0         /* this */
        //    23: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/AbstractSharedFlow.slots:[Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/AbstractSharedFlowSlot;
        //    26: astore          curSlots
        //    28: aload           curSlots
        //    30: ifnonnull       64
        //    33: aload_0         /* this */
        //    34: iconst_2       
        //    35: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/AbstractSharedFlow.createSlotArray:(I)[Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/AbstractSharedFlowSlot;
        //    38: astore          9
        //    40: iconst_0       
        //    41: istore          10
        //    43: iconst_0       
        //    44: istore          11
        //    46: aload           9
        //    48: astore          it
        //    50: iconst_0       
        //    51: istore          $i$a$-also-AbstractSharedFlow$allocateSlot$slot$1$slots$1
        //    53: aload_0         /* this */
        //    54: aload           it
        //    56: putfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/AbstractSharedFlow.slots:[Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/AbstractSharedFlowSlot;
        //    59: aload           9
        //    61: goto            135
        //    64: aload_0         /* this */
        //    65: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/AbstractSharedFlow.nCollectors:I
        //    68: aload           curSlots
        //    70: arraylength    
        //    71: if_icmplt       133
        //    74: aload           curSlots
        //    76: astore          9
        //    78: iconst_2       
        //    79: aload           curSlots
        //    81: arraylength    
        //    82: imul           
        //    83: istore          10
        //    85: iconst_0       
        //    86: istore          11
        //    88: aload           9
        //    90: iload           10
        //    92: invokestatic    java/util/Arrays.copyOf:([Ljava/lang/Object;I)[Ljava/lang/Object;
        //    95: dup            
        //    96: ldc             "java.util.Arrays.copyOf(this, newSize)"
        //    98: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   101: astore          9
        //   103: iconst_0       
        //   104: istore          10
        //   106: iconst_0       
        //   107: istore          11
        //   109: aload           9
        //   111: checkcast       [Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/AbstractSharedFlowSlot;
        //   114: astore          it
        //   116: iconst_0       
        //   117: istore          $i$a$-also-AbstractSharedFlow$allocateSlot$slot$1$slots$2
        //   119: aload_0         /* this */
        //   120: aload           it
        //   122: putfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/AbstractSharedFlow.slots:[Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/AbstractSharedFlowSlot;
        //   125: aload           9
        //   127: checkcast       [Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/AbstractSharedFlowSlot;
        //   130: goto            135
        //   133: aload           curSlots
        //   135: astore          slots
        //   137: aload_0         /* this */
        //   138: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/AbstractSharedFlow.nextIndex:I
        //   141: istore          index
        //   143: aconst_null    
        //   144: astore          slot
        //   146: nop            
        //   147: aload           slots
        //   149: iload           index
        //   151: aaload         
        //   152: dup            
        //   153: ifnull          159
        //   156: goto            188
        //   159: pop            
        //   160: aload_0         /* this */
        //   161: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/AbstractSharedFlow.createSlot:()Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/AbstractSharedFlowSlot;
        //   164: astore          10
        //   166: iconst_0       
        //   167: istore          11
        //   169: iconst_0       
        //   170: istore          12
        //   172: aload           10
        //   174: astore          it
        //   176: iconst_0       
        //   177: istore          $i$a$-also-AbstractSharedFlow$allocateSlot$slot$1$1
        //   179: aload           slots
        //   181: iload           index
        //   183: aload           it
        //   185: aastore        
        //   186: aload           10
        //   188: astore          slot
        //   190: iload           index
        //   192: dup            
        //   193: istore          10
        //   195: iconst_1       
        //   196: iadd           
        //   197: istore          index
        //   199: iload           index
        //   201: aload           slots
        //   203: arraylength    
        //   204: if_icmplt       210
        //   207: iconst_0       
        //   208: istore          index
        //   210: aload           slot
        //   212: dup            
        //   213: ifnonnull       226
        //   216: new             Ljava/lang/NullPointerException;
        //   219: dup            
        //   220: ldc             "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>"
        //   222: invokespecial   java/lang/NullPointerException.<init>:(Ljava/lang/String;)V
        //   225: athrow         
        //   226: aload_0         /* this */
        //   227: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/AbstractSharedFlowSlot.allocateLocked:(Ljava/lang/Object;)Z
        //   230: ifeq            236
        //   233: goto            239
        //   236: goto            146
        //   239: aload_0         /* this */
        //   240: iload           index
        //   242: putfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/AbstractSharedFlow.nextIndex:I
        //   245: aload_0         /* this */
        //   246: dup            
        //   247: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/AbstractSharedFlow.nCollectors:I
        //   250: dup            
        //   251: istore          10
        //   253: iconst_1       
        //   254: iadd           
        //   255: putfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/AbstractSharedFlow.nCollectors:I
        //   258: aload_0         /* this */
        //   259: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/AbstractSharedFlow._subscriptionCount:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/MutableStateFlow;
        //   262: astore_1        /* subscriptionCount */
        //   263: aload           slot
        //   265: nop            
        //   266: astore          6
        //   268: aload_3         /* lock$iv */
        //   269: monitorexit    
        //   270: aload           6
        //   272: goto            282
        //   275: astore          6
        //   277: aload_3         /* lock$iv */
        //   278: monitorexit    
        //   279: aload           6
        //   281: athrow         
        //   282: nop            
        //   283: astore_2        /* slot */
        //   284: aload_1         /* subscriptionCount */
        //   285: dup            
        //   286: ifnull          296
        //   289: iconst_1       
        //   290: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/StateFlowKt.increment:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/MutableStateFlow;I)V
        //   293: goto            297
        //   296: pop            
        //   297: aload_2         /* slot */
        //   298: areturn        
        //    Signature:
        //  ()TS;
        //    StackMapTable: 00 0E FF 00 40 00 09 07 00 02 07 00 46 00 07 00 02 01 01 01 01 07 00 63 00 00 FB 00 44 41 07 00 63 FF 00 0A 00 0F 07 00 02 07 00 46 00 07 00 02 01 01 01 01 01 07 00 75 00 00 00 00 07 00 63 00 00 4C 07 00 75 5C 07 00 75 FF 00 15 00 0F 07 00 02 07 00 46 00 07 00 02 01 01 01 01 01 07 00 75 01 00 00 00 07 00 63 00 00 4F 07 00 75 09 02 FF 00 23 00 06 07 00 02 07 00 46 00 07 00 02 01 01 00 01 07 00 54 FF 00 06 00 0F 07 00 02 07 00 46 00 07 00 02 01 01 07 00 75 01 01 07 00 75 01 00 00 00 07 00 63 00 01 07 00 75 FF 00 0D 00 0F 07 00 02 07 00 46 07 00 75 07 00 02 01 01 07 00 75 01 01 07 00 75 01 00 00 00 07 00 63 00 01 07 00 46 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  18     268    275    282    Any
        //  275    277    275    282    Any
        // 
        // The error that occurred was:
        // 
        // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
        //     at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
        //     at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
        //     at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
        //     at java.base/java.util.Objects.checkIndex(Objects.java:385)
        //     at java.base/java.util.ArrayList.remove(ArrayList.java:551)
        //     at com.strobel.assembler.ir.StackMappingVisitor.pop(StackMappingVisitor.java:267)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visit(StackMappingVisitor.java:414)
        //     at com.strobel.assembler.ir.Instruction.accept(Instruction.java:484)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visit(StackMappingVisitor.java:403)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2086)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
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
    
    protected final void freeSlot(@NotNull final S slot) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/MutableStateFlow;
        //     4: astore_2        /* subscriptionCount */
        //     5: aload_0         /* this */
        //     6: astore          lock$iv
        //     8: iconst_0       
        //     9: istore          $i$f$synchronized
        //    11: iconst_0       
        //    12: istore          6
        //    14: iconst_0       
        //    15: istore          7
        //    17: aload           lock$iv
        //    19: monitorenter   
        //    20: nop            
        //    21: iconst_0       
        //    22: istore          $i$a$-synchronized-AbstractSharedFlow$freeSlot$resumes$1
        //    24: aload_0         /* this */
        //    25: dup            
        //    26: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/AbstractSharedFlow.nCollectors:I
        //    29: dup            
        //    30: istore          9
        //    32: iconst_m1      
        //    33: iadd           
        //    34: putfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/AbstractSharedFlow.nCollectors:I
        //    37: aload_0         /* this */
        //    38: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/AbstractSharedFlow._subscriptionCount:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/MutableStateFlow;
        //    41: astore_2        /* subscriptionCount */
        //    42: aload_0         /* this */
        //    43: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/AbstractSharedFlow.nCollectors:I
        //    46: ifne            54
        //    49: aload_0         /* this */
        //    50: iconst_0       
        //    51: putfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/AbstractSharedFlow.nextIndex:I
        //    54: aload_1         /* slot */
        //    55: dup            
        //    56: ifnonnull       69
        //    59: new             Ljava/lang/NullPointerException;
        //    62: dup            
        //    63: ldc             "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>"
        //    65: invokespecial   java/lang/NullPointerException.<init>:(Ljava/lang/String;)V
        //    68: athrow         
        //    69: aload_0         /* this */
        //    70: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/AbstractSharedFlowSlot.freeLocked:(Ljava/lang/Object;)[Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;
        //    73: astore          7
        //    75: aload           lock$iv
        //    77: monitorexit    
        //    78: aload           7
        //    80: goto            91
        //    83: astore          7
        //    85: aload           lock$iv
        //    87: monitorexit    
        //    88: aload           7
        //    90: athrow         
        //    91: nop            
        //    92: astore_3        /* resumes */
        //    93: aload_3         /* resumes */
        //    94: astore          6
        //    96: aload           6
        //    98: arraylength    
        //    99: istore          7
        //   101: iconst_0       
        //   102: istore          5
        //   104: iload           5
        //   106: iload           7
        //   108: if_icmpge       164
        //   111: aload           6
        //   113: iload           5
        //   115: aaload         
        //   116: astore          cont
        //   118: aload           cont
        //   120: dup            
        //   121: ifnull          157
        //   124: astore          8
        //   126: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/Unit.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/Unit;
        //   129: astore          9
        //   131: iconst_0       
        //   132: istore          10
        //   134: aload           8
        //   136: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/Result.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/Result$Companion;
        //   139: astore          11
        //   141: iconst_0       
        //   142: istore          12
        //   144: aload           9
        //   146: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //   149: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
        //   154: goto            158
        //   157: pop            
        //   158: iinc            5, 1
        //   161: goto            104
        //   164: aload_2         /* subscriptionCount */
        //   165: dup            
        //   166: ifnull          176
        //   169: iconst_m1      
        //   170: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/StateFlowKt.increment:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/MutableStateFlow;I)V
        //   173: goto            177
        //   176: pop            
        //   177: return         
        //    Signature:
        //  (TS;)V
        //    StackMapTable: 00 0A FF 00 36 00 0A 07 00 02 07 00 75 07 00 46 00 07 00 02 01 01 01 01 01 00 00 4E 07 00 75 FF 00 0D 00 07 07 00 02 07 00 75 07 00 46 00 07 00 02 01 01 00 01 07 00 54 FF 00 07 00 0A 07 00 02 07 00 75 07 00 46 00 07 00 02 01 01 07 00 95 01 01 00 01 07 00 95 FF 00 0C 00 08 07 00 02 07 00 75 07 00 46 07 00 95 07 00 05 01 07 00 95 01 00 00 FF 00 34 00 08 07 00 02 07 00 75 07 00 46 07 00 95 07 00 A7 01 07 00 95 01 00 01 07 00 A7 00 FF 00 05 00 08 07 00 02 07 00 75 07 00 46 07 00 95 07 00 05 01 07 00 95 01 00 00 4B 07 00 46 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  20     75     83     91     Any
        //  83     85     83     91     Any
        // 
        // The error that occurred was:
        // 
        // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
        //     at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
        //     at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
        //     at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
        //     at java.base/java.util.Objects.checkIndex(Objects.java:385)
        //     at java.base/java.util.ArrayList.remove(ArrayList.java:551)
        //     at com.strobel.assembler.ir.StackMappingVisitor.pop(StackMappingVisitor.java:267)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visit(StackMappingVisitor.java:414)
        //     at com.strobel.assembler.ir.Instruction.accept(Instruction.java:484)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visit(StackMappingVisitor.java:403)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2086)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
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
    
    protected final void forEachSlotLocked(@NotNull final Function1<? super S, Unit> block) {
        final int $i$f$forEachSlotLocked = 0;
        if (access$getNCollectors$p(this) == 0) {
            return;
        }
        final AbstractSharedFlowSlot[] access$getSlots$p = access$getSlots$p(this);
        if (access$getSlots$p != null) {
            final Object[] $this$forEach$iv = access$getSlots$p;
            final int $i$f$forEach = 0;
            for (final AbstractSharedFlowSlot slot : $this$forEach$iv) {
                final Object element$iv = slot;
                final int n = 0;
                if (slot != null) {
                    block.invoke((Object)slot);
                }
            }
        }
    }
    
    public static final /* synthetic */ int access$getNCollectors$p(final AbstractSharedFlow $this) {
        return $this.nCollectors;
    }
    
    public static final /* synthetic */ AbstractSharedFlowSlot[] access$getSlots$p(final AbstractSharedFlow $this) {
        return $this.slots;
    }
}
