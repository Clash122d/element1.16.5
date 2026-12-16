// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.grant.commands;

import java.time.Instant;
import ru.elementcraft.grant.repository.entity.GivenElementModern;
import java.time.temporal.TemporalAmount;
import ru.elementcraft.grant.repository.entity.GivenElement;
import kotlin.Unit;
import ru.elementcraft.commons.universal.database.hibernate.session.SessionEnvironment;
import java.util.Iterator;
import kotlin.random.Random;
import java.util.ArrayList;
import com.projectkorra.projectkorra.BendingPlayer;
import ru.elementcraft.grant.ElementWrapper;
import ru.elementcraft.commons.__libraries__.litecommands.argument.Arg;
import org.bukkit.entity.Player;
import ru.elementcraft.commons.__libraries__.litecommands.command.async.Async;
import java.util.List;
import org.bukkit.command.CommandSender;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.grant.service.ElementService;
import ru.elementcraft.grant.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.grant.repository.GrantRepository;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.litecommands.command.permission.Permission;
import ru.elementcraft.commons.__libraries__.litecommands.command.route.Route;

@Route(name = "elementgrant")
@Permission({ "ElementGrant.command.admin" })
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000D
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010	
                                                   \u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b	\u0010
                                                   J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0007J.\u0010\u000f\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0001\u0010\u0010\u001a\u00020\u00112\b\b\u0001\u0010\u0012\u001a\u00020\u00132\b\b\u0001\u0010\u0014\u001a\u00020\u0015H\u0007J$\u0010\u0016\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0001\u0010\u0010\u001a\u00020\u00112\b\b\u0001\u0010\u0014\u001a\u00020\u0015H\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\u0017""" }, d2 = { "Lru/elementcraft/grant/commands/ElementGrantCommand;", "", "grantRepository", "Lru/elementcraft/grant/repository/GrantRepository;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/grant/configuration/Configuration;", "elementService", "Lru/elementcraft/grant/service/ElementService;", "<init>", "(Lru/elementcraft/grant/repository/GrantRepository;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/grant/service/ElementService;)V", "migrate", "", "commandSender", "Lorg/bukkit/command/CommandSender;", "give", "target", "Lorg/bukkit/entity/Player;", "element", "Lru/elementcraft/grant/ElementWrapper;", "time", "", "giverandom", "element-grant" })
public final class ElementGrantCommand
{
    @NotNull
    private final GrantRepository grantRepository;
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    @NotNull
    private final ElementService elementService;
    
    @Inject
    public ElementGrantCommand(@NotNull final GrantRepository grantRepository, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final ElementService elementService) {
        Intrinsics.checkNotNullParameter((Object)grantRepository, "grantRepository");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)elementService, "elementService");
        this.grantRepository = grantRepository;
        this.configurationProvider = configurationProvider;
        this.elementService = elementService;
    }
    
    @Async
    @Route(name = "migrate")
    public final void migrate(@NotNull final CommandSender commandSender) {
        Intrinsics.checkNotNullParameter((Object)commandSender, "commandSender");
        commandSender.sendMessage("Starting migration of elements...");
        final List elements = this.grantRepository.getAllGivenElements();
        commandSender.sendMessage("Found " + elements.size() + " element grants, migrating...");
        this.grantRepository.openSession(ElementGrantCommand::migrate$lambda$0);
        commandSender.sendMessage("Migration successfully completed!");
    }
    
    @Async
    @Route(name = "give")
    public final void give(@NotNull final CommandSender commandSender, @Arg @NotNull final Player target, @Arg @NotNull final ElementWrapper element, @Arg final long time) {
        Intrinsics.checkNotNullParameter((Object)commandSender, "commandSender");
        Intrinsics.checkNotNullParameter((Object)target, "target");
        Intrinsics.checkNotNullParameter((Object)element, "element");
        this.elementService.giveElementRaw(target, element, time);
        commandSender.sendMessage("Successfully added element " + element + " for player " + target.getName() + " for time " + time);
    }
    
    @Async
    @Route(name = "giverandom")
    public final void giverandom(@NotNull final CommandSender commandSender, @Arg @NotNull final Player target, @Arg final long time) {
        Intrinsics.checkNotNullParameter((Object)commandSender, "commandSender");
        Intrinsics.checkNotNullParameter((Object)target, "target");
        final BendingPlayer bendingPlayer = BendingPlayer.getBendingPlayer(target.getUniqueId());
        if (bendingPlayer == null) {
            commandSender.sendMessage("Bending player is not found!");
            return;
        }
        final ArrayList validElements = new ArrayList();
        for (final ElementWrapper element : ElementWrapper.getEntries()) {
            if (!bendingPlayer.hasElement(element.getElement(), false)) {
                validElements.add(element);
            }
        }
        if (validElements.isEmpty()) {
            commandSender.sendMessage("The player has all elements!");
            return;
        }
        final ElementWrapper value = validElements.get(Random.Default.nextInt(validElements.size()));
        Intrinsics.checkNotNullExpressionValue((Object)value, "get(...)");
        final ElementWrapper element2 = value;
        this.elementService.giveElementRaw(target, element2, time);
        commandSender.sendMessage("Successfully added random element " + element2 + " for player " + target.getName() + " for time " + time);
    }
    
    private static final Unit migrate$lambda$0(final List $elements, final ElementGrantCommand this$0, final SessionEnvironment $this$openSession) {
        Intrinsics.checkNotNullParameter((Object)$this$openSession, "$this$openSession");
        for (final GivenElement element : $elements) {
            Instant until = element.getCreationDate();
            if (until != null) {
                until = until.plus((TemporalAmount)((Configuration)this$0.configurationProvider.get()).getElementGivePeriod());
            }
            $this$openSession.persist((Object)new GivenElementModern(element.getFrom(), element.getTo(), element.getElement(), until, element.getExpired()));
        }
        return Unit.INSTANCE;
    }
}
