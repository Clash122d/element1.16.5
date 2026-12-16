// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.uuid;

import java.nio.ByteOrder;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import kotlin.SinceKotlin;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 5, xi = 49, d1 = { "\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\u001a\b\u0010\u0000\u001a\u00020\u0001H\u0001\u001a\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0001H\u0001\u001a\r\u0010\u0005\u001a\u00020\u0001*\u00020\u0006H\u0087\b\u001a\r\u0010\u0007\u001a\u00020\u0006*\u00020\u0001H\u0087\b\u001a\f\u0010\b\u001a\u00020\u0001*\u00020\tH\u0007\u001a\u0014\u0010\b\u001a\u00020\u0001*\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007\u001a\u0014\u0010\f\u001a\u00020\t*\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0001H\u0007\u001a\u001c\u0010\f\u001a\u00020\t*\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u0001H\u0007\u001a\r\u0010\r\u001a\u00020\u000e*\u00020\u000eH\u0080\b¨\u0006\u000f" }, d2 = { "secureRandomUuid", "Lkotlin/uuid/Uuid;", "serializedUuid", "", "uuid", "toKotlinUuid", "Ljava/util/UUID;", "toJavaUuid", "getUuid", "Ljava/nio/ByteBuffer;", "index", "", "putUuid", "reverseBytes", "", "kotlin-stdlib" }, xs = "kotlin/uuid/UuidKt")
@SourceDebugExtension({ "SMAP\nUuidJVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UuidJVM.kt\nkotlin/uuid/UuidKt__UuidJVMKt\n*L\n1#1,257:1\n257#1:258\n257#1:259\n257#1:260\n257#1:261\n257#1:262\n257#1:263\n257#1:264\n257#1:265\n*S KotlinDebug\n*F\n+ 1 UuidJVM.kt\nkotlin/uuid/UuidKt__UuidJVMKt\n*L\n119#1:258\n120#1:259\n164#1:260\n165#1:261\n204#1:262\n205#1:263\n251#1:264\n252#1:265\n*E\n" })
class UuidKt__UuidJVMKt
{
    @ExperimentalUuidApi
    @NotNull
    public static final Uuid secureRandomUuid() {
        final byte[] randomBytes = new byte[16];
        SecureRandomHolder.INSTANCE.getInstance().nextBytes(randomBytes);
        return UuidKt__UuidKt.uuidFromRandomBytes(randomBytes);
    }
    
    @ExperimentalUuidApi
    @NotNull
    public static final Object serializedUuid(@NotNull final Uuid uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return new UuidSerialized(uuid.getMostSignificantBits(), uuid.getLeastSignificantBits());
    }
    
    @SinceKotlin(version = "2.0")
    @ExperimentalUuidApi
    @NotNull
    public static final Uuid toKotlinUuid(@NotNull final UUID $this$toKotlinUuid) {
        Intrinsics.checkNotNullParameter($this$toKotlinUuid, "<this>");
        final int $i$f$toKotlinUuid = 0;
        return Uuid.Companion.fromLongs($this$toKotlinUuid.getMostSignificantBits(), $this$toKotlinUuid.getLeastSignificantBits());
    }
    
    @SinceKotlin(version = "2.0")
    @ExperimentalUuidApi
    @NotNull
    public static final UUID toJavaUuid(@NotNull final Uuid $this$toJavaUuid) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: iconst_0       
        //     7: istore_1        /* $i$f$toJavaUuid */
        //     8: aload_0         /* $this$toJavaUuid */
        //     9: astore_2       
        //    10: aload_2        
        //    11: invokevirtual   kotlin/uuid/Uuid.getMostSignificantBits:()J
        //    14: aload_2        
        //    15: invokevirtual   kotlin/uuid/Uuid.getLeastSignificantBits:()J
        //    18: lstore_3       
        //    19: lstore          mostSignificantBits
        //    21: iconst_0       
        //    22: istore          $i$a$-toLongs-UuidKt__UuidJVMKt$toJavaUuid$1
        //    24: new             Ljava/util/UUID;
        //    27: dup            
        //    28: lload           mostSignificantBits
        //    30: lload_3         /* leastSignificantBits */
        //    31: invokespecial   java/util/UUID.<init>:(JJ)V
        //    34: nop            
        //    35: areturn        
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @SinceKotlin(version = "2.0")
    @ExperimentalUuidApi
    @NotNull
    public static final Uuid getUuid(@NotNull final ByteBuffer $this$getUuid) {
        Intrinsics.checkNotNullParameter($this$getUuid, "<this>");
        if ($this$getUuid.position() + 15 >= $this$getUuid.limit()) {
            throw new BufferUnderflowException();
        }
        long msb = $this$getUuid.getLong();
        long lsb = $this$getUuid.getLong();
        if (Intrinsics.areEqual($this$getUuid.order(), ByteOrder.LITTLE_ENDIAN)) {
            long $this$reverseBytes$iv = msb;
            int $i$f$reverseBytes = 0;
            msb = Long.reverseBytes($this$reverseBytes$iv);
            $this$reverseBytes$iv = lsb;
            $i$f$reverseBytes = 0;
            lsb = Long.reverseBytes($this$reverseBytes$iv);
        }
        return Uuid.Companion.fromLongs(msb, lsb);
    }
    
    @SinceKotlin(version = "2.0")
    @ExperimentalUuidApi
    @NotNull
    public static final Uuid getUuid(@NotNull final ByteBuffer $this$getUuid, final int index) {
        Intrinsics.checkNotNullParameter($this$getUuid, "<this>");
        if (index < 0) {
            throw new IndexOutOfBoundsException("Negative index: " + index);
        }
        if (index + 15 >= $this$getUuid.limit()) {
            throw new IndexOutOfBoundsException("Not enough bytes to read a uuid at index: " + index + ", with limit: " + $this$getUuid.limit() + ' ');
        }
        long msb = $this$getUuid.getLong(index);
        long lsb = $this$getUuid.getLong(index + 8);
        if (Intrinsics.areEqual($this$getUuid.order(), ByteOrder.LITTLE_ENDIAN)) {
            long $this$reverseBytes$iv = msb;
            int $i$f$reverseBytes = 0;
            msb = Long.reverseBytes($this$reverseBytes$iv);
            $this$reverseBytes$iv = lsb;
            $i$f$reverseBytes = 0;
            lsb = Long.reverseBytes($this$reverseBytes$iv);
        }
        return Uuid.Companion.fromLongs(msb, lsb);
    }
    
    @SinceKotlin(version = "2.0")
    @ExperimentalUuidApi
    @NotNull
    public static final ByteBuffer putUuid(@NotNull final ByteBuffer $this$putUuid, @NotNull final Uuid uuid) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* uuid */
        //     7: ldc             "uuid"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_1         /* uuid */
        //    13: astore_2       
        //    14: aload_2        
        //    15: invokevirtual   kotlin/uuid/Uuid.getMostSignificantBits:()J
        //    18: aload_2        
        //    19: invokevirtual   kotlin/uuid/Uuid.getLeastSignificantBits:()J
        //    22: lstore_3       
        //    23: lstore          msb
        //    25: iconst_0       
        //    26: istore          $i$a$-toLongs-UuidKt__UuidJVMKt$putUuid$1
        //    28: aload_0         /* $this$putUuid */
        //    29: invokevirtual   java/nio/ByteBuffer.position:()I
        //    32: bipush          15
        //    34: iadd           
        //    35: aload_0         /* $this$putUuid */
        //    36: invokevirtual   java/nio/ByteBuffer.limit:()I
        //    39: if_icmplt       50
        //    42: new             Ljava/nio/BufferOverflowException;
        //    45: dup            
        //    46: invokespecial   java/nio/BufferOverflowException.<init>:()V
        //    49: athrow         
        //    50: aload_0         /* $this$putUuid */
        //    51: invokevirtual   java/nio/ByteBuffer.order:()Ljava/nio/ByteOrder;
        //    54: getstatic       java/nio/ByteOrder.BIG_ENDIAN:Ljava/nio/ByteOrder;
        //    57: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //    60: ifeq            78
        //    63: aload_0         /* $this$putUuid */
        //    64: lload           msb
        //    66: invokevirtual   java/nio/ByteBuffer.putLong:(J)Ljava/nio/ByteBuffer;
        //    69: pop            
        //    70: aload_0         /* $this$putUuid */
        //    71: lload_3         /* lsb */
        //    72: invokevirtual   java/nio/ByteBuffer.putLong:(J)Ljava/nio/ByteBuffer;
        //    75: goto            110
        //    78: aload_0         /* $this$putUuid */
        //    79: lload           msb
        //    81: lstore          $this$reverseBytes$iv
        //    83: iconst_0       
        //    84: istore          $i$f$reverseBytes
        //    86: lload           $this$reverseBytes$iv
        //    88: invokestatic    java/lang/Long.reverseBytes:(J)J
        //    91: invokevirtual   java/nio/ByteBuffer.putLong:(J)Ljava/nio/ByteBuffer;
        //    94: pop            
        //    95: aload_0         /* $this$putUuid */
        //    96: lload_3         /* lsb */
        //    97: lstore          $this$reverseBytes$iv
        //    99: iconst_0       
        //   100: istore          $i$f$reverseBytes
        //   102: lload           $this$reverseBytes$iv
        //   104: invokestatic    java/lang/Long.reverseBytes:(J)J
        //   107: invokevirtual   java/nio/ByteBuffer.putLong:(J)Ljava/nio/ByteBuffer;
        //   110: nop            
        //   111: nop            
        //   112: dup            
        //   113: ldc             "toLongs(...)"
        //   115: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   118: areturn        
        //    StackMapTable: 00 03 FF 00 32 00 06 07 00 77 07 00 28 07 00 28 04 04 01 00 00 1B 5F 07 00 77
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @SinceKotlin(version = "2.0")
    @ExperimentalUuidApi
    @NotNull
    public static final ByteBuffer putUuid(@NotNull final ByteBuffer $this$putUuid, final int index, @NotNull final Uuid uuid) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* uuid */
        //     7: ldc             "uuid"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_2         /* uuid */
        //    13: astore_3       
        //    14: aload_3        
        //    15: invokevirtual   kotlin/uuid/Uuid.getMostSignificantBits:()J
        //    18: aload_3        
        //    19: invokevirtual   kotlin/uuid/Uuid.getLeastSignificantBits:()J
        //    22: lstore          4
        //    24: lstore          msb
        //    26: iconst_0       
        //    27: istore          $i$a$-toLongs-UuidKt__UuidJVMKt$putUuid$2
        //    29: iload_1         /* index */
        //    30: ifge            60
        //    33: new             Ljava/lang/IndexOutOfBoundsException;
        //    36: dup            
        //    37: new             Ljava/lang/StringBuilder;
        //    40: dup            
        //    41: invokespecial   java/lang/StringBuilder.<init>:()V
        //    44: ldc             "Negative index: "
        //    46: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    49: iload_1         /* index */
        //    50: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //    53: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    56: invokespecial   java/lang/IndexOutOfBoundsException.<init>:(Ljava/lang/String;)V
        //    59: athrow         
        //    60: iload_1         /* index */
        //    61: bipush          15
        //    63: iadd           
        //    64: aload_0         /* $this$putUuid */
        //    65: invokevirtual   java/nio/ByteBuffer.limit:()I
        //    68: if_icmplt       115
        //    71: new             Ljava/lang/IndexOutOfBoundsException;
        //    74: dup            
        //    75: new             Ljava/lang/StringBuilder;
        //    78: dup            
        //    79: invokespecial   java/lang/StringBuilder.<init>:()V
        //    82: ldc             "Not enough capacity to write a uuid at index: "
        //    84: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    87: iload_1         /* index */
        //    88: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //    91: ldc             ", with limit: "
        //    93: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    96: aload_0         /* $this$putUuid */
        //    97: invokevirtual   java/nio/ByteBuffer.limit:()I
        //   100: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   103: bipush          32
        //   105: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   108: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   111: invokespecial   java/lang/IndexOutOfBoundsException.<init>:(Ljava/lang/String;)V
        //   114: athrow         
        //   115: aload_0         /* $this$putUuid */
        //   116: invokevirtual   java/nio/ByteBuffer.order:()Ljava/nio/ByteOrder;
        //   119: getstatic       java/nio/ByteOrder.BIG_ENDIAN:Ljava/nio/ByteOrder;
        //   122: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   125: ifeq            149
        //   128: aload_0         /* $this$putUuid */
        //   129: iload_1         /* index */
        //   130: lload           msb
        //   132: invokevirtual   java/nio/ByteBuffer.putLong:(IJ)Ljava/nio/ByteBuffer;
        //   135: pop            
        //   136: aload_0         /* $this$putUuid */
        //   137: iload_1         /* index */
        //   138: bipush          8
        //   140: iadd           
        //   141: lload           lsb
        //   143: invokevirtual   java/nio/ByteBuffer.putLong:(IJ)Ljava/nio/ByteBuffer;
        //   146: goto            187
        //   149: aload_0         /* $this$putUuid */
        //   150: iload_1         /* index */
        //   151: lload           msb
        //   153: lstore          $this$reverseBytes$iv
        //   155: iconst_0       
        //   156: istore          $i$f$reverseBytes
        //   158: lload           $this$reverseBytes$iv
        //   160: invokestatic    java/lang/Long.reverseBytes:(J)J
        //   163: invokevirtual   java/nio/ByteBuffer.putLong:(IJ)Ljava/nio/ByteBuffer;
        //   166: pop            
        //   167: aload_0         /* $this$putUuid */
        //   168: iload_1         /* index */
        //   169: bipush          8
        //   171: iadd           
        //   172: lload           lsb
        //   174: lstore          $this$reverseBytes$iv
        //   176: iconst_0       
        //   177: istore          $i$f$reverseBytes
        //   179: lload           $this$reverseBytes$iv
        //   181: invokestatic    java/lang/Long.reverseBytes:(J)J
        //   184: invokevirtual   java/nio/ByteBuffer.putLong:(IJ)Ljava/nio/ByteBuffer;
        //   187: nop            
        //   188: nop            
        //   189: dup            
        //   190: ldc             "toLongs(...)"
        //   192: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   195: areturn        
        //    StackMapTable: 00 04 FF 00 3C 00 07 07 00 77 01 07 00 28 07 00 28 04 04 01 00 00 36 21 65 07 00 77
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public static final long reverseBytes(final long $this$reverseBytes) {
        final int $i$f$reverseBytes = 0;
        return Long.reverseBytes($this$reverseBytes);
    }
    
    public UuidKt__UuidJVMKt() {
    }
}
