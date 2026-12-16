// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines;

import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\u001a%\u0010\u0000\u001a\u00020\u00012\u001a\b\u0004\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0003H\u0086\b\u001a\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0005H\u0007\u001a\u0018\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005H\u0000¨\u0006\r" }, d2 = { "CoroutineExceptionHandler", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CoroutineExceptionHandler;", "handler", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function2;", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;", "", "", "handleCoroutineException", "context", "exception", "handlerException", "originalException", "thrownException", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class CoroutineExceptionHandlerKt
{
    @InternalCoroutinesApi
    public static final void handleCoroutineException(@NotNull final CoroutineContext context, @NotNull final Throwable exception) {
        try {
            final CoroutineExceptionHandler coroutineExceptionHandler = context.get((CoroutineContext.Key<CoroutineExceptionHandler>)CoroutineExceptionHandler.Key);
            if (coroutineExceptionHandler != null) {
                final CoroutineExceptionHandler it = coroutineExceptionHandler;
                final int n = 0;
                it.handleException(context, exception);
                return;
            }
        }
        catch (final Throwable t) {
            CoroutineExceptionHandlerImplKt.handleCoroutineExceptionImpl(context, handlerException(exception, t));
            return;
        }
        CoroutineExceptionHandlerImplKt.handleCoroutineExceptionImpl(context, exception);
    }
    
    @NotNull
    public static final Throwable handlerException(@NotNull final Throwable originalException, @NotNull final Throwable thrownException) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: aload_1         /* thrownException */
        //     2: if_acmpne       7
        //     5: aload_0         /* originalException */
        //     6: areturn        
        //     7: new             Ljava/lang/RuntimeException;
        //    10: dup            
        //    11: ldc             "Exception while trying to handle coroutine exception"
        //    13: aload_1         /* thrownException */
        //    14: invokespecial   java/lang/RuntimeException.<init>:(Ljava/lang/String;Ljava/lang/Throwable;)V
        //    17: astore_2       
        //    18: iconst_0       
        //    19: istore_3       
        //    20: iconst_0       
        //    21: istore          4
        //    23: aload_2        
        //    24: astore          $this$apply
        //    26: iconst_0       
        //    27: istore          $i$a$-apply-CoroutineExceptionHandlerKt$handlerException$1
        //    29: aload           $this$apply
        //    31: checkcast       Ljava/lang/Throwable;
        //    34: astore          7
        //    36: aload_0         /* originalException */
        //    37: astore          other$iv
        //    39: iconst_0       
        //    40: istore          $i$f$addSuppressedThrowable
        //    42: aload           $this$addSuppressedThrowable$iv
        //    44: aload           other$iv
        //    46: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/ExceptionsKt.addSuppressed:(Ljava/lang/Throwable;Ljava/lang/Throwable;)V
        //    49: nop            
        //    50: aload_2        
        //    51: checkcast       Ljava/lang/Throwable;
        //    54: areturn        
        //    StackMapTable: 00 01 07
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public static final CoroutineExceptionHandler CoroutineExceptionHandler(@NotNull final Function2<? super CoroutineContext, ? super Throwable, Unit> handler) {
        final int $i$f$CoroutineExceptionHandler = 0;
        return (CoroutineExceptionHandler)new CoroutineExceptionHandlerKt$CoroutineExceptionHandler.CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1((Function2)handler, (CoroutineContext.Key)CoroutineExceptionHandler.Key);
    }
}
