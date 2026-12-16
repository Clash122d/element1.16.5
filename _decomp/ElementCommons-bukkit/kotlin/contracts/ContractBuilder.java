// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.contracts;

import kotlin.Function;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.SinceKotlin;
import kotlin.internal.ContractsDsl;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H'J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001H'J\b\u0010\u0005\u001a\u00020\u0006H'J&\u0010\u0007\u001a\u00020\b\"\u0004\b\u0000\u0010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\t0\u000b2\b\b\u0002\u0010\f\u001a\u00020\rH'¨\u0006\u000e" }, d2 = { "Lkotlin/contracts/ContractBuilder;", "", "returns", "Lkotlin/contracts/Returns;", "value", "returnsNotNull", "Lkotlin/contracts/ReturnsNotNull;", "callsInPlace", "Lkotlin/contracts/CallsInPlace;", "R", "lambda", "Lkotlin/Function;", "kind", "Lkotlin/contracts/InvocationKind;", "kotlin-stdlib" })
@ContractsDsl
@ExperimentalContracts
@SinceKotlin(version = "1.3")
public interface ContractBuilder
{
    @ContractsDsl
    @NotNull
    Returns returns();
    
    @ContractsDsl
    @NotNull
    Returns returns(@Nullable final Object p0);
    
    @ContractsDsl
    @NotNull
    ReturnsNotNull returnsNotNull();
    
    @ContractsDsl
    @NotNull
     <R> CallsInPlace callsInPlace(@NotNull final Function<? extends R> p0, @NotNull final InvocationKind p1);
    
    @Metadata(mv = { 2, 1, 0 }, k = 3, xi = 48)
    public static final class DefaultImpls
    {
    }
}
