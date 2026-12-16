// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.configuration;

import ru.elementcraft.clans.model.Faction;
import org.jetbrains.annotations.Nullable;
import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import java.util.Map;
import java.util.Set;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapperKt;
import ru.elementcraft.commons.paper.adventure.AdventureExtensionsKt;
import net.kyori.adventure.text.ComponentLike;
import org.bukkit.inventory.ItemStack;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import java.util.List;
import ru.elementcraft.commons.paper.configuration.configurate.type.MenuTemplate;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000^
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0006
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0005
                                                   \u0002\u0010\u000e
                                                   \u0002\b\u0005
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0010 
                                                   \u0002\b\u0004
                                                   \u0002\u0018\u0002
                                                   \u0002\b/
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0002\b#
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001:\u0003}~\u007fB\u00d5\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010	\u001a\u00020\u0006\u0012\b\b\u0002\u0010
                                                   \u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\r\u0012\b\b\u0002\u0010\u0011\u001a\u00020\r\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0019\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u001b\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001b\u0012\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u001e\u0012\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030\u001e\u0012\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00030\u001e\u0012\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00030\u001e\u0012\b\b\u0002\u0010"\u001a\u00020#\u0012\b\b\u0002\u0010$\u001a\u00020\r\u0012\b\b\u0002\u0010%\u001a\u00020\r\u0012\b\b\u0002\u0010&\u001a\u00020\r\u0012\b\b\u0002\u0010'\u001a\u00020\r\u0012\b\b\u0002\u0010(\u001a\u00020\r¢\u0006\u0004\b)\u0010*J\u0016\u0010R\u001a\u00020S2\u0006\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020UJ\u0016\u0010W\u001a\u00020S2\u0006\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020UJ	\u0010X\u001a\u00020\u0003H\u00c6\u0003J	\u0010Y\u001a\u00020\u0003H\u00c6\u0003J	\u0010Z\u001a\u00020\u0006H\u00c6\u0003J	\u0010[\u001a\u00020\u0006H\u00c6\u0003J	\u0010\\u001a\u00020\u0006H\u00c6\u0003J	\u0010]\u001a\u00020\u0006H\u00c6\u0003J	\u0010^\u001a\u00020\u0006H\u00c6\u0003J	\u0010_\u001a\u00020\u0006H\u00c6\u0003J	\u0010`\u001a\u00020\rH\u00c6\u0003J	\u0010a\u001a\u00020\rH\u00c6\u0003J	\u0010b\u001a\u00020\rH\u00c6\u0003J	\u0010c\u001a\u00020\rH\u00c6\u0003J	\u0010d\u001a\u00020\rH\u00c6\u0003J	\u0010e\u001a\u00020\u0013H\u00c6\u0003J	\u0010f\u001a\u00020\u0013H\u00c6\u0003J	\u0010g\u001a\u00020\u0013H\u00c6\u0003J	\u0010h\u001a\u00020\u0013H\u00c6\u0003J	\u0010i\u001a\u00020\u0013H\u00c6\u0003J	\u0010j\u001a\u00020\u0019H\u00c6\u0003J	\u0010k\u001a\u00020\u001bH\u00c6\u0003J	\u0010l\u001a\u00020\u001bH\u00c6\u0003J\u000f\u0010m\u001a\b\u0012\u0004\u0012\u00020\u00030\u001eH\u00c6\u0003J\u000f\u0010n\u001a\b\u0012\u0004\u0012\u00020\u00030\u001eH\u00c6\u0003J\u000f\u0010o\u001a\b\u0012\u0004\u0012\u00020\u00030\u001eH\u00c6\u0003J\u000f\u0010p\u001a\b\u0012\u0004\u0012\u00020\u00030\u001eH\u00c6\u0003J	\u0010q\u001a\u00020#H\u00c6\u0003J	\u0010r\u001a\u00020\rH\u00c6\u0003J	\u0010s\u001a\u00020\rH\u00c6\u0003J	\u0010t\u001a\u00020\rH\u00c6\u0003J	\u0010u\u001a\u00020\rH\u00c6\u0003J	\u0010v\u001a\u00020\rH\u00c6\u0003J\u00d7\u0002\u0010w\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010	\u001a\u00020\u00062\b\b\u0002\u0010
                                                   \u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\r2\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00132\b\b\u0002\u0010\u0017\u001a\u00020\u00132\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u001e2\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030\u001e2\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00030\u001e2\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00030\u001e2\b\b\u0002\u0010"\u001a\u00020#2\b\b\u0002\u0010$\u001a\u00020\r2\b\b\u0002\u0010%\u001a\u00020\r2\b\b\u0002\u0010&\u001a\u00020\r2\b\b\u0002\u0010'\u001a\u00020\r2\b\b\u0002\u0010(\u001a\u00020\rH\u00c6\u0001J\u0013\u0010x\u001a\u00020y2\b\u0010z\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010{\u001a\u00020UH\u00d6\u0001J	\u0010|\u001a\u00020\u0013H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b+\u0010,R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b-\u0010,R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b
                                                   \u0000\u001a\u0004\b.\u0010/R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b
                                                   \u0000\u001a\u0004\b0\u0010/R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b
                                                   \u0000\u001a\u0004\b1\u0010/R\u0011\u0010	\u001a\u00020\u0006¢\u0006\b
                                                   \u0000\u001a\u0004\b2\u0010/R\u0011\u0010
                                                   \u001a\u00020\u0006¢\u0006\b
                                                   \u0000\u001a\u0004\b3\u0010/R\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b
                                                   \u0000\u001a\u0004\b4\u0010/R\u0011\u0010\f\u001a\u00020\r¢\u0006\b
                                                   \u0000\u001a\u0004\b5\u00106R\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b
                                                   \u0000\u001a\u0004\b7\u00106R\u0011\u0010\u000f\u001a\u00020\r¢\u0006\b
                                                   \u0000\u001a\u0004\b8\u00106R\u0011\u0010\u0010\u001a\u00020\r¢\u0006\b
                                                   \u0000\u001a\u0004\b9\u00106R\u0011\u0010\u0011\u001a\u00020\r¢\u0006\b
                                                   \u0000\u001a\u0004\b:\u00106R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b
                                                   \u0000\u001a\u0004\b;\u0010<R\u0011\u0010\u0014\u001a\u00020\u0013¢\u0006\b
                                                   \u0000\u001a\u0004\b=\u0010<R\u0011\u0010\u0015\u001a\u00020\u0013¢\u0006\b
                                                   \u0000\u001a\u0004\b>\u0010<R\u0011\u0010\u0016\u001a\u00020\u0013¢\u0006\b
                                                   \u0000\u001a\u0004\b?\u0010<R\u0011\u0010\u0017\u001a\u00020\u0013¢\u0006\b
                                                   \u0000\u001a\u0004\b@\u0010<R\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b
                                                   \u0000\u001a\u0004\bA\u0010BR\u0011\u0010\u001a\u001a\u00020\u001b¢\u0006\b
                                                   \u0000\u001a\u0004\bC\u0010DR\u0011\u0010\u001c\u001a\u00020\u001b¢\u0006\b
                                                   \u0000\u001a\u0004\bE\u0010DR\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u001e¢\u0006\b
                                                   \u0000\u001a\u0004\bF\u0010GR\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030\u001e¢\u0006\b
                                                   \u0000\u001a\u0004\bH\u0010GR\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00030\u001e¢\u0006\b
                                                   \u0000\u001a\u0004\bI\u0010GR\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00030\u001e¢\u0006\b
                                                   \u0000\u001a\u0004\bJ\u0010GR\u0011\u0010"\u001a\u00020#¢\u0006\b
                                                   \u0000\u001a\u0004\bK\u0010LR\u0011\u0010$\u001a\u00020\r¢\u0006\b
                                                   \u0000\u001a\u0004\bM\u00106R\u0011\u0010%\u001a\u00020\r¢\u0006\b
                                                   \u0000\u001a\u0004\bN\u00106R\u0011\u0010&\u001a\u00020\r¢\u0006\b
                                                   \u0000\u001a\u0004\bO\u00106R\u0011\u0010'\u001a\u00020\r¢\u0006\b
                                                   \u0000\u001a\u0004\bP\u00106R\u0011\u0010(\u001a\u00020\r¢\u0006\b
                                                   \u0000\u001a\u0004\bQ\u00106¨\u0006\u0080\u0001""" }, d2 = { "Lru/elementcraft/clans/configuration/MenusConfiguration;", "", "clanChestTitleWrite", "Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "clanChestTitleRead", "loadingButton", "Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;", "accessRestrictedButton", "nextPageButtonYes", "nextPageButtonNo", "previousPageButtonYes", "previousPageButtonNo", "selectFaction", "Lru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate;", "factionLeaders", "clanMembers", "clanMemberControl", "confirmation", "confirmationTitleKick", "", "confirmationBuyLevel", "confirmationLeaveClan", "confirmationDisbandClan", "confirmationTransferClan", "clanBank", "Lru/elementcraft/clans/configuration/MenusConfiguration$ClanBankMenuConfiguration;", "exchange1", "Lru/elementcraft/clans/configuration/MenusConfiguration$ExchangeMenuConfiguration;", "exchange2", "clanPossibilitiesBuffsWater", "", "clanPossibilitiesBuffsAir", "clanPossibilitiesBuffsFire", "clanPossibilitiesBuffsEarth", "clanLevels", "Lru/elementcraft/clans/configuration/MenusConfiguration$ClanLevelsConfiguration;", "clanLeaderPanel", "clanPrefix", "withoutClan", "helpUpgrade", "helpLevels", "<init>", "(Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;Lru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate;Lru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate;Lru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate;Lru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate;Lru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lru/elementcraft/clans/configuration/MenusConfiguration$ClanBankMenuConfiguration;Lru/elementcraft/clans/configuration/MenusConfiguration$ExchangeMenuConfiguration;Lru/elementcraft/clans/configuration/MenusConfiguration$ExchangeMenuConfiguration;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lru/elementcraft/clans/configuration/MenusConfiguration$ClanLevelsConfiguration;Lru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate;Lru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate;Lru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate;Lru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate;Lru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate;)V", "getClanChestTitleWrite", "()Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "getClanChestTitleRead", "getLoadingButton", "()Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;", "getAccessRestrictedButton", "getNextPageButtonYes", "getNextPageButtonNo", "getPreviousPageButtonYes", "getPreviousPageButtonNo", "getSelectFaction", "()Lru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate;", "getFactionLeaders", "getClanMembers", "getClanMemberControl", "getConfirmation", "getConfirmationTitleKick", "()Ljava/lang/String;", "getConfirmationBuyLevel", "getConfirmationLeaveClan", "getConfirmationDisbandClan", "getConfirmationTransferClan", "getClanBank", "()Lru/elementcraft/clans/configuration/MenusConfiguration$ClanBankMenuConfiguration;", "getExchange1", "()Lru/elementcraft/clans/configuration/MenusConfiguration$ExchangeMenuConfiguration;", "getExchange2", "getClanPossibilitiesBuffsWater", "()Ljava/util/List;", "getClanPossibilitiesBuffsAir", "getClanPossibilitiesBuffsFire", "getClanPossibilitiesBuffsEarth", "getClanLevels", "()Lru/elementcraft/clans/configuration/MenusConfiguration$ClanLevelsConfiguration;", "getClanLeaderPanel", "getClanPrefix", "getWithoutClan", "getHelpUpgrade", "getHelpLevels", "createIconNext", "Lorg/bukkit/inventory/ItemStack;", "currentPage", "", "totalPages", "createIconPrevious", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "copy", "equals", "", "other", "hashCode", "toString", "ClanLevelsConfiguration", "ClanBankMenuConfiguration", "ExchangeMenuConfiguration", "element-clans" })
@SourceDebugExtension({ """
                        SMAP
                        MenusConfiguration.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 MenusConfiguration.kt
                        ru/elementcraft/clans/configuration/MenusConfiguration
                        + 2 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        *L
                        1#1,687:1
                        1557#2:688
                        1628#2,3:689
                        1557#2:692
                        1628#2,3:693
                        1557#2:696
                        1628#2,3:697
                        1557#2:700
                        1628#2,3:701
                        1557#2:704
                        1628#2,3:705
                        1557#2:708
                        1628#2,3:709
                        1557#2:712
                        1628#2,3:713
                        1557#2:716
                        1628#2,3:717
                        1557#2:720
                        1628#2,3:721
                        *S KotlinDebug
                        *F
                        + 1 MenusConfiguration.kt
                        ru/elementcraft/clans/configuration/MenusConfiguration
                        *L
                        106#1:688
                        106#1:689,3
                        119#1:692
                        119#1:693,3
                        126#1:696
                        126#1:697,3
                        133#1:700
                        133#1:701,3
                        140#1:704
                        140#1:705,3
                        175#1:708
                        175#1:709,3
                        233#1:712
                        233#1:713,3
                        470#1:716
                        470#1:717,3
                        480#1:720
                        480#1:721,3
                        *E
                        """ })
public final class MenusConfiguration
{
    @NotNull
    private final ComponentWrapper clanChestTitleWrite;
    @NotNull
    private final ComponentWrapper clanChestTitleRead;
    @NotNull
    private final ItemConfiguration loadingButton;
    @NotNull
    private final ItemConfiguration accessRestrictedButton;
    @NotNull
    private final ItemConfiguration nextPageButtonYes;
    @NotNull
    private final ItemConfiguration nextPageButtonNo;
    @NotNull
    private final ItemConfiguration previousPageButtonYes;
    @NotNull
    private final ItemConfiguration previousPageButtonNo;
    @NotNull
    private final MenuTemplate selectFaction;
    @NotNull
    private final MenuTemplate factionLeaders;
    @NotNull
    private final MenuTemplate clanMembers;
    @NotNull
    private final MenuTemplate clanMemberControl;
    @NotNull
    private final MenuTemplate confirmation;
    @NotNull
    private final String confirmationTitleKick;
    @NotNull
    private final String confirmationBuyLevel;
    @NotNull
    private final String confirmationLeaveClan;
    @NotNull
    private final String confirmationDisbandClan;
    @NotNull
    private final String confirmationTransferClan;
    @NotNull
    private final ClanBankMenuConfiguration clanBank;
    @NotNull
    private final ExchangeMenuConfiguration exchange1;
    @NotNull
    private final ExchangeMenuConfiguration exchange2;
    @NotNull
    private final List<ComponentWrapper> clanPossibilitiesBuffsWater;
    @NotNull
    private final List<ComponentWrapper> clanPossibilitiesBuffsAir;
    @NotNull
    private final List<ComponentWrapper> clanPossibilitiesBuffsFire;
    @NotNull
    private final List<ComponentWrapper> clanPossibilitiesBuffsEarth;
    @NotNull
    private final ClanLevelsConfiguration clanLevels;
    @NotNull
    private final MenuTemplate clanLeaderPanel;
    @NotNull
    private final MenuTemplate clanPrefix;
    @NotNull
    private final MenuTemplate withoutClan;
    @NotNull
    private final MenuTemplate helpUpgrade;
    @NotNull
    private final MenuTemplate helpLevels;
    
    public MenusConfiguration(@NotNull final ComponentWrapper clanChestTitleWrite, @NotNull final ComponentWrapper clanChestTitleRead, @NotNull final ItemConfiguration loadingButton, @NotNull final ItemConfiguration accessRestrictedButton, @NotNull final ItemConfiguration nextPageButtonYes, @NotNull final ItemConfiguration nextPageButtonNo, @NotNull final ItemConfiguration previousPageButtonYes, @NotNull final ItemConfiguration previousPageButtonNo, @NotNull final MenuTemplate selectFaction, @NotNull final MenuTemplate factionLeaders, @NotNull final MenuTemplate clanMembers, @NotNull final MenuTemplate clanMemberControl, @NotNull final MenuTemplate confirmation, @NotNull final String confirmationTitleKick, @NotNull final String confirmationBuyLevel, @NotNull final String confirmationLeaveClan, @NotNull final String confirmationDisbandClan, @NotNull final String confirmationTransferClan, @NotNull final ClanBankMenuConfiguration clanBank, @NotNull final ExchangeMenuConfiguration exchange1, @NotNull final ExchangeMenuConfiguration exchange2, @NotNull final List<ComponentWrapper> clanPossibilitiesBuffsWater, @NotNull final List<ComponentWrapper> clanPossibilitiesBuffsAir, @NotNull final List<ComponentWrapper> clanPossibilitiesBuffsFire, @NotNull final List<ComponentWrapper> clanPossibilitiesBuffsEarth, @NotNull final ClanLevelsConfiguration clanLevels, @NotNull final MenuTemplate clanLeaderPanel, @NotNull final MenuTemplate clanPrefix, @NotNull final MenuTemplate withoutClan, @NotNull final MenuTemplate helpUpgrade, @NotNull final MenuTemplate helpLevels) {
        Intrinsics.checkNotNullParameter((Object)clanChestTitleWrite, "clanChestTitleWrite");
        Intrinsics.checkNotNullParameter((Object)clanChestTitleRead, "clanChestTitleRead");
        Intrinsics.checkNotNullParameter((Object)loadingButton, "loadingButton");
        Intrinsics.checkNotNullParameter((Object)accessRestrictedButton, "accessRestrictedButton");
        Intrinsics.checkNotNullParameter((Object)nextPageButtonYes, "nextPageButtonYes");
        Intrinsics.checkNotNullParameter((Object)nextPageButtonNo, "nextPageButtonNo");
        Intrinsics.checkNotNullParameter((Object)previousPageButtonYes, "previousPageButtonYes");
        Intrinsics.checkNotNullParameter((Object)previousPageButtonNo, "previousPageButtonNo");
        Intrinsics.checkNotNullParameter((Object)selectFaction, "selectFaction");
        Intrinsics.checkNotNullParameter((Object)factionLeaders, "factionLeaders");
        Intrinsics.checkNotNullParameter((Object)clanMembers, "clanMembers");
        Intrinsics.checkNotNullParameter((Object)clanMemberControl, "clanMemberControl");
        Intrinsics.checkNotNullParameter((Object)confirmation, "confirmation");
        Intrinsics.checkNotNullParameter((Object)confirmationTitleKick, "confirmationTitleKick");
        Intrinsics.checkNotNullParameter((Object)confirmationBuyLevel, "confirmationBuyLevel");
        Intrinsics.checkNotNullParameter((Object)confirmationLeaveClan, "confirmationLeaveClan");
        Intrinsics.checkNotNullParameter((Object)confirmationDisbandClan, "confirmationDisbandClan");
        Intrinsics.checkNotNullParameter((Object)confirmationTransferClan, "confirmationTransferClan");
        Intrinsics.checkNotNullParameter((Object)clanBank, "clanBank");
        Intrinsics.checkNotNullParameter((Object)exchange1, "exchange1");
        Intrinsics.checkNotNullParameter((Object)exchange2, "exchange2");
        Intrinsics.checkNotNullParameter((Object)clanPossibilitiesBuffsWater, "clanPossibilitiesBuffsWater");
        Intrinsics.checkNotNullParameter((Object)clanPossibilitiesBuffsAir, "clanPossibilitiesBuffsAir");
        Intrinsics.checkNotNullParameter((Object)clanPossibilitiesBuffsFire, "clanPossibilitiesBuffsFire");
        Intrinsics.checkNotNullParameter((Object)clanPossibilitiesBuffsEarth, "clanPossibilitiesBuffsEarth");
        Intrinsics.checkNotNullParameter((Object)clanLevels, "clanLevels");
        Intrinsics.checkNotNullParameter((Object)clanLeaderPanel, "clanLeaderPanel");
        Intrinsics.checkNotNullParameter((Object)clanPrefix, "clanPrefix");
        Intrinsics.checkNotNullParameter((Object)withoutClan, "withoutClan");
        Intrinsics.checkNotNullParameter((Object)helpUpgrade, "helpUpgrade");
        Intrinsics.checkNotNullParameter((Object)helpLevels, "helpLevels");
        this.clanChestTitleWrite = clanChestTitleWrite;
        this.clanChestTitleRead = clanChestTitleRead;
        this.loadingButton = loadingButton;
        this.accessRestrictedButton = accessRestrictedButton;
        this.nextPageButtonYes = nextPageButtonYes;
        this.nextPageButtonNo = nextPageButtonNo;
        this.previousPageButtonYes = previousPageButtonYes;
        this.previousPageButtonNo = previousPageButtonNo;
        this.selectFaction = selectFaction;
        this.factionLeaders = factionLeaders;
        this.clanMembers = clanMembers;
        this.clanMemberControl = clanMemberControl;
        this.confirmation = confirmation;
        this.confirmationTitleKick = confirmationTitleKick;
        this.confirmationBuyLevel = confirmationBuyLevel;
        this.confirmationLeaveClan = confirmationLeaveClan;
        this.confirmationDisbandClan = confirmationDisbandClan;
        this.confirmationTransferClan = confirmationTransferClan;
        this.clanBank = clanBank;
        this.exchange1 = exchange1;
        this.exchange2 = exchange2;
        this.clanPossibilitiesBuffsWater = clanPossibilitiesBuffsWater;
        this.clanPossibilitiesBuffsAir = clanPossibilitiesBuffsAir;
        this.clanPossibilitiesBuffsFire = clanPossibilitiesBuffsFire;
        this.clanPossibilitiesBuffsEarth = clanPossibilitiesBuffsEarth;
        this.clanLevels = clanLevels;
        this.clanLeaderPanel = clanLeaderPanel;
        this.clanPrefix = clanPrefix;
        this.withoutClan = withoutClan;
        this.helpUpgrade = helpUpgrade;
        this.helpLevels = helpLevels;
    }
    
    @NotNull
    public final ComponentWrapper getClanChestTitleWrite() {
        return this.clanChestTitleWrite;
    }
    
    @NotNull
    public final ComponentWrapper getClanChestTitleRead() {
        return this.clanChestTitleRead;
    }
    
    @NotNull
    public final ItemConfiguration getLoadingButton() {
        return this.loadingButton;
    }
    
    @NotNull
    public final ItemConfiguration getAccessRestrictedButton() {
        return this.accessRestrictedButton;
    }
    
    @NotNull
    public final ItemConfiguration getNextPageButtonYes() {
        return this.nextPageButtonYes;
    }
    
    @NotNull
    public final ItemConfiguration getNextPageButtonNo() {
        return this.nextPageButtonNo;
    }
    
    @NotNull
    public final ItemConfiguration getPreviousPageButtonYes() {
        return this.previousPageButtonYes;
    }
    
    @NotNull
    public final ItemConfiguration getPreviousPageButtonNo() {
        return this.previousPageButtonNo;
    }
    
    @NotNull
    public final MenuTemplate getSelectFaction() {
        return this.selectFaction;
    }
    
    @NotNull
    public final MenuTemplate getFactionLeaders() {
        return this.factionLeaders;
    }
    
    @NotNull
    public final MenuTemplate getClanMembers() {
        return this.clanMembers;
    }
    
    @NotNull
    public final MenuTemplate getClanMemberControl() {
        return this.clanMemberControl;
    }
    
    @NotNull
    public final MenuTemplate getConfirmation() {
        return this.confirmation;
    }
    
    @NotNull
    public final String getConfirmationTitleKick() {
        return this.confirmationTitleKick;
    }
    
    @NotNull
    public final String getConfirmationBuyLevel() {
        return this.confirmationBuyLevel;
    }
    
    @NotNull
    public final String getConfirmationLeaveClan() {
        return this.confirmationLeaveClan;
    }
    
    @NotNull
    public final String getConfirmationDisbandClan() {
        return this.confirmationDisbandClan;
    }
    
    @NotNull
    public final String getConfirmationTransferClan() {
        return this.confirmationTransferClan;
    }
    
    @NotNull
    public final ClanBankMenuConfiguration getClanBank() {
        return this.clanBank;
    }
    
    @NotNull
    public final ExchangeMenuConfiguration getExchange1() {
        return this.exchange1;
    }
    
    @NotNull
    public final ExchangeMenuConfiguration getExchange2() {
        return this.exchange2;
    }
    
    @NotNull
    public final List<ComponentWrapper> getClanPossibilitiesBuffsWater() {
        return this.clanPossibilitiesBuffsWater;
    }
    
    @NotNull
    public final List<ComponentWrapper> getClanPossibilitiesBuffsAir() {
        return this.clanPossibilitiesBuffsAir;
    }
    
    @NotNull
    public final List<ComponentWrapper> getClanPossibilitiesBuffsFire() {
        return this.clanPossibilitiesBuffsFire;
    }
    
    @NotNull
    public final List<ComponentWrapper> getClanPossibilitiesBuffsEarth() {
        return this.clanPossibilitiesBuffsEarth;
    }
    
    @NotNull
    public final ClanLevelsConfiguration getClanLevels() {
        return this.clanLevels;
    }
    
    @NotNull
    public final MenuTemplate getClanLeaderPanel() {
        return this.clanLeaderPanel;
    }
    
    @NotNull
    public final MenuTemplate getClanPrefix() {
        return this.clanPrefix;
    }
    
    @NotNull
    public final MenuTemplate getWithoutClan() {
        return this.withoutClan;
    }
    
    @NotNull
    public final MenuTemplate getHelpUpgrade() {
        return this.helpUpgrade;
    }
    
    @NotNull
    public final MenuTemplate getHelpLevels() {
        return this.helpLevels;
    }
    
    @NotNull
    public final ItemStack createIconNext(final int currentPage, final int totalPages) {
        final ItemConfiguration itemConfiguration;
        final ItemConfiguration template = itemConfiguration = ((currentPage >= totalPages) ? this.nextPageButtonNo : this.nextPageButtonYes);
        final Material material = null;
        final int n = 0;
        final ComponentWrapper displayName = template.getDisplayName();
        if (displayName != null) {
            final Component replace = AdventureExtensionsKt.replace((ComponentLike)displayName, "%current_page%", String.valueOf(currentPage));
            if (replace != null) {
                final Component replace2 = AdventureExtensionsKt.replace((ComponentLike)replace, "%total_pages%", String.valueOf(totalPages));
                if (replace2 != null) {
                    final ComponentWrapper wrap = ComponentWrapperKt.wrap((ComponentLike)replace2);
                    return ItemConfiguration.copy$default(itemConfiguration, material, n, wrap, (List)null, (Set)null, (Map)null, (String)null, (Short)null, (Map)null, 507, (Object)null).toItem();
                }
            }
        }
        final ComponentWrapper wrap = null;
        return ItemConfiguration.copy$default(itemConfiguration, material, n, wrap, (List)null, (Set)null, (Map)null, (String)null, (Short)null, (Map)null, 507, (Object)null).toItem();
    }
    
    @NotNull
    public final ItemStack createIconPrevious(final int currentPage, final int totalPages) {
        final ItemConfiguration itemConfiguration;
        final ItemConfiguration template = itemConfiguration = ((currentPage >= totalPages) ? this.previousPageButtonNo : this.previousPageButtonYes);
        final Material material = null;
        final int n = 0;
        final ComponentWrapper displayName = template.getDisplayName();
        if (displayName != null) {
            final Component replace = AdventureExtensionsKt.replace((ComponentLike)displayName, "%current_page%", String.valueOf(currentPage));
            if (replace != null) {
                final Component replace2 = AdventureExtensionsKt.replace((ComponentLike)replace, "%total_pages%", String.valueOf(totalPages));
                if (replace2 != null) {
                    final ComponentWrapper wrap = ComponentWrapperKt.wrap((ComponentLike)replace2);
                    return ItemConfiguration.copy$default(itemConfiguration, material, n, wrap, (List)null, (Set)null, (Map)null, (String)null, (Short)null, (Map)null, 507, (Object)null).toItem();
                }
            }
        }
        final ComponentWrapper wrap = null;
        return ItemConfiguration.copy$default(itemConfiguration, material, n, wrap, (List)null, (Set)null, (Map)null, (String)null, (Short)null, (Map)null, 507, (Object)null).toItem();
    }
    
    @NotNull
    public final ComponentWrapper component1() {
        return this.clanChestTitleWrite;
    }
    
    @NotNull
    public final ComponentWrapper component2() {
        return this.clanChestTitleRead;
    }
    
    @NotNull
    public final ItemConfiguration component3() {
        return this.loadingButton;
    }
    
    @NotNull
    public final ItemConfiguration component4() {
        return this.accessRestrictedButton;
    }
    
    @NotNull
    public final ItemConfiguration component5() {
        return this.nextPageButtonYes;
    }
    
    @NotNull
    public final ItemConfiguration component6() {
        return this.nextPageButtonNo;
    }
    
    @NotNull
    public final ItemConfiguration component7() {
        return this.previousPageButtonYes;
    }
    
    @NotNull
    public final ItemConfiguration component8() {
        return this.previousPageButtonNo;
    }
    
    @NotNull
    public final MenuTemplate component9() {
        return this.selectFaction;
    }
    
    @NotNull
    public final MenuTemplate component10() {
        return this.factionLeaders;
    }
    
    @NotNull
    public final MenuTemplate component11() {
        return this.clanMembers;
    }
    
    @NotNull
    public final MenuTemplate component12() {
        return this.clanMemberControl;
    }
    
    @NotNull
    public final MenuTemplate component13() {
        return this.confirmation;
    }
    
    @NotNull
    public final String component14() {
        return this.confirmationTitleKick;
    }
    
    @NotNull
    public final String component15() {
        return this.confirmationBuyLevel;
    }
    
    @NotNull
    public final String component16() {
        return this.confirmationLeaveClan;
    }
    
    @NotNull
    public final String component17() {
        return this.confirmationDisbandClan;
    }
    
    @NotNull
    public final String component18() {
        return this.confirmationTransferClan;
    }
    
    @NotNull
    public final ClanBankMenuConfiguration component19() {
        return this.clanBank;
    }
    
    @NotNull
    public final ExchangeMenuConfiguration component20() {
        return this.exchange1;
    }
    
    @NotNull
    public final ExchangeMenuConfiguration component21() {
        return this.exchange2;
    }
    
    @NotNull
    public final List<ComponentWrapper> component22() {
        return this.clanPossibilitiesBuffsWater;
    }
    
    @NotNull
    public final List<ComponentWrapper> component23() {
        return this.clanPossibilitiesBuffsAir;
    }
    
    @NotNull
    public final List<ComponentWrapper> component24() {
        return this.clanPossibilitiesBuffsFire;
    }
    
    @NotNull
    public final List<ComponentWrapper> component25() {
        return this.clanPossibilitiesBuffsEarth;
    }
    
    @NotNull
    public final ClanLevelsConfiguration component26() {
        return this.clanLevels;
    }
    
    @NotNull
    public final MenuTemplate component27() {
        return this.clanLeaderPanel;
    }
    
    @NotNull
    public final MenuTemplate component28() {
        return this.clanPrefix;
    }
    
    @NotNull
    public final MenuTemplate component29() {
        return this.withoutClan;
    }
    
    @NotNull
    public final MenuTemplate component30() {
        return this.helpUpgrade;
    }
    
    @NotNull
    public final MenuTemplate component31() {
        return this.helpLevels;
    }
    
    @NotNull
    public final MenusConfiguration copy(@NotNull final ComponentWrapper clanChestTitleWrite, @NotNull final ComponentWrapper clanChestTitleRead, @NotNull final ItemConfiguration loadingButton, @NotNull final ItemConfiguration accessRestrictedButton, @NotNull final ItemConfiguration nextPageButtonYes, @NotNull final ItemConfiguration nextPageButtonNo, @NotNull final ItemConfiguration previousPageButtonYes, @NotNull final ItemConfiguration previousPageButtonNo, @NotNull final MenuTemplate selectFaction, @NotNull final MenuTemplate factionLeaders, @NotNull final MenuTemplate clanMembers, @NotNull final MenuTemplate clanMemberControl, @NotNull final MenuTemplate confirmation, @NotNull final String confirmationTitleKick, @NotNull final String confirmationBuyLevel, @NotNull final String confirmationLeaveClan, @NotNull final String confirmationDisbandClan, @NotNull final String confirmationTransferClan, @NotNull final ClanBankMenuConfiguration clanBank, @NotNull final ExchangeMenuConfiguration exchange1, @NotNull final ExchangeMenuConfiguration exchange2, @NotNull final List<ComponentWrapper> clanPossibilitiesBuffsWater, @NotNull final List<ComponentWrapper> clanPossibilitiesBuffsAir, @NotNull final List<ComponentWrapper> clanPossibilitiesBuffsFire, @NotNull final List<ComponentWrapper> clanPossibilitiesBuffsEarth, @NotNull final ClanLevelsConfiguration clanLevels, @NotNull final MenuTemplate clanLeaderPanel, @NotNull final MenuTemplate clanPrefix, @NotNull final MenuTemplate withoutClan, @NotNull final MenuTemplate helpUpgrade, @NotNull final MenuTemplate helpLevels) {
        Intrinsics.checkNotNullParameter((Object)clanChestTitleWrite, "clanChestTitleWrite");
        Intrinsics.checkNotNullParameter((Object)clanChestTitleRead, "clanChestTitleRead");
        Intrinsics.checkNotNullParameter((Object)loadingButton, "loadingButton");
        Intrinsics.checkNotNullParameter((Object)accessRestrictedButton, "accessRestrictedButton");
        Intrinsics.checkNotNullParameter((Object)nextPageButtonYes, "nextPageButtonYes");
        Intrinsics.checkNotNullParameter((Object)nextPageButtonNo, "nextPageButtonNo");
        Intrinsics.checkNotNullParameter((Object)previousPageButtonYes, "previousPageButtonYes");
        Intrinsics.checkNotNullParameter((Object)previousPageButtonNo, "previousPageButtonNo");
        Intrinsics.checkNotNullParameter((Object)selectFaction, "selectFaction");
        Intrinsics.checkNotNullParameter((Object)factionLeaders, "factionLeaders");
        Intrinsics.checkNotNullParameter((Object)clanMembers, "clanMembers");
        Intrinsics.checkNotNullParameter((Object)clanMemberControl, "clanMemberControl");
        Intrinsics.checkNotNullParameter((Object)confirmation, "confirmation");
        Intrinsics.checkNotNullParameter((Object)confirmationTitleKick, "confirmationTitleKick");
        Intrinsics.checkNotNullParameter((Object)confirmationBuyLevel, "confirmationBuyLevel");
        Intrinsics.checkNotNullParameter((Object)confirmationLeaveClan, "confirmationLeaveClan");
        Intrinsics.checkNotNullParameter((Object)confirmationDisbandClan, "confirmationDisbandClan");
        Intrinsics.checkNotNullParameter((Object)confirmationTransferClan, "confirmationTransferClan");
        Intrinsics.checkNotNullParameter((Object)clanBank, "clanBank");
        Intrinsics.checkNotNullParameter((Object)exchange1, "exchange1");
        Intrinsics.checkNotNullParameter((Object)exchange2, "exchange2");
        Intrinsics.checkNotNullParameter((Object)clanPossibilitiesBuffsWater, "clanPossibilitiesBuffsWater");
        Intrinsics.checkNotNullParameter((Object)clanPossibilitiesBuffsAir, "clanPossibilitiesBuffsAir");
        Intrinsics.checkNotNullParameter((Object)clanPossibilitiesBuffsFire, "clanPossibilitiesBuffsFire");
        Intrinsics.checkNotNullParameter((Object)clanPossibilitiesBuffsEarth, "clanPossibilitiesBuffsEarth");
        Intrinsics.checkNotNullParameter((Object)clanLevels, "clanLevels");
        Intrinsics.checkNotNullParameter((Object)clanLeaderPanel, "clanLeaderPanel");
        Intrinsics.checkNotNullParameter((Object)clanPrefix, "clanPrefix");
        Intrinsics.checkNotNullParameter((Object)withoutClan, "withoutClan");
        Intrinsics.checkNotNullParameter((Object)helpUpgrade, "helpUpgrade");
        Intrinsics.checkNotNullParameter((Object)helpLevels, "helpLevels");
        return new MenusConfiguration(clanChestTitleWrite, clanChestTitleRead, loadingButton, accessRestrictedButton, nextPageButtonYes, nextPageButtonNo, previousPageButtonYes, previousPageButtonNo, selectFaction, factionLeaders, clanMembers, clanMemberControl, confirmation, confirmationTitleKick, confirmationBuyLevel, confirmationLeaveClan, confirmationDisbandClan, confirmationTransferClan, clanBank, exchange1, exchange2, clanPossibilitiesBuffsWater, clanPossibilitiesBuffsAir, clanPossibilitiesBuffsFire, clanPossibilitiesBuffsEarth, clanLevels, clanLeaderPanel, clanPrefix, withoutClan, helpUpgrade, helpLevels);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "MenusConfiguration(clanChestTitleWrite=" + this.clanChestTitleWrite + ", clanChestTitleRead=" + this.clanChestTitleRead + ", loadingButton=" + this.loadingButton + ", accessRestrictedButton=" + this.accessRestrictedButton + ", nextPageButtonYes=" + this.nextPageButtonYes + ", nextPageButtonNo=" + this.nextPageButtonNo + ", previousPageButtonYes=" + this.previousPageButtonYes + ", previousPageButtonNo=" + this.previousPageButtonNo + ", selectFaction=" + this.selectFaction + ", factionLeaders=" + this.factionLeaders + ", clanMembers=" + this.clanMembers + ", clanMemberControl=" + this.clanMemberControl + ", confirmation=" + this.confirmation + ", confirmationTitleKick=" + this.confirmationTitleKick + ", confirmationBuyLevel=" + this.confirmationBuyLevel + ", confirmationLeaveClan=" + this.confirmationLeaveClan + ", confirmationDisbandClan=" + this.confirmationDisbandClan + ", confirmationTransferClan=" + this.confirmationTransferClan + ", clanBank=" + this.clanBank + ", exchange1=" + this.exchange1 + ", exchange2=" + this.exchange2 + ", clanPossibilitiesBuffsWater=" + this.clanPossibilitiesBuffsWater + ", clanPossibilitiesBuffsAir=" + this.clanPossibilitiesBuffsAir + ", clanPossibilitiesBuffsFire=" + this.clanPossibilitiesBuffsFire + ", clanPossibilitiesBuffsEarth=" + this.clanPossibilitiesBuffsEarth + ", clanLevels=" + this.clanLevels + ", clanLeaderPanel=" + this.clanLeaderPanel + ", clanPrefix=" + this.clanPrefix + ", withoutClan=" + this.withoutClan + ", helpUpgrade=" + this.helpUpgrade + ", helpLevels=" + this.helpLevels;
    }
    
    @Override
    public int hashCode() {
        int result = this.clanChestTitleWrite.hashCode();
        result = result * 31 + this.clanChestTitleRead.hashCode();
        result = result * 31 + this.loadingButton.hashCode();
        result = result * 31 + this.accessRestrictedButton.hashCode();
        result = result * 31 + this.nextPageButtonYes.hashCode();
        result = result * 31 + this.nextPageButtonNo.hashCode();
        result = result * 31 + this.previousPageButtonYes.hashCode();
        result = result * 31 + this.previousPageButtonNo.hashCode();
        result = result * 31 + this.selectFaction.hashCode();
        result = result * 31 + this.factionLeaders.hashCode();
        result = result * 31 + this.clanMembers.hashCode();
        result = result * 31 + this.clanMemberControl.hashCode();
        result = result * 31 + this.confirmation.hashCode();
        result = result * 31 + this.confirmationTitleKick.hashCode();
        result = result * 31 + this.confirmationBuyLevel.hashCode();
        result = result * 31 + this.confirmationLeaveClan.hashCode();
        result = result * 31 + this.confirmationDisbandClan.hashCode();
        result = result * 31 + this.confirmationTransferClan.hashCode();
        result = result * 31 + this.clanBank.hashCode();
        result = result * 31 + this.exchange1.hashCode();
        result = result * 31 + this.exchange2.hashCode();
        result = result * 31 + this.clanPossibilitiesBuffsWater.hashCode();
        result = result * 31 + this.clanPossibilitiesBuffsAir.hashCode();
        result = result * 31 + this.clanPossibilitiesBuffsFire.hashCode();
        result = result * 31 + this.clanPossibilitiesBuffsEarth.hashCode();
        result = result * 31 + this.clanLevels.hashCode();
        result = result * 31 + this.clanLeaderPanel.hashCode();
        result = result * 31 + this.clanPrefix.hashCode();
        result = result * 31 + this.withoutClan.hashCode();
        result = result * 31 + this.helpUpgrade.hashCode();
        result = result * 31 + this.helpLevels.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MenusConfiguration)) {
            return false;
        }
        final MenusConfiguration menusConfiguration = (MenusConfiguration)other;
        return Intrinsics.areEqual((Object)this.clanChestTitleWrite, (Object)menusConfiguration.clanChestTitleWrite) && Intrinsics.areEqual((Object)this.clanChestTitleRead, (Object)menusConfiguration.clanChestTitleRead) && Intrinsics.areEqual((Object)this.loadingButton, (Object)menusConfiguration.loadingButton) && Intrinsics.areEqual((Object)this.accessRestrictedButton, (Object)menusConfiguration.accessRestrictedButton) && Intrinsics.areEqual((Object)this.nextPageButtonYes, (Object)menusConfiguration.nextPageButtonYes) && Intrinsics.areEqual((Object)this.nextPageButtonNo, (Object)menusConfiguration.nextPageButtonNo) && Intrinsics.areEqual((Object)this.previousPageButtonYes, (Object)menusConfiguration.previousPageButtonYes) && Intrinsics.areEqual((Object)this.previousPageButtonNo, (Object)menusConfiguration.previousPageButtonNo) && Intrinsics.areEqual((Object)this.selectFaction, (Object)menusConfiguration.selectFaction) && Intrinsics.areEqual((Object)this.factionLeaders, (Object)menusConfiguration.factionLeaders) && Intrinsics.areEqual((Object)this.clanMembers, (Object)menusConfiguration.clanMembers) && Intrinsics.areEqual((Object)this.clanMemberControl, (Object)menusConfiguration.clanMemberControl) && Intrinsics.areEqual((Object)this.confirmation, (Object)menusConfiguration.confirmation) && Intrinsics.areEqual((Object)this.confirmationTitleKick, (Object)menusConfiguration.confirmationTitleKick) && Intrinsics.areEqual((Object)this.confirmationBuyLevel, (Object)menusConfiguration.confirmationBuyLevel) && Intrinsics.areEqual((Object)this.confirmationLeaveClan, (Object)menusConfiguration.confirmationLeaveClan) && Intrinsics.areEqual((Object)this.confirmationDisbandClan, (Object)menusConfiguration.confirmationDisbandClan) && Intrinsics.areEqual((Object)this.confirmationTransferClan, (Object)menusConfiguration.confirmationTransferClan) && Intrinsics.areEqual((Object)this.clanBank, (Object)menusConfiguration.clanBank) && Intrinsics.areEqual((Object)this.exchange1, (Object)menusConfiguration.exchange1) && Intrinsics.areEqual((Object)this.exchange2, (Object)menusConfiguration.exchange2) && Intrinsics.areEqual((Object)this.clanPossibilitiesBuffsWater, (Object)menusConfiguration.clanPossibilitiesBuffsWater) && Intrinsics.areEqual((Object)this.clanPossibilitiesBuffsAir, (Object)menusConfiguration.clanPossibilitiesBuffsAir) && Intrinsics.areEqual((Object)this.clanPossibilitiesBuffsFire, (Object)menusConfiguration.clanPossibilitiesBuffsFire) && Intrinsics.areEqual((Object)this.clanPossibilitiesBuffsEarth, (Object)menusConfiguration.clanPossibilitiesBuffsEarth) && Intrinsics.areEqual((Object)this.clanLevels, (Object)menusConfiguration.clanLevels) && Intrinsics.areEqual((Object)this.clanLeaderPanel, (Object)menusConfiguration.clanLeaderPanel) && Intrinsics.areEqual((Object)this.clanPrefix, (Object)menusConfiguration.clanPrefix) && Intrinsics.areEqual((Object)this.withoutClan, (Object)menusConfiguration.withoutClan) && Intrinsics.areEqual((Object)this.helpUpgrade, (Object)menusConfiguration.helpUpgrade) && Intrinsics.areEqual((Object)this.helpLevels, (Object)menusConfiguration.helpLevels);
    }
    
    public MenusConfiguration() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Integer.MAX_VALUE, null);
    }
    
    @ConfigSerializable
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u00000
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010$
                                                       \u0002\u0010\b
                                                       \u0002\u0018\u0002
                                                       \u0002\b
                                                       
                                                       \u0002\u0010\u000b
                                                       \u0002\b\u0003
                                                       \u0002\u0010\u000e
                                                       \u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0017B'\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010	J	\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\u0015\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u00c6\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u0014\u001a\u00020\u0006H\u00d6\u0001J	\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b
                                                       \u0010\u000bR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\f\u0010¨\u0006\u0018""" }, d2 = { "Lru/elementcraft/clans/configuration/MenusConfiguration$ClanLevelsConfiguration;", "", "template", "Lru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate;", "levels", "", "", "Lru/elementcraft/clans/configuration/MenusConfiguration$ClanLevelsConfiguration$Level;", "<init>", "(Lru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate;Ljava/util/Map;)V", "getTemplate", "()Lru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate;", "getLevels", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "Level", "element-clans" })
    @SourceDebugExtension({ """
                            SMAP
                            MenusConfiguration.kt
                            Kotlin
                            *S Kotlin
                            *F
                            + 1 MenusConfiguration.kt
                            ru/elementcraft/clans/configuration/MenusConfiguration$ClanLevelsConfiguration
                            + 2 _Collections.kt
                            kotlin/collections/CollectionsKt___CollectionsKt
                            *L
                            1#1,687:1
                            1557#2:688
                            1628#2,3:689
                            *S KotlinDebug
                            *F
                            + 1 MenusConfiguration.kt
                            ru/elementcraft/clans/configuration/MenusConfiguration$ClanLevelsConfiguration
                            *L
                            586#1:688
                            586#1:689,3
                            *E
                            """ })
    public static final class ClanLevelsConfiguration
    {
        @NotNull
        private final MenuTemplate template;
        @NotNull
        private final Map<Integer, Level> levels;
        
        public ClanLevelsConfiguration(@NotNull final MenuTemplate template, @NotNull final Map<Integer, Level> levels) {
            Intrinsics.checkNotNullParameter((Object)template, "template");
            Intrinsics.checkNotNullParameter((Object)levels, "levels");
            this.template = template;
            this.levels = levels;
        }
        
        @NotNull
        public final MenuTemplate getTemplate() {
            return this.template;
        }
        
        @NotNull
        public final Map<Integer, Level> getLevels() {
            return this.levels;
        }
        
        @NotNull
        public final MenuTemplate component1() {
            return this.template;
        }
        
        @NotNull
        public final Map<Integer, Level> component2() {
            return this.levels;
        }
        
        @NotNull
        public final ClanLevelsConfiguration copy(@NotNull final MenuTemplate template, @NotNull final Map<Integer, Level> levels) {
            Intrinsics.checkNotNullParameter((Object)template, "template");
            Intrinsics.checkNotNullParameter((Object)levels, "levels");
            return new ClanLevelsConfiguration(template, levels);
        }
        
        @NotNull
        @Override
        public String toString() {
            return "ClanLevelsConfiguration(template=" + this.template + ", levels=" + this.levels;
        }
        
        @Override
        public int hashCode() {
            int result = this.template.hashCode();
            result = result * 31 + this.levels.hashCode();
            return result;
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ClanLevelsConfiguration)) {
                return false;
            }
            final ClanLevelsConfiguration clanLevelsConfiguration = (ClanLevelsConfiguration)other;
            return Intrinsics.areEqual((Object)this.template, (Object)clanLevelsConfiguration.template) && Intrinsics.areEqual((Object)this.levels, (Object)clanLevelsConfiguration.levels);
        }
        
        public ClanLevelsConfiguration() {
            this(null, null, 3, null);
        }
        
        @ConfigSerializable
        @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                           \u0000,
                                                           \u0002\u0018\u0002
                                                           \u0002\u0010\u0000
                                                           \u0000
                                                           \u0002\u0010\f
                                                           \u0000
                                                           \u0002\u0018\u0002
                                                           \u0002\b\u0010
                                                           \u0002\u0010\u000b
                                                           \u0002\b\u0002
                                                           \u0002\u0010\b
                                                           \u0000
                                                           \u0002\u0010\u000e
                                                           \u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010	J	\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0011\u001a\u00020\u0005H\u00c6\u0003J	\u0010\u0012\u001a\u00020\u0005H\u00c6\u0003J	\u0010\u0013\u001a\u00020\u0005H\u00c6\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001J	\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                           \u0000\u001a\u0004\b
                                                           \u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                           \u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b
                                                           \u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b
                                                           \u0000\u001a\u0004\b\u000f\u0010¨\u0006\u001c""" }, d2 = { "Lru/elementcraft/clans/configuration/MenusConfiguration$ClanLevelsConfiguration$Level;", "", "symbol", "", "iconUnclaimed", "Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;", "iconClaimed", "iconCurrent", "<init>", "(CLru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;)V", "getSymbol", "()C", "getIconUnclaimed", "()Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;", "getIconClaimed", "getIconCurrent", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "element-clans" })
        public static final class Level
        {
            private final char symbol;
            @NotNull
            private final ItemConfiguration iconUnclaimed;
            @NotNull
            private final ItemConfiguration iconClaimed;
            @NotNull
            private final ItemConfiguration iconCurrent;
            
            public Level(final char symbol, @NotNull final ItemConfiguration iconUnclaimed, @NotNull final ItemConfiguration iconClaimed, @NotNull final ItemConfiguration iconCurrent) {
                Intrinsics.checkNotNullParameter((Object)iconUnclaimed, "iconUnclaimed");
                Intrinsics.checkNotNullParameter((Object)iconClaimed, "iconClaimed");
                Intrinsics.checkNotNullParameter((Object)iconCurrent, "iconCurrent");
                this.symbol = symbol;
                this.iconUnclaimed = iconUnclaimed;
                this.iconClaimed = iconClaimed;
                this.iconCurrent = iconCurrent;
            }
            
            public final char getSymbol() {
                return this.symbol;
            }
            
            @NotNull
            public final ItemConfiguration getIconUnclaimed() {
                return this.iconUnclaimed;
            }
            
            @NotNull
            public final ItemConfiguration getIconClaimed() {
                return this.iconClaimed;
            }
            
            @NotNull
            public final ItemConfiguration getIconCurrent() {
                return this.iconCurrent;
            }
            
            public final char component1() {
                return this.symbol;
            }
            
            @NotNull
            public final ItemConfiguration component2() {
                return this.iconUnclaimed;
            }
            
            @NotNull
            public final ItemConfiguration component3() {
                return this.iconClaimed;
            }
            
            @NotNull
            public final ItemConfiguration component4() {
                return this.iconCurrent;
            }
            
            @NotNull
            public final Level copy(final char symbol, @NotNull final ItemConfiguration iconUnclaimed, @NotNull final ItemConfiguration iconClaimed, @NotNull final ItemConfiguration iconCurrent) {
                Intrinsics.checkNotNullParameter((Object)iconUnclaimed, "iconUnclaimed");
                Intrinsics.checkNotNullParameter((Object)iconClaimed, "iconClaimed");
                Intrinsics.checkNotNullParameter((Object)iconCurrent, "iconCurrent");
                return new Level(symbol, iconUnclaimed, iconClaimed, iconCurrent);
            }
            
            @NotNull
            @Override
            public String toString() {
                return "Level(symbol=" + this.symbol + ", iconUnclaimed=" + this.iconUnclaimed + ", iconClaimed=" + this.iconClaimed + ", iconCurrent=" + this.iconCurrent;
            }
            
            @Override
            public int hashCode() {
                int result = Character.hashCode(this.symbol);
                result = result * 31 + this.iconUnclaimed.hashCode();
                result = result * 31 + this.iconClaimed.hashCode();
                result = result * 31 + this.iconCurrent.hashCode();
                return result;
            }
            
            @Override
            public boolean equals(@Nullable final Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Level)) {
                    return false;
                }
                final Level level = (Level)other;
                return this.symbol == level.symbol && Intrinsics.areEqual((Object)this.iconUnclaimed, (Object)level.iconUnclaimed) && Intrinsics.areEqual((Object)this.iconClaimed, (Object)level.iconClaimed) && Intrinsics.areEqual((Object)this.iconCurrent, (Object)level.iconCurrent);
            }
        }
    }
    
    @ConfigSerializable
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000(
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\u000e
                                                       \u0002\b\r
                                                       \u0002\u0010\u000b
                                                       \u0002\b\u0002
                                                       \u0002\u0010\b
                                                       \u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ	\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u000f\u001a\u00020\u0005H\u00c6\u0003J	\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J	\u0010\u0017\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b	\u0010
                                                       R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0010\f¨\u0006\u0018""" }, d2 = { "Lru/elementcraft/clans/configuration/MenusConfiguration$ClanBankMenuConfiguration;", "", "template", "Lru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate;", "plusTransactionLineFormat", "", "minusTransactionLineFormat", "<init>", "(Lru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate;Ljava/lang/String;Ljava/lang/String;)V", "getTemplate", "()Lru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate;", "getPlusTransactionLineFormat", "()Ljava/lang/String;", "getMinusTransactionLineFormat", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "element-clans" })
    @SourceDebugExtension({ """
                            SMAP
                            MenusConfiguration.kt
                            Kotlin
                            *S Kotlin
                            *F
                            + 1 MenusConfiguration.kt
                            ru/elementcraft/clans/configuration/MenusConfiguration$ClanBankMenuConfiguration
                            + 2 _Collections.kt
                            kotlin/collections/CollectionsKt___CollectionsKt
                            *L
                            1#1,687:1
                            1557#2:688
                            1628#2,3:689
                            1557#2:692
                            1628#2,3:693
                            1557#2:696
                            1628#2,3:697
                            1557#2:700
                            1628#2,3:701
                            *S KotlinDebug
                            *F
                            + 1 MenusConfiguration.kt
                            ru/elementcraft/clans/configuration/MenusConfiguration$ClanBankMenuConfiguration
                            *L
                            635#1:688
                            635#1:689,3
                            644#1:692
                            644#1:693,3
                            652#1:696
                            652#1:697,3
                            663#1:700
                            663#1:701,3
                            *E
                            """ })
    public static final class ClanBankMenuConfiguration
    {
        @NotNull
        private final MenuTemplate template;
        @NotNull
        private final String plusTransactionLineFormat;
        @NotNull
        private final String minusTransactionLineFormat;
        
        public ClanBankMenuConfiguration(@NotNull final MenuTemplate template, @NotNull final String plusTransactionLineFormat, @NotNull final String minusTransactionLineFormat) {
            Intrinsics.checkNotNullParameter((Object)template, "template");
            Intrinsics.checkNotNullParameter((Object)plusTransactionLineFormat, "plusTransactionLineFormat");
            Intrinsics.checkNotNullParameter((Object)minusTransactionLineFormat, "minusTransactionLineFormat");
            this.template = template;
            this.plusTransactionLineFormat = plusTransactionLineFormat;
            this.minusTransactionLineFormat = minusTransactionLineFormat;
        }
        
        @NotNull
        public final MenuTemplate getTemplate() {
            return this.template;
        }
        
        @NotNull
        public final String getPlusTransactionLineFormat() {
            return this.plusTransactionLineFormat;
        }
        
        @NotNull
        public final String getMinusTransactionLineFormat() {
            return this.minusTransactionLineFormat;
        }
        
        @NotNull
        public final MenuTemplate component1() {
            return this.template;
        }
        
        @NotNull
        public final String component2() {
            return this.plusTransactionLineFormat;
        }
        
        @NotNull
        public final String component3() {
            return this.minusTransactionLineFormat;
        }
        
        @NotNull
        public final ClanBankMenuConfiguration copy(@NotNull final MenuTemplate template, @NotNull final String plusTransactionLineFormat, @NotNull final String minusTransactionLineFormat) {
            Intrinsics.checkNotNullParameter((Object)template, "template");
            Intrinsics.checkNotNullParameter((Object)plusTransactionLineFormat, "plusTransactionLineFormat");
            Intrinsics.checkNotNullParameter((Object)minusTransactionLineFormat, "minusTransactionLineFormat");
            return new ClanBankMenuConfiguration(template, plusTransactionLineFormat, minusTransactionLineFormat);
        }
        
        @NotNull
        @Override
        public String toString() {
            return "ClanBankMenuConfiguration(template=" + this.template + ", plusTransactionLineFormat=" + this.plusTransactionLineFormat + ", minusTransactionLineFormat=" + this.minusTransactionLineFormat;
        }
        
        @Override
        public int hashCode() {
            int result = this.template.hashCode();
            result = result * 31 + this.plusTransactionLineFormat.hashCode();
            result = result * 31 + this.minusTransactionLineFormat.hashCode();
            return result;
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ClanBankMenuConfiguration)) {
                return false;
            }
            final ClanBankMenuConfiguration clanBankMenuConfiguration = (ClanBankMenuConfiguration)other;
            return Intrinsics.areEqual((Object)this.template, (Object)clanBankMenuConfiguration.template) && Intrinsics.areEqual((Object)this.plusTransactionLineFormat, (Object)clanBankMenuConfiguration.plusTransactionLineFormat) && Intrinsics.areEqual((Object)this.minusTransactionLineFormat, (Object)clanBankMenuConfiguration.minusTransactionLineFormat);
        }
        
        public ClanBankMenuConfiguration() {
            this(null, null, null, 7, null);
        }
    }
    
    @ConfigSerializable
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u00006
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010$
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0002\b
                                                       
                                                       \u0002\u0010\u000b
                                                       \u0002\b\u0002
                                                       \u0002\u0010\b
                                                       \u0000
                                                       \u0002\u0010\u000e
                                                       \u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0018B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010	J	\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\u0015\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u00c6\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J	\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b
                                                       \u0010\u000bR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\f\u0010¨\u0006\u0019""" }, d2 = { "Lru/elementcraft/clans/configuration/MenusConfiguration$ExchangeMenuConfiguration;", "", "template", "Lru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate;", "factions", "", "Lru/elementcraft/clans/model/Faction;", "Lru/elementcraft/clans/configuration/MenusConfiguration$ExchangeMenuConfiguration$FactionExchangeItemToSellConfiguration;", "<init>", "(Lru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate;Ljava/util/Map;)V", "getTemplate", "()Lru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate;", "getFactions", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "FactionExchangeItemToSellConfiguration", "element-clans" })
    public static final class ExchangeMenuConfiguration
    {
        @NotNull
        private final MenuTemplate template;
        @NotNull
        private final Map<Faction, FactionExchangeItemToSellConfiguration> factions;
        
        public ExchangeMenuConfiguration(@NotNull final MenuTemplate template, @NotNull final Map<Faction, FactionExchangeItemToSellConfiguration> factions) {
            Intrinsics.checkNotNullParameter((Object)template, "template");
            Intrinsics.checkNotNullParameter((Object)factions, "factions");
            this.template = template;
            this.factions = factions;
        }
        
        @NotNull
        public final MenuTemplate getTemplate() {
            return this.template;
        }
        
        @NotNull
        public final Map<Faction, FactionExchangeItemToSellConfiguration> getFactions() {
            return this.factions;
        }
        
        @NotNull
        public final MenuTemplate component1() {
            return this.template;
        }
        
        @NotNull
        public final Map<Faction, FactionExchangeItemToSellConfiguration> component2() {
            return this.factions;
        }
        
        @NotNull
        public final ExchangeMenuConfiguration copy(@NotNull final MenuTemplate template, @NotNull final Map<Faction, FactionExchangeItemToSellConfiguration> factions) {
            Intrinsics.checkNotNullParameter((Object)template, "template");
            Intrinsics.checkNotNullParameter((Object)factions, "factions");
            return new ExchangeMenuConfiguration(template, factions);
        }
        
        @NotNull
        @Override
        public String toString() {
            return "ExchangeMenuConfiguration(template=" + this.template + ", factions=" + this.factions;
        }
        
        @Override
        public int hashCode() {
            int result = this.template.hashCode();
            result = result * 31 + this.factions.hashCode();
            return result;
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExchangeMenuConfiguration)) {
                return false;
            }
            final ExchangeMenuConfiguration exchangeMenuConfiguration = (ExchangeMenuConfiguration)other;
            return Intrinsics.areEqual((Object)this.template, (Object)exchangeMenuConfiguration.template) && Intrinsics.areEqual((Object)this.factions, (Object)exchangeMenuConfiguration.factions);
        }
        
        @ConfigSerializable
        @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                           \u0000,
                                                           \u0002\u0018\u0002
                                                           \u0002\u0010\u0000
                                                           \u0000
                                                           \u0002\u0010	
                                                           \u0000
                                                           \u0002\u0018\u0002
                                                           \u0002\b\r
                                                           \u0002\u0010\u000b
                                                           \u0002\b\u0002
                                                           \u0002\u0010\b
                                                           \u0000
                                                           \u0002\u0010\u000e
                                                           \u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ	\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u000f\u001a\u00020\u0005H\u00c6\u0003J	\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J	\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                           \u0000\u001a\u0004\b	\u0010
                                                           R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                           \u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b
                                                           \u0000\u001a\u0004\b\u0010\f¨\u0006\u0019""" }, d2 = { "Lru/elementcraft/clans/configuration/MenusConfiguration$ExchangeMenuConfiguration$FactionExchangeItemToSellConfiguration;", "", "price", "", "item", "Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;", "icon", "<init>", "(JLru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;)V", "getPrice", "()J", "getItem", "()Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;", "getIcon", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "element-clans" })
        public static final class FactionExchangeItemToSellConfiguration
        {
            private final long price;
            @NotNull
            private final ItemConfiguration item;
            @NotNull
            private final ItemConfiguration icon;
            
            public FactionExchangeItemToSellConfiguration(final long price, @NotNull final ItemConfiguration item, @NotNull final ItemConfiguration icon) {
                Intrinsics.checkNotNullParameter((Object)item, "item");
                Intrinsics.checkNotNullParameter((Object)icon, "icon");
                this.price = price;
                this.item = item;
                this.icon = icon;
            }
            
            public final long getPrice() {
                return this.price;
            }
            
            @NotNull
            public final ItemConfiguration getItem() {
                return this.item;
            }
            
            @NotNull
            public final ItemConfiguration getIcon() {
                return this.icon;
            }
            
            public final long component1() {
                return this.price;
            }
            
            @NotNull
            public final ItemConfiguration component2() {
                return this.item;
            }
            
            @NotNull
            public final ItemConfiguration component3() {
                return this.icon;
            }
            
            @NotNull
            public final FactionExchangeItemToSellConfiguration copy(final long price, @NotNull final ItemConfiguration item, @NotNull final ItemConfiguration icon) {
                Intrinsics.checkNotNullParameter((Object)item, "item");
                Intrinsics.checkNotNullParameter((Object)icon, "icon");
                return new FactionExchangeItemToSellConfiguration(price, item, icon);
            }
            
            @NotNull
            @Override
            public String toString() {
                return "FactionExchangeItemToSellConfiguration(price=" + this.price + ", item=" + this.item + ", icon=" + this.icon;
            }
            
            @Override
            public int hashCode() {
                int result = Long.hashCode(this.price);
                result = result * 31 + this.item.hashCode();
                result = result * 31 + this.icon.hashCode();
                return result;
            }
            
            @Override
            public boolean equals(@Nullable final Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof FactionExchangeItemToSellConfiguration)) {
                    return false;
                }
                final FactionExchangeItemToSellConfiguration factionExchangeItemToSellConfiguration = (FactionExchangeItemToSellConfiguration)other;
                return this.price == factionExchangeItemToSellConfiguration.price && Intrinsics.areEqual((Object)this.item, (Object)factionExchangeItemToSellConfiguration.item) && Intrinsics.areEqual((Object)this.icon, (Object)factionExchangeItemToSellConfiguration.icon);
            }
        }
    }
}
