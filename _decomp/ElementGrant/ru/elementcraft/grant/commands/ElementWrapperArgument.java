// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.grant.commands;

import java.util.Iterator;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.litecommands.suggestion.Suggestion;
import java.util.List;
import ru.elementcraft.commons.__libraries__.panda_std.Option;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.panda_std.Result;
import org.jetbrains.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.grant.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import kotlin.Metadata;
import ru.elementcraft.grant.ElementWrapper;
import ru.elementcraft.commons.__libraries__.litecommands.argument.simple.OneArgument;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u00006
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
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
                                                   \u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\b\u0007\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\b\u001a\f\u0012\u0004\u0012\u00020\u0002\u0012\u0002\b\u00030	2\b\u0010
                                                   \u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0018\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\u0010
                                                   \u001a\u0004\u0018\u00010\u000bH\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\u0011""" }, d2 = { "Lru/elementcraft/grant/commands/ElementWrapperArgument;", "Lru/elementcraft/commons/__libraries__/litecommands/argument/simple/OneArgument;", "Lru/elementcraft/grant/ElementWrapper;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/grant/configuration/Configuration;", "<init>", "(Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;)V", "parse", "Lru/elementcraft/commons/__libraries__/panda_std/Result;", "invocation", "Lru/elementcraft/commons/__libraries__/litecommands/command/LiteInvocation;", "argument", "", "suggest", "", "Lru/elementcraft/commons/__libraries__/litecommands/suggestion/Suggestion;", "element-grant" })
public final class ElementWrapperArgument implements OneArgument<ElementWrapper>
{
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    
    @Inject
    public ElementWrapperArgument(@NotNull final ConfigurationProvider<Configuration> configurationProvider) {
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        this.configurationProvider = configurationProvider;
    }
    
    @NotNull
    public Result<ElementWrapper, ?> parse(@Nullable final LiteInvocation invocation, @NotNull final String argument) {
        Intrinsics.checkNotNullParameter((Object)argument, "argument");
        final String upperCase = argument.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)upperCase, "toUpperCase(...)");
        final Result result = Option.of((Object)ElementWrapper.valueOf(upperCase)).toResult((Object)((Configuration)this.configurationProvider.get()).getInvalidElement());
        Intrinsics.checkNotNullExpressionValue((Object)result, "toResult(...)");
        return (Result<ElementWrapper, ?>)result;
    }
    
    @NotNull
    public List<Suggestion> suggest(@Nullable final LiteInvocation invocation) {
        final ArrayList sug = new ArrayList();
        for (final ElementWrapper element : ElementWrapper.getEntries()) {
            sug.add(Suggestion.of(element.name()));
        }
        return sug;
    }
}
