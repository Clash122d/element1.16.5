// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.view;

import net.kyori.adventure.text.ComponentBuilder;
import net.kyori.adventure.text.TextComponent;
import kotlin.text.StringsKt;
import ru.elementcraft.clans.model.exception.NoSuchClanWarQueryException;
import ru.elementcraft.clans.model.exception.NoClanWithSuchIdException;
import ru.elementcraft.clans.model.exception.ClanWarQueryCooldownException;
import ru.elementcraft.clans.model.exception.ClanWarTargetClanHasTooFewOnlineWarriorsException;
import ru.elementcraft.clans.model.exception.CallerClanAlreadySentQueryException;
import ru.elementcraft.clans.model.exception.CallerClanWarTeamIsTooSmallException;
import ru.elementcraft.clans.model.exception.WarArenaNotReadyException;
import ru.elementcraft.clans.model.exception.CallerClanNotWarMemberException;
import ru.elementcraft.clans.model.exception.CallerIsWarMemberException;
import ru.elementcraft.clans.model.exception.CallerNotWarMemberException;
import ru.elementcraft.clans.model.exception.WarOperationUnsupportedNowException;
import ru.elementcraft.clans.model.exception.WarNotActiveException;
import ru.elementcraft.clans.model.exception.WarAlreadyActiveException;
import ru.elementcraft.clans.model.exception.CallerAlreadyUsedRecallException;
import ru.elementcraft.clans.model.exception.CallerInCombatException;
import ru.elementcraft.clans.model.exception.CallerInDuelException;
import ru.elementcraft.clans.model.exception.ClanRecallCallerIsOfflineException;
import ru.elementcraft.clans.model.exception.NoRecallPresentException;
import ru.elementcraft.clans.model.exception.LeaderCannotLeaveClanException;
import kotlin.NotImplementedError;
import ru.elementcraft.clans.model.exception.CallerClanIsOnMaxLevelException;
import ru.elementcraft.clans.model.exception.TargetRoleIsTooHighException;
import ru.elementcraft.clans.model.exception.TargetNotMutedException;
import ru.elementcraft.clans.model.exception.TargetAlreadyMutedException;
import ru.elementcraft.clans.model.exception.CallerIsMutedException;
import ru.elementcraft.clans.model.exception.NoClanHomeException;
import ru.elementcraft.clans.model.exception.CallerIsTargetSelfClanException;
import ru.elementcraft.clans.model.exception.CallerIsTargetHimselfException;
import ru.elementcraft.clans.model.exception.ClanHomeForbiddenInThisWorldException;
import ru.elementcraft.clans.model.exception.VaultTransactionException;
import ru.elementcraft.clans.model.exception.ClanBankLimitExceeded;
import ru.elementcraft.clans.model.exception.NoSuchClanException;
import ru.elementcraft.clans.model.exception.NoSuchInviteException;
import ru.elementcraft.clans.model.exception.TargetNotInCallerClanException;
import ru.elementcraft.clans.model.exception.NotEnoughBankClanBalanceException;
import ru.elementcraft.clans.model.exception.CallerNotEnoughPlayerPointsBalanceException;
import ru.elementcraft.clans.model.exception.CallerNotEnoughVaultBalanceException;
import ru.elementcraft.clans.model.exception.CallerInClanException;
import ru.elementcraft.clans.model.exception.NoClanFeatureException;
import ru.elementcraft.clans.model.exception.NoPermissionException;
import ru.elementcraft.clans.model.exception.TargetInClanException;
import ru.elementcraft.clans.model.exception.ClanRecallCooldownException;
import ru.elementcraft.clans.model.exception.BroadcastCooldownException;
import ru.elementcraft.clans.model.exception.ClanChatCooldownException;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.durationserializer.format.DurationFormat;
import java.time.temporal.ChronoUnit;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import java.time.Duration;
import java.time.Instant;
import java.time.temporal.Temporal;
import ru.elementcraft.clans.model.exception.InviteCooldownException;
import ru.elementcraft.clans.model.exception.CallerNotInClanException;
import ru.elementcraft.commons.paper.adventure.AdventureExtensionsKt;
import ru.elementcraft.clans.model.exception.NoBukkitPermissionException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.Nullable;
import net.kyori.adventure.text.minimessage.MiniMessage;
import ru.elementcraft.commons.paper.ExtensionsKt;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import net.kyori.adventure.text.minimessage.tag.resolver.Formatter;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import net.kyori.adventure.text.Component;
import ru.elementcraft.clans.model.ClanDataSnapshot;
import net.kyori.adventure.text.ComponentLike;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.Lazy;
import org.slf4j.Logger;
import ru.elementcraft.clans.controller.ClanController;
import ru.elementcraft.clans.configuration.Configuration;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.clans.configuration.MessagesConfiguration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000p
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0006
                                                   \u0002\u0010\b
                                                   \u0002\b\b
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010	
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0004
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0010\u0003
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0002\b\u0002\u0018\u00002\u00020\u0001B5\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010	\u001a\u00020
                                                   ¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cJ\u000e\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cJ\u000e\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cJ\u0016\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020"2\u0006\u0010#\u001a\u00020$J\u001d\u0010%\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u00112\u0006\u0010#\u001a\u00020$¢\u0006\u0002\u0010&J\u001c\u0010'\u001a\u00020\u001c2\u0006\u0010(\u001a\u00020)2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+J\u0016\u0010'\u001a\u00020\u001c2\u0006\u0010(\u001a\u00020)2\u0006\u0010-\u001a\u00020.J\u0014\u0010/\u001a\u000200*\u0002002\u0006\u00101\u001a\u00020\u0011H\u0002J\u0014\u0010/\u001a\u00020\u001a*\u00020\u001a2\u0006\u00101\u001a\u00020\u0011H\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010	\u001a\u00020
                                                   X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\r\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f
                                                   \u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0016\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f
                                                   \u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0017\u0010\u0013¨\u00062""" }, d2 = { "Lru/elementcraft/clans/view/ViewService;", "", "messagesConfiguration", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/clans/configuration/MessagesConfiguration;", "configurationProvider", "Lru/elementcraft/clans/configuration/Configuration;", "clanController", "Lru/elementcraft/clans/controller/ClanController;", "logger", "Lorg/slf4j/Logger;", "<init>", "(Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/clans/controller/ClanController;Lorg/slf4j/Logger;)V", "messages", "getMessages", "()Lru/elementcraft/clans/configuration/MessagesConfiguration;", "maxFactionStringLength", "", "getMaxFactionStringLength", "()I", "maxFactionStringLength$delegate", "Lkotlin/Lazy;", "maxClanNameLength", "getMaxClanNameLength", "maxClanNameLength$delegate", "asStateLabel", "Lnet/kyori/adventure/text/ComponentLike;", "boolean", "", "asYesNoLabel", "asTeamReadyLabel", "formatExpTopLine", "Lnet/kyori/adventure/text/Component;", "index", "", "clan", "Lru/elementcraft/clans/model/ClanDataSnapshot;", "formatRatingTopLine", "(Ljava/lang/Integer;Lru/elementcraft/clans/model/ClanDataSnapshot;)Lnet/kyori/adventure/text/Component;", "handleException", "caller", "Lorg/bukkit/command/CommandSender;", "action", "Lkotlin/Function0;", "", "exception", "", "extendTo", "", "length", "element-clans" })
@SourceDebugExtension({ """
                        SMAP
                        ViewService.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 ViewService.kt
                        ru/elementcraft/clans/view/ViewService
                        + 2 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        + 3 fake.kt
                        kotlin/jvm/internal/FakeKt
                        *L
                        1#1,377:1
                        1557#2:378
                        1628#2,3:379
                        1#3:382
                        *S KotlinDebug
                        *F
                        + 1 ViewService.kt
                        ru/elementcraft/clans/view/ViewService
                        *L
                        83#1:378
                        83#1:379,3
                        *E
                        """ })
public final class ViewService
{
    @NotNull
    private final ConfigurationProvider<MessagesConfiguration> messagesConfiguration;
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    @NotNull
    private final ClanController clanController;
    @NotNull
    private final Logger logger;
    @NotNull
    private final Lazy maxFactionStringLength$delegate;
    @NotNull
    private final Lazy maxClanNameLength$delegate;
    
    @Inject
    public ViewService(@NotNull final ConfigurationProvider<MessagesConfiguration> messagesConfiguration, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final ClanController clanController, @NotNull final Logger logger) {
        Intrinsics.checkNotNullParameter((Object)messagesConfiguration, "messagesConfiguration");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)clanController, "clanController");
        Intrinsics.checkNotNullParameter((Object)logger, "logger");
        this.messagesConfiguration = messagesConfiguration;
        this.configurationProvider = configurationProvider;
        this.clanController = clanController;
        this.logger = logger;
        this.maxFactionStringLength$delegate = LazyKt.lazy(ViewService::maxFactionStringLength_delegate$lambda$2);
        this.maxClanNameLength$delegate = LazyKt.lazy(ViewService::maxClanNameLength_delegate$lambda$3);
    }
    
    private final MessagesConfiguration getMessages() {
        return (MessagesConfiguration)this.messagesConfiguration.get();
    }
    
    private final int getMaxFactionStringLength() {
        return ((Number)this.maxFactionStringLength$delegate.getValue()).intValue();
    }
    
    private final int getMaxClanNameLength() {
        return ((Number)this.maxClanNameLength$delegate.getValue()).intValue();
    }
    
    @NotNull
    public final ComponentLike asStateLabel(final boolean boolean) {
        return (ComponentLike)(boolean ? this.getMessages().getLabelEnabled() : ((ComponentLike)this.getMessages().getLabelDisabled()));
    }
    
    @NotNull
    public final ComponentLike asYesNoLabel(final boolean boolean) {
        return (ComponentLike)(boolean ? this.getMessages().getLabelYes() : ((ComponentLike)this.getMessages().getLabelNo()));
    }
    
    @NotNull
    public final ComponentLike asTeamReadyLabel(final boolean boolean) {
        return (ComponentLike)(boolean ? this.getMessages().getLabelWarTeamReady() : ((ComponentLike)this.getMessages().getLabelWarTeamNotReady()));
    }
    
    @NotNull
    public final Component formatExpTopLine(final long index, @NotNull final ClanDataSnapshot clan) {
        Intrinsics.checkNotNullParameter((Object)clan, "clan");
        final String line = this.getMessages().getTopClansByExperience().getLine();
        final TagResolver[] array = { Formatter.number("index", (Number)index), (TagResolver)Placeholder.component("faction", this.extendTo(clan.getFaction().translate(this.getMessages().getTopClansByExperience().getFactions()), this.getMaxFactionStringLength())), (TagResolver)Placeholder.component("display_name", this.extendTo((ComponentLike)clan.getDisplayName(), this.getMaxClanNameLength())), Formatter.number("level", (Number)this.clanController.getClanLevel(clan.getExperience())), Formatter.number("experience", (Number)(int)clan.getExperience()), null };
        final int n = 5;
        final String s = "members_count";
        final Integer membersCount = clan.getMembersCount();
        Intrinsics.checkNotNull((Object)membersCount);
        array[n] = Formatter.number(s, (Number)membersCount);
        return ExtensionsKt.parseMiniMessage$default(line, array, (MiniMessage)null, 2, (Object)null);
    }
    
    @NotNull
    public final Component formatRatingTopLine(@Nullable final Integer index, @NotNull final ClanDataSnapshot clan) {
        Intrinsics.checkNotNullParameter((Object)clan, "clan");
        final String line = this.getMessages().getTopClansByRating().getLine();
        final TagResolver[] array2;
        final TagResolver[] array = array2 = new TagResolver[6];
        final int n = 0;
        final String s = "index";
        String format;
        if (index == null || (format = ru.elementcraft.commons.universal.ExtensionsKt.format((Number)index)) == null) {
            format = "?";
        }
        array2[n] = (TagResolver)Placeholder.unparsed(s, format);
        array[1] = (TagResolver)Placeholder.component("faction", this.extendTo(clan.getFaction().translate(this.getMessages().getTopClansByRating().getFactions()), this.getMaxFactionStringLength()));
        array[2] = (TagResolver)Placeholder.component("display_name", this.extendTo((ComponentLike)clan.getDisplayName(), this.getMaxClanNameLength()));
        array[3] = Formatter.number("level", (Number)this.clanController.getClanLevel(clan.getExperience()));
        final TagResolver[] array3 = array;
        final int n2 = 4;
        final String s2 = "rating";
        final Long rating = clan.getRating();
        Intrinsics.checkNotNull((Object)rating);
        array3[n2] = Formatter.number(s2, (Number)rating);
        final TagResolver[] array4 = array;
        final int n3 = 5;
        final String s3 = "members_count";
        final Integer membersCount = clan.getMembersCount();
        Intrinsics.checkNotNull((Object)membersCount);
        array4[n3] = Formatter.number(s3, (Number)membersCount);
        return ExtensionsKt.parseMiniMessage$default(line, array, (MiniMessage)null, 2, (Object)null);
    }
    
    public final boolean handleException(@NotNull final CommandSender caller, @NotNull final Function0<Unit> action) {
        Intrinsics.checkNotNullParameter((Object)caller, "caller");
        Intrinsics.checkNotNullParameter((Object)action, "action");
        try {
            action.invoke();
            return true;
        }
        catch (final Throwable e) {
            if (!this.handleException(caller, e)) {
                throw e;
            }
            return false;
        }
    }
    
    public final boolean handleException(@NotNull final CommandSender caller, @NotNull final Throwable exception) {
        Intrinsics.checkNotNullParameter((Object)caller, "caller");
        Intrinsics.checkNotNullParameter((Object)exception, "exception");
        if (((Configuration)this.configurationProvider.get()).getUserErrorDebugMode()) {
            this.logger.warn("Sender " + caller.getName() + " exception: " + exception.getClass(), exception);
        }
        if (exception instanceof NoBukkitPermissionException) {
            AdventureExtensionsKt.sendChatMiniMessage(caller, this.getMessages().getErrors().getNoBukkitPermission());
        }
        else if (exception instanceof CallerNotInClanException) {
            AdventureExtensionsKt.sendChatMiniMessage(caller, this.getMessages().getErrors().getCallerNotInClan());
        }
        else if (exception instanceof InviteCooldownException) {
            final String inviteCooldown = this.getMessages().getErrors().getInviteCooldown();
            final TagResolver[] array = { (TagResolver)Placeholder.unparsed("target", ((InviteCooldownException)exception).getTarget().getName()), null };
            final int n = 1;
            final Duration between = Duration.between(Instant.now(), ((InviteCooldownException)exception).getUnlockDate());
            Intrinsics.checkNotNullExpressionValue((Object)between, "between(...)");
            final Duration duration = between;
            array[n] = AdventureExtensionsKt.toPlaceholder-rnQQ1Ag$default(kotlin.time.Duration.plus-LRDsOJo(DurationKt.toDuration(duration.getSeconds(), DurationUnit.SECONDS), DurationKt.toDuration(duration.getNano(), DurationUnit.NANOSECONDS)), "duration", (ChronoUnit)null, (DurationFormat)null, 6, (Object)null);
            AdventureExtensionsKt.sendMessage(caller, inviteCooldown, array);
        }
        else if (exception instanceof ClanChatCooldownException) {
            final String clanChatCooldown = this.getMessages().getErrors().getClanChatCooldown();
            final TagResolver[] array2 = { null };
            final int n2 = 0;
            final Duration between2 = Duration.between(Instant.now(), ((ClanChatCooldownException)exception).getUnlockDate());
            Intrinsics.checkNotNullExpressionValue((Object)between2, "between(...)");
            final Duration duration2 = between2;
            array2[n2] = AdventureExtensionsKt.toPlaceholder-rnQQ1Ag$default(kotlin.time.Duration.plus-LRDsOJo(DurationKt.toDuration(duration2.getSeconds(), DurationUnit.SECONDS), DurationKt.toDuration(duration2.getNano(), DurationUnit.NANOSECONDS)), "duration", (ChronoUnit)null, (DurationFormat)null, 6, (Object)null);
            AdventureExtensionsKt.sendMessage(caller, clanChatCooldown, array2);
        }
        else if (exception instanceof BroadcastCooldownException) {
            final String broadcastCooldown = this.getMessages().getErrors().getBroadcastCooldown();
            final TagResolver[] array3 = { null };
            final int n3 = 0;
            final Duration between3 = Duration.between(Instant.now(), ((BroadcastCooldownException)exception).getUnlockDate());
            Intrinsics.checkNotNullExpressionValue((Object)between3, "between(...)");
            final Duration duration3 = between3;
            array3[n3] = AdventureExtensionsKt.toPlaceholder-rnQQ1Ag$default(kotlin.time.Duration.plus-LRDsOJo(DurationKt.toDuration(duration3.getSeconds(), DurationUnit.SECONDS), DurationKt.toDuration(duration3.getNano(), DurationUnit.NANOSECONDS)), "duration", (ChronoUnit)null, (DurationFormat)null, 6, (Object)null);
            AdventureExtensionsKt.sendMessage(caller, broadcastCooldown, array3);
        }
        else if (exception instanceof ClanRecallCooldownException) {
            final String recallCooldown = this.getMessages().getErrors().getRecallCooldown();
            final TagResolver[] array4 = { null };
            final int n4 = 0;
            final Duration between4 = Duration.between(Instant.now(), ((ClanRecallCooldownException)exception).getUnlockDate());
            Intrinsics.checkNotNullExpressionValue((Object)between4, "between(...)");
            final Duration duration4 = between4;
            array4[n4] = AdventureExtensionsKt.toPlaceholder-rnQQ1Ag$default(kotlin.time.Duration.plus-LRDsOJo(DurationKt.toDuration(duration4.getSeconds(), DurationUnit.SECONDS), DurationKt.toDuration(duration4.getNano(), DurationUnit.NANOSECONDS)), "duration", (ChronoUnit)null, (DurationFormat)null, 6, (Object)null);
            AdventureExtensionsKt.sendMessage(caller, recallCooldown, array4);
        }
        else if (exception instanceof final TargetInClanException ex9) {
            AdventureExtensionsKt.sendMessage(caller, this.getMessages().getErrors().getTargetInClan(), new TagResolver[] { (TagResolver)Placeholder.unparsed("target", ex9.getTarget().getName()) });
        }
        else if (exception instanceof NoPermissionException) {
            String s;
            if ((s = this.getMessages().getErrors().getNoPermission().get(((NoPermissionException)exception).getPermission())) == null) {
                s = "No access " + ((NoPermissionException)exception).getPermission().name();
            }
            AdventureExtensionsKt.sendChatMiniMessage(caller, s);
        }
        else if (exception instanceof NoClanFeatureException) {
            String s2;
            if ((s2 = this.getMessages().getErrors().getNoClanFeature().get(((NoClanFeatureException)exception).getRequiredFeature())) == null) {
                s2 = "No feature " + ((NoClanFeatureException)exception).getRequiredFeature().name();
            }
            AdventureExtensionsKt.sendChatMiniMessage(caller, s2);
        }
        else if (exception instanceof CallerInClanException) {
            AdventureExtensionsKt.sendChatMiniMessage(caller, this.getMessages().getErrors().getCallerInClan());
        }
        else if (exception instanceof final CallerNotEnoughVaultBalanceException ex8) {
            AdventureExtensionsKt.sendMessage(caller, this.getMessages().getErrors().getNotEnoughVaultBalance(), new TagResolver[] { Formatter.number("price", (Number)ex8.getRequiredAmount()), Formatter.number("balance", (Number)ex8.getCurrentBalance()) });
        }
        else if (exception instanceof final CallerNotEnoughPlayerPointsBalanceException ex7) {
            AdventureExtensionsKt.sendMessage(caller, this.getMessages().getErrors().getNotEnoughPlayerPointsBalance(), new TagResolver[] { Formatter.number("price", (Number)ex7.getRequiredAmount()), Formatter.number("balance", (Number)ex7.getCurrentBalance()) });
        }
        else if (exception instanceof final NotEnoughBankClanBalanceException ex6) {
            AdventureExtensionsKt.sendMessage(caller, this.getMessages().getErrors().getNotEnoughClanBankVaultBalance(), new TagResolver[] { Formatter.number("price", (Number)ex6.getRequiredAmount()), Formatter.number("balance", (Number)ex6.getCurrentBalance()) });
        }
        else if (exception instanceof TargetNotInCallerClanException) {
            final String targetNotInCallerClan = this.getMessages().getErrors().getTargetNotInCallerClan();
            final TagResolver[] array5 = { null };
            final int n5 = 0;
            final String s3 = "target";
            String name;
            if ((name = ((TargetNotInCallerClanException)exception).getTarget().getName()) == null) {
                name = "?";
            }
            array5[n5] = (TagResolver)Placeholder.unparsed(s3, name);
            AdventureExtensionsKt.sendMessage(caller, targetNotInCallerClan, array5);
        }
        else if (exception instanceof final NoSuchInviteException ex5) {
            AdventureExtensionsKt.sendMessage(caller, this.getMessages().getErrors().getNoSuchInvitation(), new TagResolver[] { (TagResolver)Placeholder.unparsed("clan", ex5.getClanName()) });
        }
        else if (exception instanceof final NoSuchClanException ex4) {
            AdventureExtensionsKt.sendMessage(caller, this.getMessages().getErrors().getNoSuchClan(), new TagResolver[] { (TagResolver)Placeholder.unparsed("clan", ex4.getClanName()) });
        }
        else if (exception instanceof final ClanBankLimitExceeded clanBankLimitExceeded) {
            AdventureExtensionsKt.sendMessage(caller, this.getMessages().getErrors().getClanBankLimitExceeded(), new TagResolver[] { (TagResolver)Placeholder.unparsed("free_space", String.valueOf(clanBankLimitExceeded.getCurrentFreeSpace())) });
        }
        else if (exception instanceof VaultTransactionException) {
            AdventureExtensionsKt.sendChatMiniMessage(caller, this.getMessages().getErrors().getVaultEconomyError());
        }
        else if (exception instanceof ClanHomeForbiddenInThisWorldException) {
            AdventureExtensionsKt.sendChatMiniMessage(caller, this.getMessages().getErrors().getClanHomeForbiddenInThisWorld());
        }
        else if (exception instanceof CallerIsTargetHimselfException) {
            AdventureExtensionsKt.sendChatMiniMessage(caller, this.getMessages().getErrors().getCallerIsTargetHimself());
        }
        else if (exception instanceof CallerIsTargetSelfClanException) {
            AdventureExtensionsKt.sendChatMiniMessage(caller, this.getMessages().getErrors().getCallerIsTargetSelfClan());
        }
        else if (exception instanceof NoClanHomeException) {
            AdventureExtensionsKt.sendChatMiniMessage(caller, this.getMessages().getErrors().getNoClanHome());
        }
        else if (exception instanceof CallerIsMutedException) {
            AdventureExtensionsKt.sendChatMiniMessage(caller, this.getMessages().getErrors().getCallerIsMuted());
        }
        else if (exception instanceof TargetAlreadyMutedException) {
            final String targetAlreadyMuted = this.getMessages().getErrors().getTargetAlreadyMuted();
            final TagResolver[] array6 = { null };
            final int n6 = 0;
            final String s4 = "player";
            String name2;
            if ((name2 = ((TargetAlreadyMutedException)exception).getTarget().getName()) == null) {
                name2 = "?";
            }
            array6[n6] = (TagResolver)Placeholder.unparsed(s4, name2);
            AdventureExtensionsKt.sendMessage(caller, targetAlreadyMuted, array6);
        }
        else if (exception instanceof TargetNotMutedException) {
            final String targetNotMuted = this.getMessages().getErrors().getTargetNotMuted();
            final TagResolver[] array7 = { null };
            final int n7 = 0;
            final String s5 = "player";
            String name3;
            if ((name3 = ((TargetNotMutedException)exception).getTarget().getName()) == null) {
                name3 = "?";
            }
            array7[n7] = (TagResolver)Placeholder.unparsed(s5, name3);
            AdventureExtensionsKt.sendMessage(caller, targetNotMuted, array7);
        }
        else if (exception instanceof TargetRoleIsTooHighException) {
            final String targetRoleIsTooHigh = this.getMessages().getErrors().getTargetRoleIsTooHigh();
            final TagResolver[] array8 = { null };
            final int n8 = 0;
            final String s6 = "player";
            String name4;
            if ((name4 = ((TargetRoleIsTooHighException)exception).getTarget().getName()) == null) {
                name4 = "?";
            }
            array8[n8] = (TagResolver)Placeholder.unparsed(s6, name4);
            AdventureExtensionsKt.sendMessage(caller, targetRoleIsTooHigh, array8);
        }
        else if (exception instanceof CallerClanIsOnMaxLevelException) {
            AdventureExtensionsKt.sendChatMiniMessage(caller, this.getMessages().getErrors().getCallerClanIsOnMaxLevel());
        }
        else if (exception instanceof NotImplementedError) {
            AdventureExtensionsKt.sendChatMiniMessage(caller, this.getMessages().getErrors().getFunctionNotImplemented());
        }
        else if (exception instanceof LeaderCannotLeaveClanException) {
            AdventureExtensionsKt.sendChatMiniMessage(caller, this.getMessages().getErrors().getLeaderCannotLeaveClan());
        }
        else if (exception instanceof NoRecallPresentException) {
            AdventureExtensionsKt.sendChatMiniMessage(caller, this.getMessages().getErrors().getNoRecallPresent());
        }
        else if (exception instanceof ClanRecallCallerIsOfflineException) {
            AdventureExtensionsKt.sendChatMiniMessage(caller, this.getMessages().getErrors().getRecallCallerIsOffline());
        }
        else if (exception instanceof CallerInDuelException) {
            AdventureExtensionsKt.sendChatMiniMessage(caller, this.getMessages().getErrors().getCallerInDuel());
        }
        else if (exception instanceof CallerInCombatException) {
            AdventureExtensionsKt.sendChatMiniMessage(caller, this.getMessages().getErrors().getCallerInCombat());
        }
        else if (exception instanceof CallerAlreadyUsedRecallException) {
            AdventureExtensionsKt.sendChatMiniMessage(caller, this.getMessages().getErrors().getCallerAlreadyUsedRecall());
        }
        else if (exception instanceof WarAlreadyActiveException) {
            AdventureExtensionsKt.sendChatMiniMessage(caller, this.getMessages().getErrors().getWarAlreadyActive());
        }
        else if (exception instanceof WarNotActiveException) {
            AdventureExtensionsKt.sendChatMiniMessage(caller, this.getMessages().getErrors().getWarNotActive());
        }
        else if (exception instanceof WarOperationUnsupportedNowException) {
            AdventureExtensionsKt.sendChatMiniMessage(caller, this.getMessages().getErrors().getWarOperationUnsupportedNow());
        }
        else if (exception instanceof CallerNotWarMemberException) {
            AdventureExtensionsKt.sendChatMiniMessage(caller, this.getMessages().getErrors().getCallerNotWarMember());
        }
        else if (exception instanceof CallerIsWarMemberException) {
            AdventureExtensionsKt.sendChatMiniMessage(caller, this.getMessages().getErrors().getCallerIsWarMember());
        }
        else if (exception instanceof CallerClanNotWarMemberException) {
            AdventureExtensionsKt.sendChatMiniMessage(caller, this.getMessages().getErrors().getCallerClanNotWarMember());
        }
        else if (exception instanceof WarArenaNotReadyException) {
            AdventureExtensionsKt.sendChatMiniMessage(caller, this.getMessages().getErrors().getWarArenaNotReady());
        }
        else if (exception instanceof final CallerClanWarTeamIsTooSmallException ex3) {
            AdventureExtensionsKt.sendMessage(caller, this.getMessages().getErrors().getCallerClanWarTeamIsTooSmall(), new TagResolver[] { Formatter.number("current", (Number)ex3.getCurrentSize()), Formatter.number("min", (Number)ex3.getMinSize()) });
        }
        else if (exception instanceof final CallerClanAlreadySentQueryException ex2) {
            AdventureExtensionsKt.sendMessage(caller, this.getMessages().getErrors().getCallerClanAlreadySentQuery(), new TagResolver[] { (TagResolver)Placeholder.component("name", (ComponentLike)ex2.getTargetClanDisplayName()) });
        }
        else if (exception instanceof final ClanWarTargetClanHasTooFewOnlineWarriorsException ex) {
            AdventureExtensionsKt.sendMessage(caller, this.getMessages().getErrors().getClanWarTargetClanHasTooFewOnlineWarriors(), new TagResolver[] { (TagResolver)Placeholder.component("name", (ComponentLike)ex.getTargetClanDisplayName()), Formatter.number("online", (Number)ex.getOnlineWarriorsCount()), Formatter.number("min", (Number)ex.getMinTeamSize()) });
        }
        else if (exception instanceof ClanWarQueryCooldownException) {
            final String clanWarQueryCooldown = this.getMessages().getErrors().getClanWarQueryCooldown();
            final TagResolver[] array9 = { null };
            final int n9 = 0;
            final Duration between5 = Duration.between(Instant.now(), ((ClanWarQueryCooldownException)exception).getUnlockDate());
            Intrinsics.checkNotNullExpressionValue((Object)between5, "between(...)");
            final Duration duration5 = between5;
            array9[n9] = AdventureExtensionsKt.toPlaceholder-rnQQ1Ag$default(kotlin.time.Duration.plus-LRDsOJo(DurationKt.toDuration(duration5.getSeconds(), DurationUnit.SECONDS), DurationKt.toDuration(duration5.getNano(), DurationUnit.NANOSECONDS)), "duration", (ChronoUnit)null, (DurationFormat)null, 6, (Object)null);
            AdventureExtensionsKt.sendMessage(caller, clanWarQueryCooldown, array9);
        }
        else if (exception instanceof NoClanWithSuchIdException) {
            AdventureExtensionsKt.sendChatMiniMessage(caller, this.getMessages().getErrors().getNoClanWithSuchId());
        }
        else {
            if (!(exception instanceof NoSuchClanWarQueryException)) {
                AdventureExtensionsKt.sendChatMiniMessage(caller, this.getMessages().getErrors().getUnknownError());
                exception.printStackTrace();
                return false;
            }
            AdventureExtensionsKt.sendChatMiniMessage(caller, this.getMessages().getErrors().getNoSuchClanWarQuery());
        }
        return true;
    }
    
    private final String extendTo(final String $this$extendTo, final int length) {
        return $this$extendTo + StringsKt.repeat((CharSequence)" ", length - $this$extendTo.length());
    }
    
    private final ComponentLike extendTo(final ComponentLike $this$extendTo, final int length) {
        final Component component = $this$extendTo.asComponent();
        Intrinsics.checkNotNullExpressionValue((Object)component, "asComponent(...)");
        final int requiredSpacesCount = length - ExtensionsKt.allContent(component).length();
        if (requiredSpacesCount < 1) {
            return $this$extendTo;
        }
        final ComponentBuilder append = ((TextComponent.Builder)Component.text().append($this$extendTo)).append((Component)Component.text(StringsKt.repeat((CharSequence)" ", requiredSpacesCount)));
        Intrinsics.checkNotNullExpressionValue((Object)append, "append(...)");
        return (ComponentLike)append;
    }
    
    private static final int maxFactionStringLength_delegate$lambda$2(final ViewService this$0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: checkcast       Ljava/lang/Iterable;
        //     6: astore_1       
        //     7: nop            
        //     8: iconst_0       
        //     9: istore_2        /* $i$f$map */
        //    10: aload_1         /* $this$map$iv */
        //    11: astore_3       
        //    12: new             Ljava/util/ArrayList;
        //    15: dup            
        //    16: aload_1         /* $this$map$iv */
        //    17: bipush          10
        //    19: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    22: invokespecial   java/util/ArrayList.<init>:(I)V
        //    25: checkcast       Ljava/util/Collection;
        //    28: astore          destination$iv$iv
        //    30: iconst_0       
        //    31: istore          $i$f$mapTo
        //    33: aload_3         /* $this$mapTo$iv$iv */
        //    34: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    39: astore          6
        //    41: aload           6
        //    43: invokeinterface java/util/Iterator.hasNext:()Z
        //    48: ifeq            95
        //    51: aload           6
        //    53: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    58: astore          item$iv$iv
        //    60: aload           destination$iv$iv
        //    62: aload           item$iv$iv
        //    64: checkcast       Lru/elementcraft/clans/model/Faction;
        //    67: astore          8
        //    69: astore          10
        //    71: iconst_0       
        //    72: istore          $i$a$-map-ViewService$maxFactionStringLength$2$1
        //    74: aload           it
        //    76: aload_0         /* this$0 */
        //    77: invokespecial   ru/elementcraft/clans/view/ViewService.getMessages:()Lru/elementcraft/clans/configuration/MessagesConfiguration;
        //    80: invokevirtual   ru/elementcraft/clans/model/Faction.translate:(Lru/elementcraft/clans/configuration/MessagesConfiguration;)Lnet/kyori/adventure/text/ComponentLike;
        //    83: aload           10
        //    85: swap           
        //    86: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    91: pop            
        //    92: goto            41
        //    95: aload           destination$iv$iv
        //    97: checkcast       Ljava/util/List;
        //   100: nop            
        //   101: checkcast       Ljava/lang/Iterable;
        //   104: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   109: astore_2       
        //   110: aload_2        
        //   111: invokeinterface java/util/Iterator.hasNext:()Z
        //   116: ifne            127
        //   119: new             Ljava/util/NoSuchElementException;
        //   122: dup            
        //   123: invokespecial   java/util/NoSuchElementException.<init>:()V
        //   126: athrow         
        //   127: aload_2        
        //   128: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   133: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   136: astore_3        /* it */
        //   137: iconst_0       
        //   138: istore          $i$a$-maxOf-ViewService$maxFactionStringLength$2$2
        //   140: aload_3         /* it */
        //   141: invokeinterface net/kyori/adventure/text/ComponentLike.asComponent:()Lnet/kyori/adventure/text/Component;
        //   146: dup            
        //   147: ldc_w           "asComponent(...)"
        //   150: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   153: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.allContent:(Lnet/kyori/adventure/text/Component;)Ljava/lang/String;
        //   156: invokevirtual   java/lang/String.length:()I
        //   159: istore_3        /* it */
        //   160: aload_2        
        //   161: invokeinterface java/util/Iterator.hasNext:()Z
        //   166: ifeq            217
        //   169: aload_2        
        //   170: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   175: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   178: astore          it
        //   180: iconst_0       
        //   181: istore          $i$a$-maxOf-ViewService$maxFactionStringLength$2$2
        //   183: aload           it
        //   185: invokeinterface net/kyori/adventure/text/ComponentLike.asComponent:()Lnet/kyori/adventure/text/Component;
        //   190: dup            
        //   191: ldc_w           "asComponent(...)"
        //   194: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   197: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.allContent:(Lnet/kyori/adventure/text/Component;)Ljava/lang/String;
        //   200: invokevirtual   java/lang/String.length:()I
        //   203: istore          null
        //   205: iload_3        
        //   206: iload           4
        //   208: if_icmpge       160
        //   211: iload           4
        //   213: istore_3       
        //   214: goto            160
        //   217: iload_3        
        //   218: ireturn        
        //    MethodParameters:
        //  Name    Flags      
        //  ------  ---------
        //  this$0  SYNTHETIC
        //    StackMapTable: 00 05 FF 00 29 00 07 07 00 02 07 03 4C 01 07 03 4C 07 03 59 01 07 03 5F 00 00 35 FF 00 1F 00 07 07 00 02 07 03 4C 07 03 5F 07 03 4C 07 03 59 01 07 03 5F 00 00 FF 00 20 00 07 07 00 02 07 03 4C 07 03 5F 01 01 01 07 03 5F 00 00 38
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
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
    
    private static final int maxClanNameLength_delegate$lambda$3(final ViewService this$0) {
        return ((Configuration)this$0.configurationProvider.get()).getClanNameLengthMax();
    }
}
