// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.controller;

import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import ru.elementcraft.clans.model.Faction;
import ru.elementcraft.clans.model.entity.ClanData;
import ru.elementcraft.clans.model.entity.PlayerData;
import java.util.UUID;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import kotlin.jvm.functions.Function1;
import ru.elementcraft.commons.paper.adventure.AdventureExtensionsKt;
import net.kyori.adventure.text.minimessage.MiniMessage;
import ru.elementcraft.commons.paper.ExtensionsKt;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import net.kyori.adventure.text.ComponentLike;
import org.jetbrains.annotations.Nullable;
import org.bukkit.OfflinePlayer;
import me.lucko.helper.terminable.TerminableConsumer;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import java.util.regex.Pattern;
import ru.elementcraft.clans.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import me.lucko.helper.terminable.module.TerminableModule;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000J
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0002\b\u0004
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020	¢\u0006\u0004\b
                                                   \u0010\u000bJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0015H\u0016J\b\u0010\u0017\u001a\u00020\u0015H\u0016J\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u0015H\u0016J\u0016\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u0015R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\b\u001a\u00020	X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0016\u0010\f\u001a
                                                    \u000e*\u0004\u0018\u00010\r0\rX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0016\u0010\u000f\u001a
                                                    \u000e*\u0004\u0018\u00010\r0\rX\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\u001e""" }, d2 = { "Lru/elementcraft/clans/controller/PlaceholderService;", "Lme/clip/placeholderapi/expansion/PlaceholderExpansion;", "Lme/lucko/helper/terminable/module/TerminableModule;", "dataService", "Lru/elementcraft/clans/controller/DataService;", "config", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/clans/configuration/Configuration;", "clanController", "Lru/elementcraft/clans/controller/ClanController;", "<init>", "(Lru/elementcraft/clans/controller/DataService;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/clans/controller/ClanController;)V", "playerSelfClanDisplayName", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "playerSelfClanNonEmptyDisplayName", "setup", "", "consumer", "Lme/lucko/helper/terminable/TerminableConsumer;", "getIdentifier", "", "getAuthor", "getVersion", "onRequest", "player", "Lorg/bukkit/OfflinePlayer;", "params", "getClanDisplay", "ifNone", "element-clans" })
public final class PlaceholderService extends PlaceholderExpansion implements TerminableModule
{
    @NotNull
    private final DataService dataService;
    @NotNull
    private final ConfigurationProvider<Configuration> config;
    @NotNull
    private final ClanController clanController;
    private final Pattern playerSelfClanDisplayName;
    private final Pattern playerSelfClanNonEmptyDisplayName;
    
    @Inject
    public PlaceholderService(@NotNull final DataService dataService, @NotNull final ConfigurationProvider<Configuration> config, @NotNull final ClanController clanController) {
        Intrinsics.checkNotNullParameter((Object)dataService, "dataService");
        Intrinsics.checkNotNullParameter((Object)config, "config");
        Intrinsics.checkNotNullParameter((Object)clanController, "clanController");
        this.dataService = dataService;
        this.config = config;
        this.clanController = clanController;
        this.playerSelfClanDisplayName = Pattern.compile("player__clan_displayname");
        this.playerSelfClanNonEmptyDisplayName = Pattern.compile("player__clan_displayname_nonempty");
    }
    
    public void setup(@NotNull final TerminableConsumer consumer) {
        Intrinsics.checkNotNullParameter((Object)consumer, "consumer");
        this.register();
    }
    
    @NotNull
    public String getIdentifier() {
        return "elementclans";
    }
    
    @NotNull
    public String getAuthor() {
        return "\u0411\u0430\u0440\u043e\u043d\u0435\u0441\u0441\u043a\u0430 <3";
    }
    
    @NotNull
    public String getVersion() {
        return "";
    }
    
    @Nullable
    public String onRequest(@Nullable final OfflinePlayer player, @NotNull final String params) {
        Intrinsics.checkNotNullParameter((Object)params, "params");
        if (player != null) {
            if (this.playerSelfClanNonEmptyDisplayName.matcher(params).matches()) {
                return this.getClanDisplay(player, AdventureExtensionsKt.legacy((ComponentLike)ExtensionsKt.parseMiniMessage$default(((Configuration)this.config.get()).getPlaceholderClanEmpty(), new TagResolver[0], (MiniMessage)null, 2, (Object)null)));
            }
            if (this.playerSelfClanDisplayName.matcher(params).matches()) {
                return this.getClanDisplay(player, "");
            }
        }
        return super.onRequest(player, params);
    }
    
    @NotNull
    public final String getClanDisplay(@NotNull final OfflinePlayer player, @NotNull final String ifNone) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)ifNone, "ifNone");
        final Configuration.FactionPlaceholders factionPlaceholdersConfig = ((Configuration)this.config.get()).getFactionPlaceholders();
        return this.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ? extends String>)PlaceholderService::getClanDisplay$lambda$0);
    }
    
    private static final String getClanDisplay$lambda$0(final OfflinePlayer $player, final String $ifNone, final PlaceholderService this$0, final Configuration.FactionPlaceholders $factionPlaceholdersConfig, final DataService.ReadSession $this$read) {
        Intrinsics.checkNotNullParameter((Object)$this$read, "$this$read");
        final UUID uniqueId = $player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final PlayerData playerData = $this$read.player(uniqueId);
        final ClanData clan2 = playerData.getClan();
        if (clan2 == null) {
            return $ifNone;
        }
        final ClanData clan = clan2;
        final Faction faction2 = clan.getFaction();
        Intrinsics.checkNotNull((Object)faction2);
        final Faction faction = faction2;
        final boolean isLeader = Intrinsics.areEqual((Object)this$0.clanController.getCachedFactionLeaderClanId(faction), (Object)clan.getId());
        Component component;
        if (isLeader) {
            final String placeholderClanDisplayNameFormat = ((Configuration)this$0.config.get()).getPlaceholderClanDisplayNameFormat();
            final TagResolver[] array2;
            final TagResolver[] array = array2 = new TagResolver[3];
            final int n = 0;
            final String s = "clan_display_name";
            final Component displayName = clan.getDisplayName();
            Intrinsics.checkNotNull((Object)displayName);
            array2[n] = (TagResolver)Placeholder.component(s, (ComponentLike)displayName);
            final TagResolver[] array3 = array;
            final int n2 = 1;
            final String s2 = "star";
            final ComponentWrapper value = ((Configuration)this$0.config.get()).getPlaceholderClanStarFormat().get(faction);
            Intrinsics.checkNotNull((Object)value);
            array3[n2] = (TagResolver)Placeholder.component(s2, (ComponentLike)value);
            final TagResolver[] array4 = array;
            final int n3 = 2;
            final String s3 = "faction";
            final ComponentWrapper value2 = $factionPlaceholdersConfig.getLeader().get(faction);
            Intrinsics.checkNotNull((Object)value2);
            array4[n3] = (TagResolver)Placeholder.component(s3, (ComponentLike)value2);
            component = ExtensionsKt.parseMiniMessage$default(placeholderClanDisplayNameFormat, array, (MiniMessage)null, 2, (Object)null);
        }
        else {
            final String placeholderClanDisplayNameFormat2 = ((Configuration)this$0.config.get()).getPlaceholderClanDisplayNameFormat();
            final TagResolver[] array6;
            final TagResolver[] array5 = array6 = new TagResolver[3];
            final int n4 = 0;
            final String s4 = "clan_display_name";
            final Component displayName2 = clan.getDisplayName();
            Intrinsics.checkNotNull((Object)displayName2);
            array6[n4] = (TagResolver)Placeholder.component(s4, (ComponentLike)displayName2);
            array5[1] = (TagResolver)Placeholder.component("star", (ComponentLike)Component.text());
            final TagResolver[] array7 = array5;
            final int n5 = 2;
            final String s5 = "faction";
            final ComponentWrapper value3 = $factionPlaceholdersConfig.getNormal().get(faction);
            Intrinsics.checkNotNull((Object)value3);
            array7[n5] = (TagResolver)Placeholder.component(s5, (ComponentLike)value3);
            component = ExtensionsKt.parseMiniMessage$default(placeholderClanDisplayNameFormat2, array5, (MiniMessage)null, 2, (Object)null);
        }
        return AdventureExtensionsKt.legacy((ComponentLike)component);
    }
}
