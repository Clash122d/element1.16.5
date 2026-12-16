// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.warps.commands.argument;

import java.util.function.Function;
import java.util.stream.Stream;
import kotlin.jvm.functions.Function1;
import ru.elementcraft.commons.__libraries__.litecommands.suggestion.Suggestion;
import java.util.List;
import ru.elementcraft.commons.__libraries__.panda_std.Option;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.panda_std.Result;
import org.jetbrains.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.warps.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.warps.repository.WarpRepository;
import kotlin.Metadata;
import ru.elementcraft.warps.repository.entity.WarpData;
import ru.elementcraft.commons.__libraries__.litecommands.argument.simple.OneArgument;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000<
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000
                                                   \u0002\u0010!
                                                   \u0002\u0018\u0002
                                                   \u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010	J$\u0010
                                                   \u001a\f\u0012\u0004\u0012\u00020\u0002\u0012\u0002\b\u00030\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\u0013""" }, d2 = { "Lru/elementcraft/warps/commands/argument/WarpDataArgument;", "Lru/elementcraft/commons/__libraries__/litecommands/argument/simple/OneArgument;", "Lru/elementcraft/warps/repository/entity/WarpData;", "warpRepository", "Lru/elementcraft/warps/repository/WarpRepository;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/warps/configuration/Configuration;", "<init>", "(Lru/elementcraft/warps/repository/WarpRepository;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;)V", "parse", "Lru/elementcraft/commons/__libraries__/panda_std/Result;", "invocation", "Lru/elementcraft/commons/__libraries__/litecommands/command/LiteInvocation;", "argument", "", "suggest", "", "Lru/elementcraft/commons/__libraries__/litecommands/suggestion/Suggestion;", "element-warps" })
public final class WarpDataArgument implements OneArgument<WarpData>
{
    @NotNull
    private final WarpRepository warpRepository;
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    
    @Inject
    public WarpDataArgument(@NotNull final WarpRepository warpRepository, @NotNull final ConfigurationProvider<Configuration> configurationProvider) {
        Intrinsics.checkNotNullParameter((Object)warpRepository, "warpRepository");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        this.warpRepository = warpRepository;
        this.configurationProvider = configurationProvider;
    }
    
    @NotNull
    public Result<WarpData, ?> parse(@Nullable final LiteInvocation invocation, @NotNull final String argument) {
        Intrinsics.checkNotNullParameter((Object)argument, "argument");
        final WarpRepository warpRepository = this.warpRepository;
        final String lowerCase = argument.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)lowerCase, "toLowerCase(...)");
        final Result result = Option.of((Object)warpRepository.findWarpByName(lowerCase)).toResult((Object)((Configuration)this.configurationProvider.get()).getMessageNotExists());
        Intrinsics.checkNotNullExpressionValue((Object)result, "toResult(...)");
        return (Result<WarpData, ?>)result;
    }
    
    @NotNull
    public List<Suggestion> suggest(@Nullable final LiteInvocation invocation) {
        final List<Suggestion> warps = this.warpRepository.warps((kotlin.jvm.functions.Function1<? super Stream<WarpData>, ? extends List<Suggestion>>)WarpDataArgument::suggest$lambda$2);
        Intrinsics.checkNotNullExpressionValue((Object)warps, "warps(...)");
        return warps;
    }
    
    private static final Suggestion suggest$lambda$2$lambda$0(final WarpData it) {
        return Suggestion.of(it.getName());
    }
    
    private static final Suggestion suggest$lambda$2$lambda$1(final Function1 $tmp0, final Object p0) {
        return (Suggestion)$tmp0.invoke(p0);
    }
    
    private static final List suggest$lambda$2(final Stream stream) {
        Intrinsics.checkNotNullParameter((Object)stream, "stream");
        return stream.map(WarpDataArgument::suggest$lambda$2$lambda$1).toList();
    }
}
