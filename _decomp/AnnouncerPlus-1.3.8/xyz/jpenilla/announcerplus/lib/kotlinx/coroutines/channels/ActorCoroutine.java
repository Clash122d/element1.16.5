// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.channels;

import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CoroutineExceptionHandlerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0012\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rH\u0014J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\rH\u0014¨\u0006\u0011" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ActorCoroutine;", "E", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ChannelCoroutine;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ActorScope;", "parentContext", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;", "channel", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Channel;", "active", "", "(Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/channels/Channel;Z)V", "handleJobException", "exception", "", "onCancelling", "", "cause", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
class ActorCoroutine<E> extends ChannelCoroutine<E> implements ActorScope<E>
{
    @Override
    protected void onCancelling(@Nullable final Throwable cause) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ActorCoroutine.get_channel:()Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Channel;
        //     4: aload_1         /* cause */
        //     5: dup            
        //     6: ifnull          81
        //     9: astore_2       
        //    10: iconst_0       
        //    11: istore_3       
        //    12: iconst_0       
        //    13: istore          4
        //    15: aload_2        
        //    16: astore          5
        //    18: astore          7
        //    20: iconst_0       
        //    21: istore          $i$a$-let-ActorCoroutine$onCancelling$1
        //    23: aload           it
        //    25: dup            
        //    26: instanceof      Ljava/util/concurrent/CancellationException;
        //    29: ifne            34
        //    32: pop            
        //    33: aconst_null    
        //    34: checkcast       Ljava/util/concurrent/CancellationException;
        //    37: dup            
        //    38: ifnull          44
        //    41: goto            72
        //    44: pop            
        //    45: new             Ljava/lang/StringBuilder;
        //    48: dup            
        //    49: invokespecial   java/lang/StringBuilder.<init>:()V
        //    52: aload_0         /* this */
        //    53: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DebugStringsKt.getClassSimpleName:(Ljava/lang/Object;)Ljava/lang/String;
        //    56: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    59: ldc             " was cancelled"
        //    61: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    64: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    67: aload           it
        //    69: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/ExceptionsKt.CancellationException:(Ljava/lang/String;Ljava/lang/Throwable;)Ljava/util/concurrent/CancellationException;
        //    72: astore          8
        //    74: aload           7
        //    76: aload           8
        //    78: goto            83
        //    81: pop            
        //    82: aconst_null    
        //    83: invokeinterface xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Channel.cancel:(Ljava/util/concurrent/CancellationException;)V
        //    88: return         
        //    StackMapTable: 00 05 FF 00 22 00 08 07 00 02 07 00 2D 07 00 2D 01 01 07 00 2D 01 07 00 2F 00 01 07 00 2D 49 07 00 2B 5B 07 00 2B FF 00 08 00 02 07 00 02 07 00 2D 00 02 07 00 2F 07 00 2D FF 00 01 00 02 07 00 02 07 00 2D 00 02 07 00 2F 07 00 2B
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    protected boolean handleJobException(@NotNull final Throwable exception) {
        CoroutineExceptionHandlerKt.handleCoroutineException(this.getContext(), exception);
        return true;
    }
    
    public ActorCoroutine(@NotNull final CoroutineContext parentContext, @NotNull final Channel<E> channel, final boolean active) {
        super(parentContext, channel, active);
    }
}
