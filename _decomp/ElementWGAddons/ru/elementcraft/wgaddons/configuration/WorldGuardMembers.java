// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.wgaddons.configuration;

import org.jetbrains.annotations.Nullable;
import net.kyori.adventure.text.TextComponent;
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
                                                   \u0002\b%
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000\b\u0087\b\u0018\u00002\u00020\u0001Bu\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010	\u001a\u00020\u0003\u0012\b\b\u0002\u0010
                                                   \u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ	\u0010\u001c\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u001d\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u001e\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u001f\u001a\u00020\u0003H\u00c6\u0003J	\u0010 \u001a\u00020\u0003H\u00c6\u0003J	\u0010!\u001a\u00020\u0003H\u00c6\u0003J	\u0010"\u001a\u00020\u0003H\u00c6\u0003J	\u0010#\u001a\u00020\u0003H\u00c6\u0003J	\u0010$\u001a\u00020\u0003H\u00c6\u0003J	\u0010%\u001a\u00020\u0003H\u00c6\u0003J	\u0010&\u001a\u00020\u0003H\u00c6\u0003Jw\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010	\u001a\u00020\u00032\b\b\u0002\u0010
                                                   \u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010+\u001a\u00020,H\u00d6\u0001J	\u0010-\u001a\u00020.H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010	\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010
                                                   \u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0018\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0019\u0010\u0011R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001a\u0010\u0011R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001b\u0010\u0011¨\u0006/""" }, d2 = { "Lru/elementcraft/wgaddons/configuration/WorldGuardMembers;", "", "regionNotFound", "Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "playerNotFound", "noPermissions", "successfullyAddMember", "successfullyRemoveMember", "successfullyAddOwner", "successfullyRemoveOwner", "memberAlreadyExists", "ownerAlreadyExists", "memberNotExists", "ownerNotExists", "<init>", "(Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;)V", "getRegionNotFound", "()Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "getPlayerNotFound", "getNoPermissions", "getSuccessfullyAddMember", "getSuccessfullyRemoveMember", "getSuccessfullyAddOwner", "getSuccessfullyRemoveOwner", "getMemberAlreadyExists", "getOwnerAlreadyExists", "getMemberNotExists", "getOwnerNotExists", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "hashCode", "", "toString", "", "element-wg-addons" })
public final class WorldGuardMembers
{
    @NotNull
    private final ComponentWrapper regionNotFound;
    @NotNull
    private final ComponentWrapper playerNotFound;
    @NotNull
    private final ComponentWrapper noPermissions;
    @NotNull
    private final ComponentWrapper successfullyAddMember;
    @NotNull
    private final ComponentWrapper successfullyRemoveMember;
    @NotNull
    private final ComponentWrapper successfullyAddOwner;
    @NotNull
    private final ComponentWrapper successfullyRemoveOwner;
    @NotNull
    private final ComponentWrapper memberAlreadyExists;
    @NotNull
    private final ComponentWrapper ownerAlreadyExists;
    @NotNull
    private final ComponentWrapper memberNotExists;
    @NotNull
    private final ComponentWrapper ownerNotExists;
    
    public WorldGuardMembers(@NotNull final ComponentWrapper regionNotFound, @NotNull final ComponentWrapper playerNotFound, @NotNull final ComponentWrapper noPermissions, @NotNull final ComponentWrapper successfullyAddMember, @NotNull final ComponentWrapper successfullyRemoveMember, @NotNull final ComponentWrapper successfullyAddOwner, @NotNull final ComponentWrapper successfullyRemoveOwner, @NotNull final ComponentWrapper memberAlreadyExists, @NotNull final ComponentWrapper ownerAlreadyExists, @NotNull final ComponentWrapper memberNotExists, @NotNull final ComponentWrapper ownerNotExists) {
        Intrinsics.checkNotNullParameter((Object)regionNotFound, "regionNotFound");
        Intrinsics.checkNotNullParameter((Object)playerNotFound, "playerNotFound");
        Intrinsics.checkNotNullParameter((Object)noPermissions, "noPermissions");
        Intrinsics.checkNotNullParameter((Object)successfullyAddMember, "successfullyAddMember");
        Intrinsics.checkNotNullParameter((Object)successfullyRemoveMember, "successfullyRemoveMember");
        Intrinsics.checkNotNullParameter((Object)successfullyAddOwner, "successfullyAddOwner");
        Intrinsics.checkNotNullParameter((Object)successfullyRemoveOwner, "successfullyRemoveOwner");
        Intrinsics.checkNotNullParameter((Object)memberAlreadyExists, "memberAlreadyExists");
        Intrinsics.checkNotNullParameter((Object)ownerAlreadyExists, "ownerAlreadyExists");
        Intrinsics.checkNotNullParameter((Object)memberNotExists, "memberNotExists");
        Intrinsics.checkNotNullParameter((Object)ownerNotExists, "ownerNotExists");
        this.regionNotFound = regionNotFound;
        this.playerNotFound = playerNotFound;
        this.noPermissions = noPermissions;
        this.successfullyAddMember = successfullyAddMember;
        this.successfullyRemoveMember = successfullyRemoveMember;
        this.successfullyAddOwner = successfullyAddOwner;
        this.successfullyRemoveOwner = successfullyRemoveOwner;
        this.memberAlreadyExists = memberAlreadyExists;
        this.ownerAlreadyExists = ownerAlreadyExists;
        this.memberNotExists = memberNotExists;
        this.ownerNotExists = ownerNotExists;
    }
    
    @NotNull
    public final ComponentWrapper getRegionNotFound() {
        return this.regionNotFound;
    }
    
    @NotNull
    public final ComponentWrapper getPlayerNotFound() {
        return this.playerNotFound;
    }
    
    @NotNull
    public final ComponentWrapper getNoPermissions() {
        return this.noPermissions;
    }
    
    @NotNull
    public final ComponentWrapper getSuccessfullyAddMember() {
        return this.successfullyAddMember;
    }
    
    @NotNull
    public final ComponentWrapper getSuccessfullyRemoveMember() {
        return this.successfullyRemoveMember;
    }
    
    @NotNull
    public final ComponentWrapper getSuccessfullyAddOwner() {
        return this.successfullyAddOwner;
    }
    
    @NotNull
    public final ComponentWrapper getSuccessfullyRemoveOwner() {
        return this.successfullyRemoveOwner;
    }
    
    @NotNull
    public final ComponentWrapper getMemberAlreadyExists() {
        return this.memberAlreadyExists;
    }
    
    @NotNull
    public final ComponentWrapper getOwnerAlreadyExists() {
        return this.ownerAlreadyExists;
    }
    
    @NotNull
    public final ComponentWrapper getMemberNotExists() {
        return this.memberNotExists;
    }
    
    @NotNull
    public final ComponentWrapper getOwnerNotExists() {
        return this.ownerNotExists;
    }
    
    @NotNull
    public final ComponentWrapper component1() {
        return this.regionNotFound;
    }
    
    @NotNull
    public final ComponentWrapper component2() {
        return this.playerNotFound;
    }
    
    @NotNull
    public final ComponentWrapper component3() {
        return this.noPermissions;
    }
    
    @NotNull
    public final ComponentWrapper component4() {
        return this.successfullyAddMember;
    }
    
    @NotNull
    public final ComponentWrapper component5() {
        return this.successfullyRemoveMember;
    }
    
    @NotNull
    public final ComponentWrapper component6() {
        return this.successfullyAddOwner;
    }
    
    @NotNull
    public final ComponentWrapper component7() {
        return this.successfullyRemoveOwner;
    }
    
    @NotNull
    public final ComponentWrapper component8() {
        return this.memberAlreadyExists;
    }
    
    @NotNull
    public final ComponentWrapper component9() {
        return this.ownerAlreadyExists;
    }
    
    @NotNull
    public final ComponentWrapper component10() {
        return this.memberNotExists;
    }
    
    @NotNull
    public final ComponentWrapper component11() {
        return this.ownerNotExists;
    }
    
    @NotNull
    public final WorldGuardMembers copy(@NotNull final ComponentWrapper regionNotFound, @NotNull final ComponentWrapper playerNotFound, @NotNull final ComponentWrapper noPermissions, @NotNull final ComponentWrapper successfullyAddMember, @NotNull final ComponentWrapper successfullyRemoveMember, @NotNull final ComponentWrapper successfullyAddOwner, @NotNull final ComponentWrapper successfullyRemoveOwner, @NotNull final ComponentWrapper memberAlreadyExists, @NotNull final ComponentWrapper ownerAlreadyExists, @NotNull final ComponentWrapper memberNotExists, @NotNull final ComponentWrapper ownerNotExists) {
        Intrinsics.checkNotNullParameter((Object)regionNotFound, "regionNotFound");
        Intrinsics.checkNotNullParameter((Object)playerNotFound, "playerNotFound");
        Intrinsics.checkNotNullParameter((Object)noPermissions, "noPermissions");
        Intrinsics.checkNotNullParameter((Object)successfullyAddMember, "successfullyAddMember");
        Intrinsics.checkNotNullParameter((Object)successfullyRemoveMember, "successfullyRemoveMember");
        Intrinsics.checkNotNullParameter((Object)successfullyAddOwner, "successfullyAddOwner");
        Intrinsics.checkNotNullParameter((Object)successfullyRemoveOwner, "successfullyRemoveOwner");
        Intrinsics.checkNotNullParameter((Object)memberAlreadyExists, "memberAlreadyExists");
        Intrinsics.checkNotNullParameter((Object)ownerAlreadyExists, "ownerAlreadyExists");
        Intrinsics.checkNotNullParameter((Object)memberNotExists, "memberNotExists");
        Intrinsics.checkNotNullParameter((Object)ownerNotExists, "ownerNotExists");
        return new WorldGuardMembers(regionNotFound, playerNotFound, noPermissions, successfullyAddMember, successfullyRemoveMember, successfullyAddOwner, successfullyRemoveOwner, memberAlreadyExists, ownerAlreadyExists, memberNotExists, ownerNotExists);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "WorldGuardMembers(regionNotFound=" + this.regionNotFound + ", playerNotFound=" + this.playerNotFound + ", noPermissions=" + this.noPermissions + ", successfullyAddMember=" + this.successfullyAddMember + ", successfullyRemoveMember=" + this.successfullyRemoveMember + ", successfullyAddOwner=" + this.successfullyAddOwner + ", successfullyRemoveOwner=" + this.successfullyRemoveOwner + ", memberAlreadyExists=" + this.memberAlreadyExists + ", ownerAlreadyExists=" + this.ownerAlreadyExists + ", memberNotExists=" + this.memberNotExists + ", ownerNotExists=" + this.ownerNotExists;
    }
    
    @Override
    public int hashCode() {
        int result = this.regionNotFound.hashCode();
        result = result * 31 + this.playerNotFound.hashCode();
        result = result * 31 + this.noPermissions.hashCode();
        result = result * 31 + this.successfullyAddMember.hashCode();
        result = result * 31 + this.successfullyRemoveMember.hashCode();
        result = result * 31 + this.successfullyAddOwner.hashCode();
        result = result * 31 + this.successfullyRemoveOwner.hashCode();
        result = result * 31 + this.memberAlreadyExists.hashCode();
        result = result * 31 + this.ownerAlreadyExists.hashCode();
        result = result * 31 + this.memberNotExists.hashCode();
        result = result * 31 + this.ownerNotExists.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorldGuardMembers)) {
            return false;
        }
        final WorldGuardMembers worldGuardMembers = (WorldGuardMembers)other;
        return Intrinsics.areEqual((Object)this.regionNotFound, (Object)worldGuardMembers.regionNotFound) && Intrinsics.areEqual((Object)this.playerNotFound, (Object)worldGuardMembers.playerNotFound) && Intrinsics.areEqual((Object)this.noPermissions, (Object)worldGuardMembers.noPermissions) && Intrinsics.areEqual((Object)this.successfullyAddMember, (Object)worldGuardMembers.successfullyAddMember) && Intrinsics.areEqual((Object)this.successfullyRemoveMember, (Object)worldGuardMembers.successfullyRemoveMember) && Intrinsics.areEqual((Object)this.successfullyAddOwner, (Object)worldGuardMembers.successfullyAddOwner) && Intrinsics.areEqual((Object)this.successfullyRemoveOwner, (Object)worldGuardMembers.successfullyRemoveOwner) && Intrinsics.areEqual((Object)this.memberAlreadyExists, (Object)worldGuardMembers.memberAlreadyExists) && Intrinsics.areEqual((Object)this.ownerAlreadyExists, (Object)worldGuardMembers.ownerAlreadyExists) && Intrinsics.areEqual((Object)this.memberNotExists, (Object)worldGuardMembers.memberNotExists) && Intrinsics.areEqual((Object)this.ownerNotExists, (Object)worldGuardMembers.ownerNotExists);
    }
    
    public WorldGuardMembers() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }
}
