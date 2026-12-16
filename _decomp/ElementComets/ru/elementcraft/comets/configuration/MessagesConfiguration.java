// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.comets.configuration;

import org.jetbrains.annotations.Nullable;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.minimessage.MiniMessage;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapperKt;
import net.kyori.adventure.text.ComponentLike;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000&
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b(
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u007f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010	\u001a\u00020\u0003\u0012\b\b\u0002\u0010
                                                   \u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0010J	\u0010\u001e\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u001f\u001a\u00020\u0003H\u00c6\u0003J	\u0010 \u001a\u00020\u0003H\u00c6\u0003J	\u0010!\u001a\u00020\u0003H\u00c6\u0003J	\u0010"\u001a\u00020\u0003H\u00c6\u0003J	\u0010#\u001a\u00020\u0003H\u00c6\u0003J	\u0010$\u001a\u00020\u0003H\u00c6\u0003J	\u0010%\u001a\u00020\u0003H\u00c6\u0003J	\u0010&\u001a\u00020\u0003H\u00c6\u0003J	\u0010'\u001a\u00020\u0003H\u00c6\u0003J	\u0010(\u001a\u00020\u0003H\u00c6\u0003J	\u0010)\u001a\u00020\u0003H\u00c6\u0003J\u0081\u0001\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010	\u001a\u00020\u00032\b\b\u0002\u0010
                                                   \u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010.\u001a\u00020/H\u00d6\u0001J	\u00100\u001a\u000201H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010	\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0018\u0010\u0012R\u0011\u0010
                                                   \u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0019\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001a\u0010\u0012R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001b\u0010\u0012R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001c\u0010\u0012R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001d\u0010\u0012¨\u00062""" }, d2 = { "Lru/elementcraft/comets/configuration/MessagesConfiguration;", "", "noPermission", "Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "onCommandBlocked", "onAbilityBlocked", "onRegionCreationBlocked", "onBlockPlaceBlocked", "onBlockBreakBlocked", "onBucketBlocked", "cometAlreadySpawned", "timeUntilNextSpawn", "cometWillSpawnAfter5m", "cometWillSpawnAfter1m", "cometIsSpawning", "<init>", "(Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;)V", "getNoPermission", "()Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "getOnCommandBlocked", "getOnAbilityBlocked", "getOnRegionCreationBlocked", "getOnBlockPlaceBlocked", "getOnBlockBreakBlocked", "getOnBucketBlocked", "getCometAlreadySpawned", "getTimeUntilNextSpawn", "getCometWillSpawnAfter5m", "getCometWillSpawnAfter1m", "getCometIsSpawning", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "", "other", "hashCode", "", "toString", "", "element-comets" })
public final class MessagesConfiguration
{
    @NotNull
    private final ComponentWrapper noPermission;
    @NotNull
    private final ComponentWrapper onCommandBlocked;
    @NotNull
    private final ComponentWrapper onAbilityBlocked;
    @NotNull
    private final ComponentWrapper onRegionCreationBlocked;
    @NotNull
    private final ComponentWrapper onBlockPlaceBlocked;
    @NotNull
    private final ComponentWrapper onBlockBreakBlocked;
    @NotNull
    private final ComponentWrapper onBucketBlocked;
    @NotNull
    private final ComponentWrapper cometAlreadySpawned;
    @NotNull
    private final ComponentWrapper timeUntilNextSpawn;
    @NotNull
    private final ComponentWrapper cometWillSpawnAfter5m;
    @NotNull
    private final ComponentWrapper cometWillSpawnAfter1m;
    @NotNull
    private final ComponentWrapper cometIsSpawning;
    
    public MessagesConfiguration(@NotNull final ComponentWrapper noPermission, @NotNull final ComponentWrapper onCommandBlocked, @NotNull final ComponentWrapper onAbilityBlocked, @NotNull final ComponentWrapper onRegionCreationBlocked, @NotNull final ComponentWrapper onBlockPlaceBlocked, @NotNull final ComponentWrapper onBlockBreakBlocked, @NotNull final ComponentWrapper onBucketBlocked, @NotNull final ComponentWrapper cometAlreadySpawned, @NotNull final ComponentWrapper timeUntilNextSpawn, @NotNull final ComponentWrapper cometWillSpawnAfter5m, @NotNull final ComponentWrapper cometWillSpawnAfter1m, @NotNull final ComponentWrapper cometIsSpawning) {
        Intrinsics.checkNotNullParameter((Object)noPermission, "noPermission");
        Intrinsics.checkNotNullParameter((Object)onCommandBlocked, "onCommandBlocked");
        Intrinsics.checkNotNullParameter((Object)onAbilityBlocked, "onAbilityBlocked");
        Intrinsics.checkNotNullParameter((Object)onRegionCreationBlocked, "onRegionCreationBlocked");
        Intrinsics.checkNotNullParameter((Object)onBlockPlaceBlocked, "onBlockPlaceBlocked");
        Intrinsics.checkNotNullParameter((Object)onBlockBreakBlocked, "onBlockBreakBlocked");
        Intrinsics.checkNotNullParameter((Object)onBucketBlocked, "onBucketBlocked");
        Intrinsics.checkNotNullParameter((Object)cometAlreadySpawned, "cometAlreadySpawned");
        Intrinsics.checkNotNullParameter((Object)timeUntilNextSpawn, "timeUntilNextSpawn");
        Intrinsics.checkNotNullParameter((Object)cometWillSpawnAfter5m, "cometWillSpawnAfter5m");
        Intrinsics.checkNotNullParameter((Object)cometWillSpawnAfter1m, "cometWillSpawnAfter1m");
        Intrinsics.checkNotNullParameter((Object)cometIsSpawning, "cometIsSpawning");
        this.noPermission = noPermission;
        this.onCommandBlocked = onCommandBlocked;
        this.onAbilityBlocked = onAbilityBlocked;
        this.onRegionCreationBlocked = onRegionCreationBlocked;
        this.onBlockPlaceBlocked = onBlockPlaceBlocked;
        this.onBlockBreakBlocked = onBlockBreakBlocked;
        this.onBucketBlocked = onBucketBlocked;
        this.cometAlreadySpawned = cometAlreadySpawned;
        this.timeUntilNextSpawn = timeUntilNextSpawn;
        this.cometWillSpawnAfter5m = cometWillSpawnAfter5m;
        this.cometWillSpawnAfter1m = cometWillSpawnAfter1m;
        this.cometIsSpawning = cometIsSpawning;
    }
    
    @NotNull
    public final ComponentWrapper getNoPermission() {
        return this.noPermission;
    }
    
    @NotNull
    public final ComponentWrapper getOnCommandBlocked() {
        return this.onCommandBlocked;
    }
    
    @NotNull
    public final ComponentWrapper getOnAbilityBlocked() {
        return this.onAbilityBlocked;
    }
    
    @NotNull
    public final ComponentWrapper getOnRegionCreationBlocked() {
        return this.onRegionCreationBlocked;
    }
    
    @NotNull
    public final ComponentWrapper getOnBlockPlaceBlocked() {
        return this.onBlockPlaceBlocked;
    }
    
    @NotNull
    public final ComponentWrapper getOnBlockBreakBlocked() {
        return this.onBlockBreakBlocked;
    }
    
    @NotNull
    public final ComponentWrapper getOnBucketBlocked() {
        return this.onBucketBlocked;
    }
    
    @NotNull
    public final ComponentWrapper getCometAlreadySpawned() {
        return this.cometAlreadySpawned;
    }
    
    @NotNull
    public final ComponentWrapper getTimeUntilNextSpawn() {
        return this.timeUntilNextSpawn;
    }
    
    @NotNull
    public final ComponentWrapper getCometWillSpawnAfter5m() {
        return this.cometWillSpawnAfter5m;
    }
    
    @NotNull
    public final ComponentWrapper getCometWillSpawnAfter1m() {
        return this.cometWillSpawnAfter1m;
    }
    
    @NotNull
    public final ComponentWrapper getCometIsSpawning() {
        return this.cometIsSpawning;
    }
    
    @NotNull
    public final ComponentWrapper component1() {
        return this.noPermission;
    }
    
    @NotNull
    public final ComponentWrapper component2() {
        return this.onCommandBlocked;
    }
    
    @NotNull
    public final ComponentWrapper component3() {
        return this.onAbilityBlocked;
    }
    
    @NotNull
    public final ComponentWrapper component4() {
        return this.onRegionCreationBlocked;
    }
    
    @NotNull
    public final ComponentWrapper component5() {
        return this.onBlockPlaceBlocked;
    }
    
    @NotNull
    public final ComponentWrapper component6() {
        return this.onBlockBreakBlocked;
    }
    
    @NotNull
    public final ComponentWrapper component7() {
        return this.onBucketBlocked;
    }
    
    @NotNull
    public final ComponentWrapper component8() {
        return this.cometAlreadySpawned;
    }
    
    @NotNull
    public final ComponentWrapper component9() {
        return this.timeUntilNextSpawn;
    }
    
    @NotNull
    public final ComponentWrapper component10() {
        return this.cometWillSpawnAfter5m;
    }
    
    @NotNull
    public final ComponentWrapper component11() {
        return this.cometWillSpawnAfter1m;
    }
    
    @NotNull
    public final ComponentWrapper component12() {
        return this.cometIsSpawning;
    }
    
    @NotNull
    public final MessagesConfiguration copy(@NotNull final ComponentWrapper noPermission, @NotNull final ComponentWrapper onCommandBlocked, @NotNull final ComponentWrapper onAbilityBlocked, @NotNull final ComponentWrapper onRegionCreationBlocked, @NotNull final ComponentWrapper onBlockPlaceBlocked, @NotNull final ComponentWrapper onBlockBreakBlocked, @NotNull final ComponentWrapper onBucketBlocked, @NotNull final ComponentWrapper cometAlreadySpawned, @NotNull final ComponentWrapper timeUntilNextSpawn, @NotNull final ComponentWrapper cometWillSpawnAfter5m, @NotNull final ComponentWrapper cometWillSpawnAfter1m, @NotNull final ComponentWrapper cometIsSpawning) {
        Intrinsics.checkNotNullParameter((Object)noPermission, "noPermission");
        Intrinsics.checkNotNullParameter((Object)onCommandBlocked, "onCommandBlocked");
        Intrinsics.checkNotNullParameter((Object)onAbilityBlocked, "onAbilityBlocked");
        Intrinsics.checkNotNullParameter((Object)onRegionCreationBlocked, "onRegionCreationBlocked");
        Intrinsics.checkNotNullParameter((Object)onBlockPlaceBlocked, "onBlockPlaceBlocked");
        Intrinsics.checkNotNullParameter((Object)onBlockBreakBlocked, "onBlockBreakBlocked");
        Intrinsics.checkNotNullParameter((Object)onBucketBlocked, "onBucketBlocked");
        Intrinsics.checkNotNullParameter((Object)cometAlreadySpawned, "cometAlreadySpawned");
        Intrinsics.checkNotNullParameter((Object)timeUntilNextSpawn, "timeUntilNextSpawn");
        Intrinsics.checkNotNullParameter((Object)cometWillSpawnAfter5m, "cometWillSpawnAfter5m");
        Intrinsics.checkNotNullParameter((Object)cometWillSpawnAfter1m, "cometWillSpawnAfter1m");
        Intrinsics.checkNotNullParameter((Object)cometIsSpawning, "cometIsSpawning");
        return new MessagesConfiguration(noPermission, onCommandBlocked, onAbilityBlocked, onRegionCreationBlocked, onBlockPlaceBlocked, onBlockBreakBlocked, onBucketBlocked, cometAlreadySpawned, timeUntilNextSpawn, cometWillSpawnAfter5m, cometWillSpawnAfter1m, cometIsSpawning);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "MessagesConfiguration(noPermission=" + this.noPermission + ", onCommandBlocked=" + this.onCommandBlocked + ", onAbilityBlocked=" + this.onAbilityBlocked + ", onRegionCreationBlocked=" + this.onRegionCreationBlocked + ", onBlockPlaceBlocked=" + this.onBlockPlaceBlocked + ", onBlockBreakBlocked=" + this.onBlockBreakBlocked + ", onBucketBlocked=" + this.onBucketBlocked + ", cometAlreadySpawned=" + this.cometAlreadySpawned + ", timeUntilNextSpawn=" + this.timeUntilNextSpawn + ", cometWillSpawnAfter5m=" + this.cometWillSpawnAfter5m + ", cometWillSpawnAfter1m=" + this.cometWillSpawnAfter1m + ", cometIsSpawning=" + this.cometIsSpawning;
    }
    
    @Override
    public int hashCode() {
        int result = this.noPermission.hashCode();
        result = result * 31 + this.onCommandBlocked.hashCode();
        result = result * 31 + this.onAbilityBlocked.hashCode();
        result = result * 31 + this.onRegionCreationBlocked.hashCode();
        result = result * 31 + this.onBlockPlaceBlocked.hashCode();
        result = result * 31 + this.onBlockBreakBlocked.hashCode();
        result = result * 31 + this.onBucketBlocked.hashCode();
        result = result * 31 + this.cometAlreadySpawned.hashCode();
        result = result * 31 + this.timeUntilNextSpawn.hashCode();
        result = result * 31 + this.cometWillSpawnAfter5m.hashCode();
        result = result * 31 + this.cometWillSpawnAfter1m.hashCode();
        result = result * 31 + this.cometIsSpawning.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessagesConfiguration)) {
            return false;
        }
        final MessagesConfiguration messagesConfiguration = (MessagesConfiguration)other;
        return Intrinsics.areEqual((Object)this.noPermission, (Object)messagesConfiguration.noPermission) && Intrinsics.areEqual((Object)this.onCommandBlocked, (Object)messagesConfiguration.onCommandBlocked) && Intrinsics.areEqual((Object)this.onAbilityBlocked, (Object)messagesConfiguration.onAbilityBlocked) && Intrinsics.areEqual((Object)this.onRegionCreationBlocked, (Object)messagesConfiguration.onRegionCreationBlocked) && Intrinsics.areEqual((Object)this.onBlockPlaceBlocked, (Object)messagesConfiguration.onBlockPlaceBlocked) && Intrinsics.areEqual((Object)this.onBlockBreakBlocked, (Object)messagesConfiguration.onBlockBreakBlocked) && Intrinsics.areEqual((Object)this.onBucketBlocked, (Object)messagesConfiguration.onBucketBlocked) && Intrinsics.areEqual((Object)this.cometAlreadySpawned, (Object)messagesConfiguration.cometAlreadySpawned) && Intrinsics.areEqual((Object)this.timeUntilNextSpawn, (Object)messagesConfiguration.timeUntilNextSpawn) && Intrinsics.areEqual((Object)this.cometWillSpawnAfter5m, (Object)messagesConfiguration.cometWillSpawnAfter5m) && Intrinsics.areEqual((Object)this.cometWillSpawnAfter1m, (Object)messagesConfiguration.cometWillSpawnAfter1m) && Intrinsics.areEqual((Object)this.cometIsSpawning, (Object)messagesConfiguration.cometIsSpawning);
    }
    
    public MessagesConfiguration() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
    }
}
