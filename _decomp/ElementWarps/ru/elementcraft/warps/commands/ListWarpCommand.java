// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.warps.commands;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaQuery;
import java.util.List;
import net.kyori.adventure.text.event.HoverEvent;
import net.kyori.adventure.text.event.HoverEventSource;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.TextComponent;
import ru.elementcraft.commons.paper.adventure.AdventureExtensionsKt;
import net.kyori.adventure.text.ComponentLike;
import net.kyori.adventure.text.Component;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Selection;
import kotlin.collections.CollectionsKt;
import java.util.function.Function;
import kotlin.jvm.internal.Reflection;
import kotlin.Unit;
import ru.elementcraft.commons.universal.database.hibernate.session.SessionEnvironment;
import kotlin.jvm.functions.Function1;
import ru.elementcraft.warps.repository.entity.WarpData;
import ru.elementcraft.commons.__libraries__.litecommands.command.execute.Execute;
import ru.elementcraft.commons.__libraries__.litecommands.command.async.Async;
import ru.elementcraft.commons.__libraries__.litecommands.argument.option.Opt;
import ru.elementcraft.commons.__libraries__.panda_std.Option;
import org.bukkit.command.CommandSender;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.warps.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.warps.repository.WarpRepository;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.litecommands.command.route.Route;
import ru.elementcraft.commons.__libraries__.litecommands.command.permission.Permission;

@Permission({ "ElementWarps.warplist" })
@Route(name = "warplist", aliases = { "listwarp" })
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u00006
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\b
                                                   \u0002\b\u0004
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ \u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u000e\b\u0001\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020
                                                   0\u0013H\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010	\u001a\u00020
                                                   X\u0082D¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u000b\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010¨\u0006\u0014""" }, d2 = { "Lru/elementcraft/warps/commands/ListWarpCommand;", "", "warpRepository", "Lru/elementcraft/warps/repository/WarpRepository;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/warps/configuration/Configuration;", "<init>", "(Lru/elementcraft/warps/repository/WarpRepository;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;)V", "pageSize", "", "config", "getConfig", "()Lru/elementcraft/warps/configuration/Configuration;", "onCommand", "", "sender", "Lorg/bukkit/command/CommandSender;", "page", "Lru/elementcraft/commons/__libraries__/panda_std/Option;", "element-warps" })
public final class ListWarpCommand
{
    @NotNull
    private final WarpRepository warpRepository;
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    private final int pageSize;
    
    @Inject
    public ListWarpCommand(@NotNull final WarpRepository warpRepository, @NotNull final ConfigurationProvider<Configuration> configurationProvider) {
        Intrinsics.checkNotNullParameter((Object)warpRepository, "warpRepository");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        this.warpRepository = warpRepository;
        this.configurationProvider = configurationProvider;
        this.pageSize = 40;
    }
    
    private final Configuration getConfig() {
        return (Configuration)this.configurationProvider.get();
    }
    
    @Async
    @Execute
    public final void onCommand(@NotNull final CommandSender sender, @Opt @NotNull final Option<Integer> page) {
        Intrinsics.checkNotNullParameter((Object)sender, "sender");
        Intrinsics.checkNotNullParameter((Object)page, "page");
        final Integer currentPage = (Integer)page.orElseGet((Object)1);
        if (currentPage < 1) {
            return;
        }
        final long skippedWarps = (currentPage - 1) * this.pageSize;
        this.warpRepository.openSession(ListWarpCommand::onCommand$lambda$2);
    }
    
    private static final String onCommand$lambda$2$lambda$0(final WarpData it) {
        return it.getName();
    }
    
    private static final String onCommand$lambda$2$lambda$1(final Function1 $tmp0, final Object p0) {
        return (String)$tmp0.invoke(p0);
    }
    
    private static final Unit onCommand$lambda$2(final long $skippedWarps, final ListWarpCommand this$0, final Integer $currentPage, final CommandSender $sender, final SessionEnvironment $this$openSession) {
        Intrinsics.checkNotNullParameter((Object)$this$openSession, "$this$openSession");
        final List list = $this$openSession.all(Reflection.getOrCreateKotlinClass((Class)WarpData.class)).skip($skippedWarps).limit(this$0.pageSize).map(ListWarpCommand::onCommand$lambda$2$lambda$1).sorted().toList();
        Intrinsics.checkNotNullExpressionValue((Object)list, "toList(...)");
        final String formattedWarpList = CollectionsKt.joinToString$default((Iterable)list, (CharSequence)", ", (CharSequence)null, (CharSequence)null, 0, (CharSequence)null, (Function1)null, 62, (Object)null);
        final CriteriaQuery query = $this$openSession.getCriteriaBuilder().createQuery((Class)Long.TYPE);
        final CriteriaQuery select = query.select((Selection)$this$openSession.getCriteriaBuilder().count((Expression)query.from((Class)WarpData.class)));
        Intrinsics.checkNotNullExpressionValue((Object)select, "select(...)");
        final Long totalWarpCount = (Long)$this$openSession.createQuery(select).getSingleResult();
        final int totalPageCount = (int)Math.ceil(totalWarpCount / (double)this$0.pageSize);
        final boolean hasNextPage = totalPageCount > $currentPage;
        final boolean hasPreviousPage = $currentPage > 1 && $currentPage <= totalPageCount;
        final TextComponent.Builder text = Component.text();
        Intrinsics.checkNotNullExpressionValue((Object)text, "text(...)");
        final TextComponent.Builder message = text;
        message.append(AdventureExtensionsKt.replace((ComponentLike)this$0.getConfig().getMessageWarpList(), "{list}", formattedWarpList));
        if (hasPreviousPage || hasNextPage) {
            message.appendNewline();
            if (hasPreviousPage) {
                message.append(((TextComponent)((TextComponent)((TextComponent)Component.text("[\u041f\u0440\u0435\u0434\u044b\u0434\u0443\u0449\u0430\u044f \u0441\u0442\u0440\u0430\u043d\u0438\u0446\u0430] ").color((TextColor)NamedTextColor.RED)).decorate(TextDecoration.BOLD)).clickEvent(ClickEvent.runCommand("/warplist " + ($currentPage - 1)))).hoverEvent((HoverEventSource)HoverEvent.showText((Component)Component.text("(\u041a\u043b\u0438\u043a\u043d\u0438)", (TextColor)NamedTextColor.GRAY))));
            }
            if (hasNextPage) {
                message.append(((TextComponent)((TextComponent)((TextComponent)Component.text("[\u0421\u043b\u0435\u0434\u0443\u044e\u0449\u0430\u044f \u0441\u0442\u0440\u0430\u043d\u0438\u0446\u0430] ").color((TextColor)NamedTextColor.GREEN)).decorate(TextDecoration.BOLD)).clickEvent(ClickEvent.runCommand("/warplist " + ($currentPage + 1)))).hoverEvent((HoverEventSource)HoverEvent.showText((Component)Component.text("(\u041a\u043b\u0438\u043a\u043d\u0438)", (TextColor)NamedTextColor.GRAY))));
            }
            message.append((Component)Component.text("(" + $currentPage + "/" + totalPageCount, (TextColor)NamedTextColor.GRAY));
        }
        $sender.sendMessage((Component)message.build());
        return Unit.INSTANCE;
    }
}
