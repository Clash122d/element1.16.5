// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.AbstractCoroutineContextElement;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\b\u0018\u0000 \u00182\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0018B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\t\u001a\u00020\u0005H\u00c6\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0002H\u0016J\b\u0010\u0016\u001a\u00020\u0002H\u0016J\u0010\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0014H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0019" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CoroutineId;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/ThreadContextElement;", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/AbstractCoroutineContextElement;", "id", "", "(J)V", "getId", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "restoreThreadContext", "", "context", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;", "oldState", "toString", "updateThreadContext", "Key", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class CoroutineId extends AbstractCoroutineContextElement implements ThreadContextElement<String>
{
    private final long id;
    public static final Key Key;
    
    @NotNull
    @Override
    public String toString() {
        return "CoroutineId(" + this.id + ')';
    }
    
    @NotNull
    @Override
    public String updateThreadContext(@NotNull final CoroutineContext context) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CoroutineName.Key:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CoroutineName$Key;
        //     4: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext$Key;
        //     7: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext.get:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext$Key;)Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext$Element;
        //    12: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CoroutineName;
        //    15: dup            
        //    16: ifnull          29
        //    19: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CoroutineName.getName:()Ljava/lang/String;
        //    22: dup            
        //    23: ifnull          29
        //    26: goto            32
        //    29: pop            
        //    30: ldc             "coroutine"
        //    32: astore_2        /* coroutineName */
        //    33: invokestatic    java/lang/Thread.currentThread:()Ljava/lang/Thread;
        //    36: astore_3        /* currentThread */
        //    37: aload_3         /* currentThread */
        //    38: invokevirtual   java/lang/Thread.getName:()Ljava/lang/String;
        //    41: astore          oldName
        //    43: aload           oldName
        //    45: checkcast       Ljava/lang/CharSequence;
        //    48: ldc             " @"
        //    50: iconst_0       
        //    51: iconst_0       
        //    52: bipush          6
        //    54: aconst_null    
        //    55: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/text/StringsKt.lastIndexOf$default:(Ljava/lang/CharSequence;Ljava/lang/String;IZILjava/lang/Object;)I
        //    58: istore          lastIndex
        //    60: iload           lastIndex
        //    62: ifge            72
        //    65: aload           oldName
        //    67: invokevirtual   java/lang/String.length:()I
        //    70: istore          lastIndex
        //    72: aload_3         /* currentThread */
        //    73: iload           lastIndex
        //    75: aload_2         /* coroutineName */
        //    76: invokevirtual   java/lang/String.length:()I
        //    79: iadd           
        //    80: bipush          10
        //    82: iadd           
        //    83: istore          6
        //    85: iconst_0       
        //    86: istore          7
        //    88: iconst_0       
        //    89: istore          8
        //    91: new             Ljava/lang/StringBuilder;
        //    94: dup            
        //    95: iload           6
        //    97: invokespecial   java/lang/StringBuilder.<init>:(I)V
        //   100: astore          8
        //   102: iconst_0       
        //   103: istore          9
        //   105: iconst_0       
        //   106: istore          10
        //   108: aload           8
        //   110: astore          11
        //   112: astore          17
        //   114: iconst_0       
        //   115: istore          $i$a$-buildString-CoroutineId$updateThreadContext$1
        //   117: aload           $this$buildString
        //   119: aload           oldName
        //   121: astore          13
        //   123: iconst_0       
        //   124: istore          14
        //   126: iload           lastIndex
        //   128: istore          15
        //   130: iconst_0       
        //   131: istore          16
        //   133: aload           13
        //   135: dup            
        //   136: ifnonnull       149
        //   139: new             Ljava/lang/NullPointerException;
        //   142: dup            
        //   143: ldc             "null cannot be cast to non-null type java.lang.String"
        //   145: invokespecial   java/lang/NullPointerException.<init>:(Ljava/lang/String;)V
        //   148: athrow         
        //   149: iload           14
        //   151: iload           15
        //   153: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   156: dup            
        //   157: ldc             "(this as java.lang.Strin\u2026ing(startIndex, endIndex)"
        //   159: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   162: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   165: pop            
        //   166: aload           $this$buildString
        //   168: ldc             " @"
        //   170: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   173: pop            
        //   174: aload           $this$buildString
        //   176: aload_2         /* coroutineName */
        //   177: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   180: pop            
        //   181: aload           $this$buildString
        //   183: bipush          35
        //   185: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   188: pop            
        //   189: aload           $this$buildString
        //   191: aload_0         /* this */
        //   192: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CoroutineId.id:J
        //   195: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //   198: pop            
        //   199: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/Unit.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/Unit;
        //   202: astore          18
        //   204: aload           17
        //   206: aload           8
        //   208: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   211: dup            
        //   212: ldc             "StringBuilder(capacity).\u2026builderAction).toString()"
        //   214: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   217: invokevirtual   java/lang/Thread.setName:(Ljava/lang/String;)V
        //   220: aload           oldName
        //   222: areturn        
        //    StackMapTable: 00 04 5D 07 00 58 42 07 00 5C FF 00 27 00 06 07 00 02 07 00 4F 07 00 5C 07 00 5E 07 00 5C 01 00 00 FF 00 4C 00 12 07 00 02 07 00 4F 07 00 5C 07 00 5E 07 00 5C 01 01 01 07 00 30 01 01 07 00 30 01 07 00 5C 01 01 01 07 00 5E 00 02 07 00 30 07 00 5C
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public void restoreThreadContext(@NotNull final CoroutineContext context, @NotNull final String oldState) {
        Thread.currentThread().setName(oldState);
    }
    
    public final long getId() {
        return this.id;
    }
    
    public CoroutineId(final long id) {
        super((CoroutineContext.Key<?>)CoroutineId.Key);
        this.id = id;
    }
    
    static {
        Key = new Key(null);
    }
    
    @Override
    public <R> R fold(final R initial, @NotNull final Function2<? super R, ? super Element, ? extends R> operation) {
        return ThreadContextElement.DefaultImpls.fold((ThreadContextElement<Object>)this, initial, operation);
    }
    
    @Nullable
    @Override
    public <E extends Element> E get(@NotNull final CoroutineContext.Key<E> key) {
        return ThreadContextElement.DefaultImpls.get((ThreadContextElement<Object>)this, key);
    }
    
    @NotNull
    @Override
    public CoroutineContext minusKey(@NotNull final CoroutineContext.Key<?> key) {
        return ThreadContextElement.DefaultImpls.minusKey((ThreadContextElement<Object>)this, key);
    }
    
    @NotNull
    @Override
    public CoroutineContext plus(@NotNull final CoroutineContext context) {
        return ThreadContextElement.DefaultImpls.plus((ThreadContextElement<Object>)this, context);
    }
    
    public final long component1() {
        return this.id;
    }
    
    @NotNull
    public final CoroutineId copy(final long id) {
        return new CoroutineId(id);
    }
    
    @Override
    public int hashCode() {
        final long id = this.id;
        return (int)(id ^ id >>> 32);
    }
    
    @Override
    public boolean equals(@Nullable final Object o) {
        return this == o || (o instanceof CoroutineId && this.id == ((CoroutineId)o).id);
    }
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003¨\u0006\u0004" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CoroutineId$Key;", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext$Key;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CoroutineId;", "()V", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
    public static final class Key implements CoroutineContext.Key<CoroutineId>
    {
        private Key() {
        }
    }
}
