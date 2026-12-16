// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.warps.configuration;

import org.jetbrains.annotations.Nullable;
import kotlin.collections.MapsKt;
import kotlin.Pair;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.TextComponent;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapperKt;
import net.kyori.adventure.text.ComponentLike;
import net.kyori.adventure.text.Component;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import java.util.Map;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import org.jetbrains.annotations.NotNull;
import java.util.Set;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u00004
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0010"
                                                   \u0002\u0010\u000e
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\f
                                                   \u0002\u0010$
                                                   \u0002\b-
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002
                                                   \u0002\u0010\b
                                                   \u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u00c3\u0001\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010	\u001a\u00020\u0006\u0012\b\b\u0002\u0010
                                                   \u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\f\u001a\u00020\u0006\u0012\b\b\u0002\u0010\r\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0006\u0012\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J	\u0010/\u001a\u00020\u0006H\u00c6\u0003J	\u00100\u001a\u00020\u0006H\u00c6\u0003J	\u00101\u001a\u00020\u0006H\u00c6\u0003J	\u00102\u001a\u00020\u0006H\u00c6\u0003J	\u00103\u001a\u00020\u0006H\u00c6\u0003J	\u00104\u001a\u00020\u0006H\u00c6\u0003J	\u00105\u001a\u00020\u0006H\u00c6\u0003J	\u00106\u001a\u00020\u0006H\u00c6\u0003J	\u00107\u001a\u00020\u0006H\u00c6\u0003J	\u00108\u001a\u00020\u0006H\u00c6\u0003J	\u00109\u001a\u00020\u0006H\u00c6\u0003J	\u0010:\u001a\u00020\u0006H\u00c6\u0003J\u0015\u0010;\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u0013H\u00c6\u0003J	\u0010<\u001a\u00020\u0006H\u00c6\u0003J	\u0010=\u001a\u00020\u0004H\u00c6\u0003J	\u0010>\u001a\u00020\u0004H\u00c6\u0003J\u00c5\u0001\u0010?\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010	\u001a\u00020\u00062\b\b\u0002\u0010
                                                   \u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\u0011\u001a\u00020\u00062\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00062\b\b\u0002\u0010\u0015\u001a\u00020\u00042\b\b\u0002\u0010\u0016\u001a\u00020\u0004H\u00c6\u0001J\u0013\u0010@\u001a\u00020A2\b\u0010B\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010C\u001a\u00020DH\u00d6\u0001J	\u0010E\u001a\u00020\u0004H\u00d6\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001e\u0010\u001cR\u0011\u0010	\u001a\u00020\u0006¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001f\u0010\u001cR\u0011\u0010
                                                   \u001a\u00020\u0006¢\u0006\b
                                                   \u0000\u001a\u0004\b \u0010\u001cR\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b
                                                   \u0000\u001a\u0004\b!\u0010\u001cR\u0011\u0010\f\u001a\u00020\u0006¢\u0006\b
                                                   \u0000\u001a\u0004\b"\u0010\u001cR\u0011\u0010\r\u001a\u00020\u0006¢\u0006\b
                                                   \u0000\u001a\u0004\b#\u0010\u001cR\u0011\u0010\u000e\u001a\u00020\u0006¢\u0006\b
                                                   \u0000\u001a\u0004\b$\u0010\u001cR\u0011\u0010\u000f\u001a\u00020\u0006¢\u0006\b
                                                   \u0000\u001a\u0004\b%\u0010\u001cR\u0011\u0010\u0010\u001a\u00020\u0006¢\u0006\b
                                                   \u0000\u001a\u0004\b&\u0010\u001cR\u0011\u0010\u0011\u001a\u00020\u0006¢\u0006\b
                                                   \u0000\u001a\u0004\b'\u0010\u001cR\u001d\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u0013¢\u0006\b
                                                   \u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u0014\u001a\u00020\u0006¢\u0006\b
                                                   \u0000\u001a\u0004\b*\u0010\u001cR\u0011\u0010\u0015\u001a\u00020\u0004¢\u0006\b
                                                   \u0000\u001a\u0004\b+\u0010,R\u0011\u0010\u0016\u001a\u00020\u0004¢\u0006\b
                                                   \u0000\u001a\u0004\b-\u0010,¨\u0006F""" }, d2 = { "Lru/elementcraft/warps/configuration/Configuration;", "", "adminWarps", "", "", "messageNoPermission", "Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "messageWarpSuccessfullySet", "messageYouCantDeleteAnotherPlayersWarp", "messageWarpSuccessfullyDeleted", "messageWarpInformation", "messageWarpList", "messageAlreadyExists", "messageBeInAnEmptyBlock", "messageNotExists", "messageTeleported", "messageInvalidWarpName", "messageWarpNameTooLong", "commandUsages", "", "messageWarpLimit", "messageWarpMyListHeader", "messageWarpMyListContent", "<init>", "(Ljava/util/Set;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Ljava/util/Map;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Ljava/lang/String;Ljava/lang/String;)V", "getAdminWarps", "()Ljava/util/Set;", "getMessageNoPermission", "()Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "getMessageWarpSuccessfullySet", "getMessageYouCantDeleteAnotherPlayersWarp", "getMessageWarpSuccessfullyDeleted", "getMessageWarpInformation", "getMessageWarpList", "getMessageAlreadyExists", "getMessageBeInAnEmptyBlock", "getMessageNotExists", "getMessageTeleported", "getMessageInvalidWarpName", "getMessageWarpNameTooLong", "getCommandUsages", "()Ljava/util/Map;", "getMessageWarpLimit", "getMessageWarpMyListHeader", "()Ljava/lang/String;", "getMessageWarpMyListContent", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "equals", "", "other", "hashCode", "", "toString", "element-warps" })
public final class Configuration
{
    @NotNull
    private final Set<String> adminWarps;
    @NotNull
    private final ComponentWrapper messageNoPermission;
    @NotNull
    private final ComponentWrapper messageWarpSuccessfullySet;
    @NotNull
    private final ComponentWrapper messageYouCantDeleteAnotherPlayersWarp;
    @NotNull
    private final ComponentWrapper messageWarpSuccessfullyDeleted;
    @NotNull
    private final ComponentWrapper messageWarpInformation;
    @NotNull
    private final ComponentWrapper messageWarpList;
    @NotNull
    private final ComponentWrapper messageAlreadyExists;
    @NotNull
    private final ComponentWrapper messageBeInAnEmptyBlock;
    @NotNull
    private final ComponentWrapper messageNotExists;
    @NotNull
    private final ComponentWrapper messageTeleported;
    @NotNull
    private final ComponentWrapper messageInvalidWarpName;
    @NotNull
    private final ComponentWrapper messageWarpNameTooLong;
    @NotNull
    private final Map<String, ComponentWrapper> commandUsages;
    @NotNull
    private final ComponentWrapper messageWarpLimit;
    @NotNull
    private final String messageWarpMyListHeader;
    @NotNull
    private final String messageWarpMyListContent;
    
    public Configuration(@NotNull final Set<String> adminWarps, @NotNull final ComponentWrapper messageNoPermission, @NotNull final ComponentWrapper messageWarpSuccessfullySet, @NotNull final ComponentWrapper messageYouCantDeleteAnotherPlayersWarp, @NotNull final ComponentWrapper messageWarpSuccessfullyDeleted, @NotNull final ComponentWrapper messageWarpInformation, @NotNull final ComponentWrapper messageWarpList, @NotNull final ComponentWrapper messageAlreadyExists, @NotNull final ComponentWrapper messageBeInAnEmptyBlock, @NotNull final ComponentWrapper messageNotExists, @NotNull final ComponentWrapper messageTeleported, @NotNull final ComponentWrapper messageInvalidWarpName, @NotNull final ComponentWrapper messageWarpNameTooLong, @NotNull final Map<String, ComponentWrapper> commandUsages, @NotNull final ComponentWrapper messageWarpLimit, @NotNull final String messageWarpMyListHeader, @NotNull final String messageWarpMyListContent) {
        Intrinsics.checkNotNullParameter((Object)adminWarps, "adminWarps");
        Intrinsics.checkNotNullParameter((Object)messageNoPermission, "messageNoPermission");
        Intrinsics.checkNotNullParameter((Object)messageWarpSuccessfullySet, "messageWarpSuccessfullySet");
        Intrinsics.checkNotNullParameter((Object)messageYouCantDeleteAnotherPlayersWarp, "messageYouCantDeleteAnotherPlayersWarp");
        Intrinsics.checkNotNullParameter((Object)messageWarpSuccessfullyDeleted, "messageWarpSuccessfullyDeleted");
        Intrinsics.checkNotNullParameter((Object)messageWarpInformation, "messageWarpInformation");
        Intrinsics.checkNotNullParameter((Object)messageWarpList, "messageWarpList");
        Intrinsics.checkNotNullParameter((Object)messageAlreadyExists, "messageAlreadyExists");
        Intrinsics.checkNotNullParameter((Object)messageBeInAnEmptyBlock, "messageBeInAnEmptyBlock");
        Intrinsics.checkNotNullParameter((Object)messageNotExists, "messageNotExists");
        Intrinsics.checkNotNullParameter((Object)messageTeleported, "messageTeleported");
        Intrinsics.checkNotNullParameter((Object)messageInvalidWarpName, "messageInvalidWarpName");
        Intrinsics.checkNotNullParameter((Object)messageWarpNameTooLong, "messageWarpNameTooLong");
        Intrinsics.checkNotNullParameter((Object)commandUsages, "commandUsages");
        Intrinsics.checkNotNullParameter((Object)messageWarpLimit, "messageWarpLimit");
        Intrinsics.checkNotNullParameter((Object)messageWarpMyListHeader, "messageWarpMyListHeader");
        Intrinsics.checkNotNullParameter((Object)messageWarpMyListContent, "messageWarpMyListContent");
        this.adminWarps = adminWarps;
        this.messageNoPermission = messageNoPermission;
        this.messageWarpSuccessfullySet = messageWarpSuccessfullySet;
        this.messageYouCantDeleteAnotherPlayersWarp = messageYouCantDeleteAnotherPlayersWarp;
        this.messageWarpSuccessfullyDeleted = messageWarpSuccessfullyDeleted;
        this.messageWarpInformation = messageWarpInformation;
        this.messageWarpList = messageWarpList;
        this.messageAlreadyExists = messageAlreadyExists;
        this.messageBeInAnEmptyBlock = messageBeInAnEmptyBlock;
        this.messageNotExists = messageNotExists;
        this.messageTeleported = messageTeleported;
        this.messageInvalidWarpName = messageInvalidWarpName;
        this.messageWarpNameTooLong = messageWarpNameTooLong;
        this.commandUsages = commandUsages;
        this.messageWarpLimit = messageWarpLimit;
        this.messageWarpMyListHeader = messageWarpMyListHeader;
        this.messageWarpMyListContent = messageWarpMyListContent;
    }
    
    @NotNull
    public final Set<String> getAdminWarps() {
        return this.adminWarps;
    }
    
    @NotNull
    public final ComponentWrapper getMessageNoPermission() {
        return this.messageNoPermission;
    }
    
    @NotNull
    public final ComponentWrapper getMessageWarpSuccessfullySet() {
        return this.messageWarpSuccessfullySet;
    }
    
    @NotNull
    public final ComponentWrapper getMessageYouCantDeleteAnotherPlayersWarp() {
        return this.messageYouCantDeleteAnotherPlayersWarp;
    }
    
    @NotNull
    public final ComponentWrapper getMessageWarpSuccessfullyDeleted() {
        return this.messageWarpSuccessfullyDeleted;
    }
    
    @NotNull
    public final ComponentWrapper getMessageWarpInformation() {
        return this.messageWarpInformation;
    }
    
    @NotNull
    public final ComponentWrapper getMessageWarpList() {
        return this.messageWarpList;
    }
    
    @NotNull
    public final ComponentWrapper getMessageAlreadyExists() {
        return this.messageAlreadyExists;
    }
    
    @NotNull
    public final ComponentWrapper getMessageBeInAnEmptyBlock() {
        return this.messageBeInAnEmptyBlock;
    }
    
    @NotNull
    public final ComponentWrapper getMessageNotExists() {
        return this.messageNotExists;
    }
    
    @NotNull
    public final ComponentWrapper getMessageTeleported() {
        return this.messageTeleported;
    }
    
    @NotNull
    public final ComponentWrapper getMessageInvalidWarpName() {
        return this.messageInvalidWarpName;
    }
    
    @NotNull
    public final ComponentWrapper getMessageWarpNameTooLong() {
        return this.messageWarpNameTooLong;
    }
    
    @NotNull
    public final Map<String, ComponentWrapper> getCommandUsages() {
        return this.commandUsages;
    }
    
    @NotNull
    public final ComponentWrapper getMessageWarpLimit() {
        return this.messageWarpLimit;
    }
    
    @NotNull
    public final String getMessageWarpMyListHeader() {
        return this.messageWarpMyListHeader;
    }
    
    @NotNull
    public final String getMessageWarpMyListContent() {
        return this.messageWarpMyListContent;
    }
    
    @NotNull
    public final Set<String> component1() {
        return this.adminWarps;
    }
    
    @NotNull
    public final ComponentWrapper component2() {
        return this.messageNoPermission;
    }
    
    @NotNull
    public final ComponentWrapper component3() {
        return this.messageWarpSuccessfullySet;
    }
    
    @NotNull
    public final ComponentWrapper component4() {
        return this.messageYouCantDeleteAnotherPlayersWarp;
    }
    
    @NotNull
    public final ComponentWrapper component5() {
        return this.messageWarpSuccessfullyDeleted;
    }
    
    @NotNull
    public final ComponentWrapper component6() {
        return this.messageWarpInformation;
    }
    
    @NotNull
    public final ComponentWrapper component7() {
        return this.messageWarpList;
    }
    
    @NotNull
    public final ComponentWrapper component8() {
        return this.messageAlreadyExists;
    }
    
    @NotNull
    public final ComponentWrapper component9() {
        return this.messageBeInAnEmptyBlock;
    }
    
    @NotNull
    public final ComponentWrapper component10() {
        return this.messageNotExists;
    }
    
    @NotNull
    public final ComponentWrapper component11() {
        return this.messageTeleported;
    }
    
    @NotNull
    public final ComponentWrapper component12() {
        return this.messageInvalidWarpName;
    }
    
    @NotNull
    public final ComponentWrapper component13() {
        return this.messageWarpNameTooLong;
    }
    
    @NotNull
    public final Map<String, ComponentWrapper> component14() {
        return this.commandUsages;
    }
    
    @NotNull
    public final ComponentWrapper component15() {
        return this.messageWarpLimit;
    }
    
    @NotNull
    public final String component16() {
        return this.messageWarpMyListHeader;
    }
    
    @NotNull
    public final String component17() {
        return this.messageWarpMyListContent;
    }
    
    @NotNull
    public final Configuration copy(@NotNull final Set<String> adminWarps, @NotNull final ComponentWrapper messageNoPermission, @NotNull final ComponentWrapper messageWarpSuccessfullySet, @NotNull final ComponentWrapper messageYouCantDeleteAnotherPlayersWarp, @NotNull final ComponentWrapper messageWarpSuccessfullyDeleted, @NotNull final ComponentWrapper messageWarpInformation, @NotNull final ComponentWrapper messageWarpList, @NotNull final ComponentWrapper messageAlreadyExists, @NotNull final ComponentWrapper messageBeInAnEmptyBlock, @NotNull final ComponentWrapper messageNotExists, @NotNull final ComponentWrapper messageTeleported, @NotNull final ComponentWrapper messageInvalidWarpName, @NotNull final ComponentWrapper messageWarpNameTooLong, @NotNull final Map<String, ComponentWrapper> commandUsages, @NotNull final ComponentWrapper messageWarpLimit, @NotNull final String messageWarpMyListHeader, @NotNull final String messageWarpMyListContent) {
        Intrinsics.checkNotNullParameter((Object)adminWarps, "adminWarps");
        Intrinsics.checkNotNullParameter((Object)messageNoPermission, "messageNoPermission");
        Intrinsics.checkNotNullParameter((Object)messageWarpSuccessfullySet, "messageWarpSuccessfullySet");
        Intrinsics.checkNotNullParameter((Object)messageYouCantDeleteAnotherPlayersWarp, "messageYouCantDeleteAnotherPlayersWarp");
        Intrinsics.checkNotNullParameter((Object)messageWarpSuccessfullyDeleted, "messageWarpSuccessfullyDeleted");
        Intrinsics.checkNotNullParameter((Object)messageWarpInformation, "messageWarpInformation");
        Intrinsics.checkNotNullParameter((Object)messageWarpList, "messageWarpList");
        Intrinsics.checkNotNullParameter((Object)messageAlreadyExists, "messageAlreadyExists");
        Intrinsics.checkNotNullParameter((Object)messageBeInAnEmptyBlock, "messageBeInAnEmptyBlock");
        Intrinsics.checkNotNullParameter((Object)messageNotExists, "messageNotExists");
        Intrinsics.checkNotNullParameter((Object)messageTeleported, "messageTeleported");
        Intrinsics.checkNotNullParameter((Object)messageInvalidWarpName, "messageInvalidWarpName");
        Intrinsics.checkNotNullParameter((Object)messageWarpNameTooLong, "messageWarpNameTooLong");
        Intrinsics.checkNotNullParameter((Object)commandUsages, "commandUsages");
        Intrinsics.checkNotNullParameter((Object)messageWarpLimit, "messageWarpLimit");
        Intrinsics.checkNotNullParameter((Object)messageWarpMyListHeader, "messageWarpMyListHeader");
        Intrinsics.checkNotNullParameter((Object)messageWarpMyListContent, "messageWarpMyListContent");
        return new Configuration(adminWarps, messageNoPermission, messageWarpSuccessfullySet, messageYouCantDeleteAnotherPlayersWarp, messageWarpSuccessfullyDeleted, messageWarpInformation, messageWarpList, messageAlreadyExists, messageBeInAnEmptyBlock, messageNotExists, messageTeleported, messageInvalidWarpName, messageWarpNameTooLong, commandUsages, messageWarpLimit, messageWarpMyListHeader, messageWarpMyListContent);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "Configuration(adminWarps=" + this.adminWarps + ", messageNoPermission=" + this.messageNoPermission + ", messageWarpSuccessfullySet=" + this.messageWarpSuccessfullySet + ", messageYouCantDeleteAnotherPlayersWarp=" + this.messageYouCantDeleteAnotherPlayersWarp + ", messageWarpSuccessfullyDeleted=" + this.messageWarpSuccessfullyDeleted + ", messageWarpInformation=" + this.messageWarpInformation + ", messageWarpList=" + this.messageWarpList + ", messageAlreadyExists=" + this.messageAlreadyExists + ", messageBeInAnEmptyBlock=" + this.messageBeInAnEmptyBlock + ", messageNotExists=" + this.messageNotExists + ", messageTeleported=" + this.messageTeleported + ", messageInvalidWarpName=" + this.messageInvalidWarpName + ", messageWarpNameTooLong=" + this.messageWarpNameTooLong + ", commandUsages=" + this.commandUsages + ", messageWarpLimit=" + this.messageWarpLimit + ", messageWarpMyListHeader=" + this.messageWarpMyListHeader + ", messageWarpMyListContent=" + this.messageWarpMyListContent;
    }
    
    @Override
    public int hashCode() {
        int result = this.adminWarps.hashCode();
        result = result * 31 + this.messageNoPermission.hashCode();
        result = result * 31 + this.messageWarpSuccessfullySet.hashCode();
        result = result * 31 + this.messageYouCantDeleteAnotherPlayersWarp.hashCode();
        result = result * 31 + this.messageWarpSuccessfullyDeleted.hashCode();
        result = result * 31 + this.messageWarpInformation.hashCode();
        result = result * 31 + this.messageWarpList.hashCode();
        result = result * 31 + this.messageAlreadyExists.hashCode();
        result = result * 31 + this.messageBeInAnEmptyBlock.hashCode();
        result = result * 31 + this.messageNotExists.hashCode();
        result = result * 31 + this.messageTeleported.hashCode();
        result = result * 31 + this.messageInvalidWarpName.hashCode();
        result = result * 31 + this.messageWarpNameTooLong.hashCode();
        result = result * 31 + this.commandUsages.hashCode();
        result = result * 31 + this.messageWarpLimit.hashCode();
        result = result * 31 + this.messageWarpMyListHeader.hashCode();
        result = result * 31 + this.messageWarpMyListContent.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Configuration)) {
            return false;
        }
        final Configuration configuration = (Configuration)other;
        return Intrinsics.areEqual((Object)this.adminWarps, (Object)configuration.adminWarps) && Intrinsics.areEqual((Object)this.messageNoPermission, (Object)configuration.messageNoPermission) && Intrinsics.areEqual((Object)this.messageWarpSuccessfullySet, (Object)configuration.messageWarpSuccessfullySet) && Intrinsics.areEqual((Object)this.messageYouCantDeleteAnotherPlayersWarp, (Object)configuration.messageYouCantDeleteAnotherPlayersWarp) && Intrinsics.areEqual((Object)this.messageWarpSuccessfullyDeleted, (Object)configuration.messageWarpSuccessfullyDeleted) && Intrinsics.areEqual((Object)this.messageWarpInformation, (Object)configuration.messageWarpInformation) && Intrinsics.areEqual((Object)this.messageWarpList, (Object)configuration.messageWarpList) && Intrinsics.areEqual((Object)this.messageAlreadyExists, (Object)configuration.messageAlreadyExists) && Intrinsics.areEqual((Object)this.messageBeInAnEmptyBlock, (Object)configuration.messageBeInAnEmptyBlock) && Intrinsics.areEqual((Object)this.messageNotExists, (Object)configuration.messageNotExists) && Intrinsics.areEqual((Object)this.messageTeleported, (Object)configuration.messageTeleported) && Intrinsics.areEqual((Object)this.messageInvalidWarpName, (Object)configuration.messageInvalidWarpName) && Intrinsics.areEqual((Object)this.messageWarpNameTooLong, (Object)configuration.messageWarpNameTooLong) && Intrinsics.areEqual((Object)this.commandUsages, (Object)configuration.commandUsages) && Intrinsics.areEqual((Object)this.messageWarpLimit, (Object)configuration.messageWarpLimit) && Intrinsics.areEqual((Object)this.messageWarpMyListHeader, (Object)configuration.messageWarpMyListHeader) && Intrinsics.areEqual((Object)this.messageWarpMyListContent, (Object)configuration.messageWarpMyListContent);
    }
    
    public Configuration() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131071, null);
    }
}
