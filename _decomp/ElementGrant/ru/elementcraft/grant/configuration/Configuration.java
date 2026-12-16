// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.grant.configuration;

import org.jetbrains.annotations.Nullable;
import net.kyori.adventure.text.TextComponent;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import kotlin.collections.MapsKt;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import kotlin.Pair;
import net.kyori.adventure.text.minimessage.MiniMessage;
import ru.elementcraft.commons.paper.ExtensionsKt;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapperKt;
import net.kyori.adventure.text.ComponentLike;
import net.kyori.adventure.text.Component;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import java.time.Duration;
import ru.elementcraft.grant.ElementWrapper;
import java.util.Map;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.universal.configuration.configurate.type.MariaDBConfiguration;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000J
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\r
                                                   \u0002\u0010\u000e
                                                   \u0002\b\u0005
                                                   \u0002\u0010$
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b8
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002
                                                   \u0002\u0010\b
                                                   \u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u00f9\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010	\u001a\u00020\u0005\u0012\b\b\u0002\u0010
                                                   \u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0013\u0012\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00050\u0019\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001c\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001c\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u001f¢\u0006\u0004\b \u0010!J	\u0010?\u001a\u00020\u0003H\u00c6\u0003J	\u0010@\u001a\u00020\u0005H\u00c6\u0003J	\u0010A\u001a\u00020\u0005H\u00c6\u0003J	\u0010B\u001a\u00020\u0005H\u00c6\u0003J	\u0010C\u001a\u00020\u0005H\u00c6\u0003J	\u0010D\u001a\u00020\u0005H\u00c6\u0003J	\u0010E\u001a\u00020\u0005H\u00c6\u0003J	\u0010F\u001a\u00020\u0005H\u00c6\u0003J	\u0010G\u001a\u00020\u0005H\u00c6\u0003J	\u0010H\u001a\u00020\u0005H\u00c6\u0003J	\u0010I\u001a\u00020\u0005H\u00c6\u0003J	\u0010J\u001a\u00020\u0005H\u00c6\u0003J	\u0010K\u001a\u00020\u0005H\u00c6\u0003J	\u0010L\u001a\u00020\u0005H\u00c6\u0003J	\u0010M\u001a\u00020\u0013H\u00c6\u0003J	\u0010N\u001a\u00020\u0013H\u00c6\u0003J	\u0010O\u001a\u00020\u0013H\u00c6\u0003J	\u0010P\u001a\u00020\u0013H\u00c6\u0003J	\u0010Q\u001a\u00020\u0013H\u00c6\u0003J\u0015\u0010R\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00050\u0019H\u00c6\u0003J	\u0010S\u001a\u00020\u001cH\u00c6\u0003J	\u0010T\u001a\u00020\u001cH\u00c6\u0003J	\u0010U\u001a\u00020\u001fH\u00c6\u0003J\u00fb\u0001\u0010V\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010	\u001a\u00020\u00052\b\b\u0002\u0010
                                                   \u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00132\b\b\u0002\u0010\u0017\u001a\u00020\u00132\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00050\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u001fH\u00c6\u0001J\u0013\u0010W\u001a\u00020X2\b\u0010Y\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010Z\u001a\u00020[H\u00d6\u0001J	\u0010\\u001a\u00020\u0013H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b"\u0010#R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b&\u0010%R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b'\u0010%R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b(\u0010%R\u0011\u0010	\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b)\u0010%R\u0011\u0010
                                                   \u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b*\u0010%R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b+\u0010%R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b,\u0010%R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b-\u0010%R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b.\u0010%R\u0011\u0010\u000f\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b/\u0010%R\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b0\u0010%R\u0011\u0010\u0011\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b1\u0010%R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b
                                                   \u0000\u001a\u0004\b2\u00103R\u0011\u0010\u0014\u001a\u00020\u0013¢\u0006\b
                                                   \u0000\u001a\u0004\b4\u00103R\u0011\u0010\u0015\u001a\u00020\u0013¢\u0006\b
                                                   \u0000\u001a\u0004\b5\u00103R\u0011\u0010\u0016\u001a\u00020\u0013¢\u0006\b
                                                   \u0000\u001a\u0004\b6\u00103R\u0011\u0010\u0017\u001a\u00020\u0013¢\u0006\b
                                                   \u0000\u001a\u0004\b7\u00103R\u001d\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00050\u0019¢\u0006\b
                                                   \u0000\u001a\u0004\b8\u00109R\u0011\u0010\u001b\u001a\u00020\u001c¢\u0006\b
                                                   \u0000\u001a\u0004\b:\u0010;R\u0011\u0010\u001d\u001a\u00020\u001c¢\u0006\b
                                                   \u0000\u001a\u0004\b<\u0010;R\u0011\u0010\u001e\u001a\u00020\u001f¢\u0006\b
                                                   \u0000\u001a\u0004\b=\u0010>¨\u0006]""" }, d2 = { "Lru/elementcraft/grant/configuration/Configuration;", "", "mariadb", "Lru/elementcraft/commons/universal/configuration/configurate/type/MariaDBConfiguration;", "messageAlreadyGivenElement", "Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "messageSomeoneAlreadyGaveElementToThisPlayer", "messageAlreadyHasElement", "messagePlayerDoesNotHaveAnyElement", "messageTooMuchGivenElements", "messageError", "messageGaveFrom", "messageGaveTo", "messageJoinNotify", "messageElementExpired", "messageWait", "messageDonateAlreadyAssigned", "messageTargetAlreadyHasDonateAssigned", "messageDonateExpired", "", "messageDonateJoinNotify", "messageGaveIssuer", "messageGaveTarget", "invalidElement", "elementTranslations", "", "Lru/elementcraft/grant/ElementWrapper;", "checkPeriod", "Ljava/time/Duration;", "elementGivePeriod", "gui", "Lru/elementcraft/grant/configuration/GrantElementGuiConfiguration;", "<init>", "(Lru/elementcraft/commons/universal/configuration/configurate/type/MariaDBConfiguration;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/time/Duration;Ljava/time/Duration;Lru/elementcraft/grant/configuration/GrantElementGuiConfiguration;)V", "getMariadb", "()Lru/elementcraft/commons/universal/configuration/configurate/type/MariaDBConfiguration;", "getMessageAlreadyGivenElement", "()Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "getMessageSomeoneAlreadyGaveElementToThisPlayer", "getMessageAlreadyHasElement", "getMessagePlayerDoesNotHaveAnyElement", "getMessageTooMuchGivenElements", "getMessageError", "getMessageGaveFrom", "getMessageGaveTo", "getMessageJoinNotify", "getMessageElementExpired", "getMessageWait", "getMessageDonateAlreadyAssigned", "getMessageTargetAlreadyHasDonateAssigned", "getMessageDonateExpired", "()Ljava/lang/String;", "getMessageDonateJoinNotify", "getMessageGaveIssuer", "getMessageGaveTarget", "getInvalidElement", "getElementTranslations", "()Ljava/util/Map;", "getCheckPeriod", "()Ljava/time/Duration;", "getElementGivePeriod", "getGui", "()Lru/elementcraft/grant/configuration/GrantElementGuiConfiguration;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "copy", "equals", "", "other", "hashCode", "", "toString", "element-grant" })
public final class Configuration
{
    @NotNull
    private final MariaDBConfiguration mariadb;
    @NotNull
    private final ComponentWrapper messageAlreadyGivenElement;
    @NotNull
    private final ComponentWrapper messageSomeoneAlreadyGaveElementToThisPlayer;
    @NotNull
    private final ComponentWrapper messageAlreadyHasElement;
    @NotNull
    private final ComponentWrapper messagePlayerDoesNotHaveAnyElement;
    @NotNull
    private final ComponentWrapper messageTooMuchGivenElements;
    @NotNull
    private final ComponentWrapper messageError;
    @NotNull
    private final ComponentWrapper messageGaveFrom;
    @NotNull
    private final ComponentWrapper messageGaveTo;
    @NotNull
    private final ComponentWrapper messageJoinNotify;
    @NotNull
    private final ComponentWrapper messageElementExpired;
    @NotNull
    private final ComponentWrapper messageWait;
    @NotNull
    private final ComponentWrapper messageDonateAlreadyAssigned;
    @NotNull
    private final ComponentWrapper messageTargetAlreadyHasDonateAssigned;
    @NotNull
    private final String messageDonateExpired;
    @NotNull
    private final String messageDonateJoinNotify;
    @NotNull
    private final String messageGaveIssuer;
    @NotNull
    private final String messageGaveTarget;
    @NotNull
    private final String invalidElement;
    @NotNull
    private final Map<ElementWrapper, ComponentWrapper> elementTranslations;
    @NotNull
    private final Duration checkPeriod;
    @NotNull
    private final Duration elementGivePeriod;
    @NotNull
    private final GrantElementGuiConfiguration gui;
    
    public Configuration(@NotNull final MariaDBConfiguration mariadb, @NotNull final ComponentWrapper messageAlreadyGivenElement, @NotNull final ComponentWrapper messageSomeoneAlreadyGaveElementToThisPlayer, @NotNull final ComponentWrapper messageAlreadyHasElement, @NotNull final ComponentWrapper messagePlayerDoesNotHaveAnyElement, @NotNull final ComponentWrapper messageTooMuchGivenElements, @NotNull final ComponentWrapper messageError, @NotNull final ComponentWrapper messageGaveFrom, @NotNull final ComponentWrapper messageGaveTo, @NotNull final ComponentWrapper messageJoinNotify, @NotNull final ComponentWrapper messageElementExpired, @NotNull final ComponentWrapper messageWait, @NotNull final ComponentWrapper messageDonateAlreadyAssigned, @NotNull final ComponentWrapper messageTargetAlreadyHasDonateAssigned, @NotNull final String messageDonateExpired, @NotNull final String messageDonateJoinNotify, @NotNull final String messageGaveIssuer, @NotNull final String messageGaveTarget, @NotNull final String invalidElement, @NotNull final Map<ElementWrapper, ComponentWrapper> elementTranslations, @NotNull final Duration checkPeriod, @NotNull final Duration elementGivePeriod, @NotNull final GrantElementGuiConfiguration gui) {
        Intrinsics.checkNotNullParameter((Object)mariadb, "mariadb");
        Intrinsics.checkNotNullParameter((Object)messageAlreadyGivenElement, "messageAlreadyGivenElement");
        Intrinsics.checkNotNullParameter((Object)messageSomeoneAlreadyGaveElementToThisPlayer, "messageSomeoneAlreadyGaveElementToThisPlayer");
        Intrinsics.checkNotNullParameter((Object)messageAlreadyHasElement, "messageAlreadyHasElement");
        Intrinsics.checkNotNullParameter((Object)messagePlayerDoesNotHaveAnyElement, "messagePlayerDoesNotHaveAnyElement");
        Intrinsics.checkNotNullParameter((Object)messageTooMuchGivenElements, "messageTooMuchGivenElements");
        Intrinsics.checkNotNullParameter((Object)messageError, "messageError");
        Intrinsics.checkNotNullParameter((Object)messageGaveFrom, "messageGaveFrom");
        Intrinsics.checkNotNullParameter((Object)messageGaveTo, "messageGaveTo");
        Intrinsics.checkNotNullParameter((Object)messageJoinNotify, "messageJoinNotify");
        Intrinsics.checkNotNullParameter((Object)messageElementExpired, "messageElementExpired");
        Intrinsics.checkNotNullParameter((Object)messageWait, "messageWait");
        Intrinsics.checkNotNullParameter((Object)messageDonateAlreadyAssigned, "messageDonateAlreadyAssigned");
        Intrinsics.checkNotNullParameter((Object)messageTargetAlreadyHasDonateAssigned, "messageTargetAlreadyHasDonateAssigned");
        Intrinsics.checkNotNullParameter((Object)messageDonateExpired, "messageDonateExpired");
        Intrinsics.checkNotNullParameter((Object)messageDonateJoinNotify, "messageDonateJoinNotify");
        Intrinsics.checkNotNullParameter((Object)messageGaveIssuer, "messageGaveIssuer");
        Intrinsics.checkNotNullParameter((Object)messageGaveTarget, "messageGaveTarget");
        Intrinsics.checkNotNullParameter((Object)invalidElement, "invalidElement");
        Intrinsics.checkNotNullParameter((Object)elementTranslations, "elementTranslations");
        Intrinsics.checkNotNullParameter((Object)checkPeriod, "checkPeriod");
        Intrinsics.checkNotNullParameter((Object)elementGivePeriod, "elementGivePeriod");
        Intrinsics.checkNotNullParameter((Object)gui, "gui");
        this.mariadb = mariadb;
        this.messageAlreadyGivenElement = messageAlreadyGivenElement;
        this.messageSomeoneAlreadyGaveElementToThisPlayer = messageSomeoneAlreadyGaveElementToThisPlayer;
        this.messageAlreadyHasElement = messageAlreadyHasElement;
        this.messagePlayerDoesNotHaveAnyElement = messagePlayerDoesNotHaveAnyElement;
        this.messageTooMuchGivenElements = messageTooMuchGivenElements;
        this.messageError = messageError;
        this.messageGaveFrom = messageGaveFrom;
        this.messageGaveTo = messageGaveTo;
        this.messageJoinNotify = messageJoinNotify;
        this.messageElementExpired = messageElementExpired;
        this.messageWait = messageWait;
        this.messageDonateAlreadyAssigned = messageDonateAlreadyAssigned;
        this.messageTargetAlreadyHasDonateAssigned = messageTargetAlreadyHasDonateAssigned;
        this.messageDonateExpired = messageDonateExpired;
        this.messageDonateJoinNotify = messageDonateJoinNotify;
        this.messageGaveIssuer = messageGaveIssuer;
        this.messageGaveTarget = messageGaveTarget;
        this.invalidElement = invalidElement;
        this.elementTranslations = elementTranslations;
        this.checkPeriod = checkPeriod;
        this.elementGivePeriod = elementGivePeriod;
        this.gui = gui;
    }
    
    @NotNull
    public final MariaDBConfiguration getMariadb() {
        return this.mariadb;
    }
    
    @NotNull
    public final ComponentWrapper getMessageAlreadyGivenElement() {
        return this.messageAlreadyGivenElement;
    }
    
    @NotNull
    public final ComponentWrapper getMessageSomeoneAlreadyGaveElementToThisPlayer() {
        return this.messageSomeoneAlreadyGaveElementToThisPlayer;
    }
    
    @NotNull
    public final ComponentWrapper getMessageAlreadyHasElement() {
        return this.messageAlreadyHasElement;
    }
    
    @NotNull
    public final ComponentWrapper getMessagePlayerDoesNotHaveAnyElement() {
        return this.messagePlayerDoesNotHaveAnyElement;
    }
    
    @NotNull
    public final ComponentWrapper getMessageTooMuchGivenElements() {
        return this.messageTooMuchGivenElements;
    }
    
    @NotNull
    public final ComponentWrapper getMessageError() {
        return this.messageError;
    }
    
    @NotNull
    public final ComponentWrapper getMessageGaveFrom() {
        return this.messageGaveFrom;
    }
    
    @NotNull
    public final ComponentWrapper getMessageGaveTo() {
        return this.messageGaveTo;
    }
    
    @NotNull
    public final ComponentWrapper getMessageJoinNotify() {
        return this.messageJoinNotify;
    }
    
    @NotNull
    public final ComponentWrapper getMessageElementExpired() {
        return this.messageElementExpired;
    }
    
    @NotNull
    public final ComponentWrapper getMessageWait() {
        return this.messageWait;
    }
    
    @NotNull
    public final ComponentWrapper getMessageDonateAlreadyAssigned() {
        return this.messageDonateAlreadyAssigned;
    }
    
    @NotNull
    public final ComponentWrapper getMessageTargetAlreadyHasDonateAssigned() {
        return this.messageTargetAlreadyHasDonateAssigned;
    }
    
    @NotNull
    public final String getMessageDonateExpired() {
        return this.messageDonateExpired;
    }
    
    @NotNull
    public final String getMessageDonateJoinNotify() {
        return this.messageDonateJoinNotify;
    }
    
    @NotNull
    public final String getMessageGaveIssuer() {
        return this.messageGaveIssuer;
    }
    
    @NotNull
    public final String getMessageGaveTarget() {
        return this.messageGaveTarget;
    }
    
    @NotNull
    public final String getInvalidElement() {
        return this.invalidElement;
    }
    
    @NotNull
    public final Map<ElementWrapper, ComponentWrapper> getElementTranslations() {
        return this.elementTranslations;
    }
    
    @NotNull
    public final Duration getCheckPeriod() {
        return this.checkPeriod;
    }
    
    @NotNull
    public final Duration getElementGivePeriod() {
        return this.elementGivePeriod;
    }
    
    @NotNull
    public final GrantElementGuiConfiguration getGui() {
        return this.gui;
    }
    
    @NotNull
    public final MariaDBConfiguration component1() {
        return this.mariadb;
    }
    
    @NotNull
    public final ComponentWrapper component2() {
        return this.messageAlreadyGivenElement;
    }
    
    @NotNull
    public final ComponentWrapper component3() {
        return this.messageSomeoneAlreadyGaveElementToThisPlayer;
    }
    
    @NotNull
    public final ComponentWrapper component4() {
        return this.messageAlreadyHasElement;
    }
    
    @NotNull
    public final ComponentWrapper component5() {
        return this.messagePlayerDoesNotHaveAnyElement;
    }
    
    @NotNull
    public final ComponentWrapper component6() {
        return this.messageTooMuchGivenElements;
    }
    
    @NotNull
    public final ComponentWrapper component7() {
        return this.messageError;
    }
    
    @NotNull
    public final ComponentWrapper component8() {
        return this.messageGaveFrom;
    }
    
    @NotNull
    public final ComponentWrapper component9() {
        return this.messageGaveTo;
    }
    
    @NotNull
    public final ComponentWrapper component10() {
        return this.messageJoinNotify;
    }
    
    @NotNull
    public final ComponentWrapper component11() {
        return this.messageElementExpired;
    }
    
    @NotNull
    public final ComponentWrapper component12() {
        return this.messageWait;
    }
    
    @NotNull
    public final ComponentWrapper component13() {
        return this.messageDonateAlreadyAssigned;
    }
    
    @NotNull
    public final ComponentWrapper component14() {
        return this.messageTargetAlreadyHasDonateAssigned;
    }
    
    @NotNull
    public final String component15() {
        return this.messageDonateExpired;
    }
    
    @NotNull
    public final String component16() {
        return this.messageDonateJoinNotify;
    }
    
    @NotNull
    public final String component17() {
        return this.messageGaveIssuer;
    }
    
    @NotNull
    public final String component18() {
        return this.messageGaveTarget;
    }
    
    @NotNull
    public final String component19() {
        return this.invalidElement;
    }
    
    @NotNull
    public final Map<ElementWrapper, ComponentWrapper> component20() {
        return this.elementTranslations;
    }
    
    @NotNull
    public final Duration component21() {
        return this.checkPeriod;
    }
    
    @NotNull
    public final Duration component22() {
        return this.elementGivePeriod;
    }
    
    @NotNull
    public final GrantElementGuiConfiguration component23() {
        return this.gui;
    }
    
    @NotNull
    public final Configuration copy(@NotNull final MariaDBConfiguration mariadb, @NotNull final ComponentWrapper messageAlreadyGivenElement, @NotNull final ComponentWrapper messageSomeoneAlreadyGaveElementToThisPlayer, @NotNull final ComponentWrapper messageAlreadyHasElement, @NotNull final ComponentWrapper messagePlayerDoesNotHaveAnyElement, @NotNull final ComponentWrapper messageTooMuchGivenElements, @NotNull final ComponentWrapper messageError, @NotNull final ComponentWrapper messageGaveFrom, @NotNull final ComponentWrapper messageGaveTo, @NotNull final ComponentWrapper messageJoinNotify, @NotNull final ComponentWrapper messageElementExpired, @NotNull final ComponentWrapper messageWait, @NotNull final ComponentWrapper messageDonateAlreadyAssigned, @NotNull final ComponentWrapper messageTargetAlreadyHasDonateAssigned, @NotNull final String messageDonateExpired, @NotNull final String messageDonateJoinNotify, @NotNull final String messageGaveIssuer, @NotNull final String messageGaveTarget, @NotNull final String invalidElement, @NotNull final Map<ElementWrapper, ComponentWrapper> elementTranslations, @NotNull final Duration checkPeriod, @NotNull final Duration elementGivePeriod, @NotNull final GrantElementGuiConfiguration gui) {
        Intrinsics.checkNotNullParameter((Object)mariadb, "mariadb");
        Intrinsics.checkNotNullParameter((Object)messageAlreadyGivenElement, "messageAlreadyGivenElement");
        Intrinsics.checkNotNullParameter((Object)messageSomeoneAlreadyGaveElementToThisPlayer, "messageSomeoneAlreadyGaveElementToThisPlayer");
        Intrinsics.checkNotNullParameter((Object)messageAlreadyHasElement, "messageAlreadyHasElement");
        Intrinsics.checkNotNullParameter((Object)messagePlayerDoesNotHaveAnyElement, "messagePlayerDoesNotHaveAnyElement");
        Intrinsics.checkNotNullParameter((Object)messageTooMuchGivenElements, "messageTooMuchGivenElements");
        Intrinsics.checkNotNullParameter((Object)messageError, "messageError");
        Intrinsics.checkNotNullParameter((Object)messageGaveFrom, "messageGaveFrom");
        Intrinsics.checkNotNullParameter((Object)messageGaveTo, "messageGaveTo");
        Intrinsics.checkNotNullParameter((Object)messageJoinNotify, "messageJoinNotify");
        Intrinsics.checkNotNullParameter((Object)messageElementExpired, "messageElementExpired");
        Intrinsics.checkNotNullParameter((Object)messageWait, "messageWait");
        Intrinsics.checkNotNullParameter((Object)messageDonateAlreadyAssigned, "messageDonateAlreadyAssigned");
        Intrinsics.checkNotNullParameter((Object)messageTargetAlreadyHasDonateAssigned, "messageTargetAlreadyHasDonateAssigned");
        Intrinsics.checkNotNullParameter((Object)messageDonateExpired, "messageDonateExpired");
        Intrinsics.checkNotNullParameter((Object)messageDonateJoinNotify, "messageDonateJoinNotify");
        Intrinsics.checkNotNullParameter((Object)messageGaveIssuer, "messageGaveIssuer");
        Intrinsics.checkNotNullParameter((Object)messageGaveTarget, "messageGaveTarget");
        Intrinsics.checkNotNullParameter((Object)invalidElement, "invalidElement");
        Intrinsics.checkNotNullParameter((Object)elementTranslations, "elementTranslations");
        Intrinsics.checkNotNullParameter((Object)checkPeriod, "checkPeriod");
        Intrinsics.checkNotNullParameter((Object)elementGivePeriod, "elementGivePeriod");
        Intrinsics.checkNotNullParameter((Object)gui, "gui");
        return new Configuration(mariadb, messageAlreadyGivenElement, messageSomeoneAlreadyGaveElementToThisPlayer, messageAlreadyHasElement, messagePlayerDoesNotHaveAnyElement, messageTooMuchGivenElements, messageError, messageGaveFrom, messageGaveTo, messageJoinNotify, messageElementExpired, messageWait, messageDonateAlreadyAssigned, messageTargetAlreadyHasDonateAssigned, messageDonateExpired, messageDonateJoinNotify, messageGaveIssuer, messageGaveTarget, invalidElement, elementTranslations, checkPeriod, elementGivePeriod, gui);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "Configuration(mariadb=" + this.mariadb + ", messageAlreadyGivenElement=" + this.messageAlreadyGivenElement + ", messageSomeoneAlreadyGaveElementToThisPlayer=" + this.messageSomeoneAlreadyGaveElementToThisPlayer + ", messageAlreadyHasElement=" + this.messageAlreadyHasElement + ", messagePlayerDoesNotHaveAnyElement=" + this.messagePlayerDoesNotHaveAnyElement + ", messageTooMuchGivenElements=" + this.messageTooMuchGivenElements + ", messageError=" + this.messageError + ", messageGaveFrom=" + this.messageGaveFrom + ", messageGaveTo=" + this.messageGaveTo + ", messageJoinNotify=" + this.messageJoinNotify + ", messageElementExpired=" + this.messageElementExpired + ", messageWait=" + this.messageWait + ", messageDonateAlreadyAssigned=" + this.messageDonateAlreadyAssigned + ", messageTargetAlreadyHasDonateAssigned=" + this.messageTargetAlreadyHasDonateAssigned + ", messageDonateExpired=" + this.messageDonateExpired + ", messageDonateJoinNotify=" + this.messageDonateJoinNotify + ", messageGaveIssuer=" + this.messageGaveIssuer + ", messageGaveTarget=" + this.messageGaveTarget + ", invalidElement=" + this.invalidElement + ", elementTranslations=" + this.elementTranslations + ", checkPeriod=" + this.checkPeriod + ", elementGivePeriod=" + this.elementGivePeriod + ", gui=" + this.gui;
    }
    
    @Override
    public int hashCode() {
        int result = this.mariadb.hashCode();
        result = result * 31 + this.messageAlreadyGivenElement.hashCode();
        result = result * 31 + this.messageSomeoneAlreadyGaveElementToThisPlayer.hashCode();
        result = result * 31 + this.messageAlreadyHasElement.hashCode();
        result = result * 31 + this.messagePlayerDoesNotHaveAnyElement.hashCode();
        result = result * 31 + this.messageTooMuchGivenElements.hashCode();
        result = result * 31 + this.messageError.hashCode();
        result = result * 31 + this.messageGaveFrom.hashCode();
        result = result * 31 + this.messageGaveTo.hashCode();
        result = result * 31 + this.messageJoinNotify.hashCode();
        result = result * 31 + this.messageElementExpired.hashCode();
        result = result * 31 + this.messageWait.hashCode();
        result = result * 31 + this.messageDonateAlreadyAssigned.hashCode();
        result = result * 31 + this.messageTargetAlreadyHasDonateAssigned.hashCode();
        result = result * 31 + this.messageDonateExpired.hashCode();
        result = result * 31 + this.messageDonateJoinNotify.hashCode();
        result = result * 31 + this.messageGaveIssuer.hashCode();
        result = result * 31 + this.messageGaveTarget.hashCode();
        result = result * 31 + this.invalidElement.hashCode();
        result = result * 31 + this.elementTranslations.hashCode();
        result = result * 31 + this.checkPeriod.hashCode();
        result = result * 31 + this.elementGivePeriod.hashCode();
        result = result * 31 + this.gui.hashCode();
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
        return Intrinsics.areEqual((Object)this.mariadb, (Object)configuration.mariadb) && Intrinsics.areEqual((Object)this.messageAlreadyGivenElement, (Object)configuration.messageAlreadyGivenElement) && Intrinsics.areEqual((Object)this.messageSomeoneAlreadyGaveElementToThisPlayer, (Object)configuration.messageSomeoneAlreadyGaveElementToThisPlayer) && Intrinsics.areEqual((Object)this.messageAlreadyHasElement, (Object)configuration.messageAlreadyHasElement) && Intrinsics.areEqual((Object)this.messagePlayerDoesNotHaveAnyElement, (Object)configuration.messagePlayerDoesNotHaveAnyElement) && Intrinsics.areEqual((Object)this.messageTooMuchGivenElements, (Object)configuration.messageTooMuchGivenElements) && Intrinsics.areEqual((Object)this.messageError, (Object)configuration.messageError) && Intrinsics.areEqual((Object)this.messageGaveFrom, (Object)configuration.messageGaveFrom) && Intrinsics.areEqual((Object)this.messageGaveTo, (Object)configuration.messageGaveTo) && Intrinsics.areEqual((Object)this.messageJoinNotify, (Object)configuration.messageJoinNotify) && Intrinsics.areEqual((Object)this.messageElementExpired, (Object)configuration.messageElementExpired) && Intrinsics.areEqual((Object)this.messageWait, (Object)configuration.messageWait) && Intrinsics.areEqual((Object)this.messageDonateAlreadyAssigned, (Object)configuration.messageDonateAlreadyAssigned) && Intrinsics.areEqual((Object)this.messageTargetAlreadyHasDonateAssigned, (Object)configuration.messageTargetAlreadyHasDonateAssigned) && Intrinsics.areEqual((Object)this.messageDonateExpired, (Object)configuration.messageDonateExpired) && Intrinsics.areEqual((Object)this.messageDonateJoinNotify, (Object)configuration.messageDonateJoinNotify) && Intrinsics.areEqual((Object)this.messageGaveIssuer, (Object)configuration.messageGaveIssuer) && Intrinsics.areEqual((Object)this.messageGaveTarget, (Object)configuration.messageGaveTarget) && Intrinsics.areEqual((Object)this.invalidElement, (Object)configuration.invalidElement) && Intrinsics.areEqual((Object)this.elementTranslations, (Object)configuration.elementTranslations) && Intrinsics.areEqual((Object)this.checkPeriod, (Object)configuration.checkPeriod) && Intrinsics.areEqual((Object)this.elementGivePeriod, (Object)configuration.elementGivePeriod) && Intrinsics.areEqual((Object)this.gui, (Object)configuration.gui);
    }
    
    public Configuration() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 8388607, null);
    }
}
