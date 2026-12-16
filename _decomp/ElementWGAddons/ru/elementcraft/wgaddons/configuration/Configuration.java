// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.wgaddons.configuration;

import org.jetbrains.annotations.Nullable;
import java.time.Duration;
import java.util.Set;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000^
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b%
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002
                                                   \u0002\u0010\b
                                                   \u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bi\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020	\u0012\u0006\u0010
                                                   \u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J	\u00100\u001a\u00020\u0003H\u00c6\u0003J	\u00101\u001a\u00020\u0005H\u00c6\u0003J	\u00102\u001a\u00020\u0007H\u00c6\u0003J	\u00103\u001a\u00020	H\u00c6\u0003J	\u00104\u001a\u00020\u000bH\u00c6\u0003J	\u00105\u001a\u00020\rH\u00c6\u0003J	\u00106\u001a\u00020\u000fH\u00c6\u0003J	\u00107\u001a\u00020\u0011H\u00c6\u0003J	\u00108\u001a\u00020\u0013H\u00c6\u0003J	\u00109\u001a\u00020\u0015H\u00c6\u0003J	\u0010:\u001a\u00020\u0017H\u00c6\u0003Jw\u0010;\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020	2\b\b\u0002\u0010
                                                   \u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u0017H\u00c6\u0001J\u0013\u0010<\u001a\u00020=2\b\u0010>\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010?\u001a\u00020@H\u00d6\u0001J	\u0010A\u001a\u00020\u0013H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\b\u001a\u00020	¢\u0006\b
                                                   \u0000\u001a\u0004\b \u0010!R\u0011\u0010
                                                   \u001a\u00020\u000b¢\u0006\b
                                                   \u0000\u001a\u0004\b"\u0010#R\u0011\u0010\f\u001a\u00020\r¢\u0006\b
                                                   \u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b
                                                   \u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b
                                                   \u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b
                                                   \u0000\u001a\u0004\b*\u0010+R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b
                                                   \u0000\u001a\u0004\b,\u0010-R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b
                                                   \u0000\u001a\u0004\b.\u0010/¨\u0006B""" }, d2 = { "Lru/elementcraft/wgaddons/configuration/Configuration;", "", "sit", "Lru/elementcraft/wgaddons/configuration/Sit;", "afterTeleportProtection", "Lru/elementcraft/wgaddons/configuration/AfterTeleportProtection;", "removeDrop", "Lru/elementcraft/wgaddons/configuration/RemoveDrop;", "fixTp", "Lru/elementcraft/wgaddons/configuration/FixTp;", "personalTransfer", "Lru/elementcraft/wgaddons/configuration/PersonalTransfer;", "shulkerDispense", "Lru/elementcraft/wgaddons/configuration/ShulkerDispense;", "itemRemover", "Lru/elementcraft/wgaddons/configuration/ItemRemover;", "worldGuardMembers", "Lru/elementcraft/wgaddons/configuration/WorldGuardMembers;", "bcaFormat", "", "viewShulker", "Lru/elementcraft/wgaddons/configuration/ViewShulker;", "tooLargeItemFix", "Lru/elementcraft/wgaddons/configuration/TooLargeItemFix;", "<init>", "(Lru/elementcraft/wgaddons/configuration/Sit;Lru/elementcraft/wgaddons/configuration/AfterTeleportProtection;Lru/elementcraft/wgaddons/configuration/RemoveDrop;Lru/elementcraft/wgaddons/configuration/FixTp;Lru/elementcraft/wgaddons/configuration/PersonalTransfer;Lru/elementcraft/wgaddons/configuration/ShulkerDispense;Lru/elementcraft/wgaddons/configuration/ItemRemover;Lru/elementcraft/wgaddons/configuration/WorldGuardMembers;Ljava/lang/String;Lru/elementcraft/wgaddons/configuration/ViewShulker;Lru/elementcraft/wgaddons/configuration/TooLargeItemFix;)V", "getSit", "()Lru/elementcraft/wgaddons/configuration/Sit;", "getAfterTeleportProtection", "()Lru/elementcraft/wgaddons/configuration/AfterTeleportProtection;", "getRemoveDrop", "()Lru/elementcraft/wgaddons/configuration/RemoveDrop;", "getFixTp", "()Lru/elementcraft/wgaddons/configuration/FixTp;", "getPersonalTransfer", "()Lru/elementcraft/wgaddons/configuration/PersonalTransfer;", "getShulkerDispense", "()Lru/elementcraft/wgaddons/configuration/ShulkerDispense;", "getItemRemover", "()Lru/elementcraft/wgaddons/configuration/ItemRemover;", "getWorldGuardMembers", "()Lru/elementcraft/wgaddons/configuration/WorldGuardMembers;", "getBcaFormat", "()Ljava/lang/String;", "getViewShulker", "()Lru/elementcraft/wgaddons/configuration/ViewShulker;", "getTooLargeItemFix", "()Lru/elementcraft/wgaddons/configuration/TooLargeItemFix;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "hashCode", "", "toString", "element-wg-addons" })
public final class Configuration
{
    @NotNull
    private final Sit sit;
    @NotNull
    private final AfterTeleportProtection afterTeleportProtection;
    @NotNull
    private final RemoveDrop removeDrop;
    @NotNull
    private final FixTp fixTp;
    @NotNull
    private final PersonalTransfer personalTransfer;
    @NotNull
    private final ShulkerDispense shulkerDispense;
    @NotNull
    private final ItemRemover itemRemover;
    @NotNull
    private final WorldGuardMembers worldGuardMembers;
    @NotNull
    private final String bcaFormat;
    @NotNull
    private final ViewShulker viewShulker;
    @NotNull
    private final TooLargeItemFix tooLargeItemFix;
    
    public Configuration(@NotNull final Sit sit, @NotNull final AfterTeleportProtection afterTeleportProtection, @NotNull final RemoveDrop removeDrop, @NotNull final FixTp fixTp, @NotNull final PersonalTransfer personalTransfer, @NotNull final ShulkerDispense shulkerDispense, @NotNull final ItemRemover itemRemover, @NotNull final WorldGuardMembers worldGuardMembers, @NotNull final String bcaFormat, @NotNull final ViewShulker viewShulker, @NotNull final TooLargeItemFix tooLargeItemFix) {
        Intrinsics.checkNotNullParameter((Object)sit, "sit");
        Intrinsics.checkNotNullParameter((Object)afterTeleportProtection, "afterTeleportProtection");
        Intrinsics.checkNotNullParameter((Object)removeDrop, "removeDrop");
        Intrinsics.checkNotNullParameter((Object)fixTp, "fixTp");
        Intrinsics.checkNotNullParameter((Object)personalTransfer, "personalTransfer");
        Intrinsics.checkNotNullParameter((Object)shulkerDispense, "shulkerDispense");
        Intrinsics.checkNotNullParameter((Object)itemRemover, "itemRemover");
        Intrinsics.checkNotNullParameter((Object)worldGuardMembers, "worldGuardMembers");
        Intrinsics.checkNotNullParameter((Object)bcaFormat, "bcaFormat");
        Intrinsics.checkNotNullParameter((Object)viewShulker, "viewShulker");
        Intrinsics.checkNotNullParameter((Object)tooLargeItemFix, "tooLargeItemFix");
        this.sit = sit;
        this.afterTeleportProtection = afterTeleportProtection;
        this.removeDrop = removeDrop;
        this.fixTp = fixTp;
        this.personalTransfer = personalTransfer;
        this.shulkerDispense = shulkerDispense;
        this.itemRemover = itemRemover;
        this.worldGuardMembers = worldGuardMembers;
        this.bcaFormat = bcaFormat;
        this.viewShulker = viewShulker;
        this.tooLargeItemFix = tooLargeItemFix;
    }
    
    @NotNull
    public final Sit getSit() {
        return this.sit;
    }
    
    @NotNull
    public final AfterTeleportProtection getAfterTeleportProtection() {
        return this.afterTeleportProtection;
    }
    
    @NotNull
    public final RemoveDrop getRemoveDrop() {
        return this.removeDrop;
    }
    
    @NotNull
    public final FixTp getFixTp() {
        return this.fixTp;
    }
    
    @NotNull
    public final PersonalTransfer getPersonalTransfer() {
        return this.personalTransfer;
    }
    
    @NotNull
    public final ShulkerDispense getShulkerDispense() {
        return this.shulkerDispense;
    }
    
    @NotNull
    public final ItemRemover getItemRemover() {
        return this.itemRemover;
    }
    
    @NotNull
    public final WorldGuardMembers getWorldGuardMembers() {
        return this.worldGuardMembers;
    }
    
    @NotNull
    public final String getBcaFormat() {
        return this.bcaFormat;
    }
    
    @NotNull
    public final ViewShulker getViewShulker() {
        return this.viewShulker;
    }
    
    @NotNull
    public final TooLargeItemFix getTooLargeItemFix() {
        return this.tooLargeItemFix;
    }
    
    @NotNull
    public final Sit component1() {
        return this.sit;
    }
    
    @NotNull
    public final AfterTeleportProtection component2() {
        return this.afterTeleportProtection;
    }
    
    @NotNull
    public final RemoveDrop component3() {
        return this.removeDrop;
    }
    
    @NotNull
    public final FixTp component4() {
        return this.fixTp;
    }
    
    @NotNull
    public final PersonalTransfer component5() {
        return this.personalTransfer;
    }
    
    @NotNull
    public final ShulkerDispense component6() {
        return this.shulkerDispense;
    }
    
    @NotNull
    public final ItemRemover component7() {
        return this.itemRemover;
    }
    
    @NotNull
    public final WorldGuardMembers component8() {
        return this.worldGuardMembers;
    }
    
    @NotNull
    public final String component9() {
        return this.bcaFormat;
    }
    
    @NotNull
    public final ViewShulker component10() {
        return this.viewShulker;
    }
    
    @NotNull
    public final TooLargeItemFix component11() {
        return this.tooLargeItemFix;
    }
    
    @NotNull
    public final Configuration copy(@NotNull final Sit sit, @NotNull final AfterTeleportProtection afterTeleportProtection, @NotNull final RemoveDrop removeDrop, @NotNull final FixTp fixTp, @NotNull final PersonalTransfer personalTransfer, @NotNull final ShulkerDispense shulkerDispense, @NotNull final ItemRemover itemRemover, @NotNull final WorldGuardMembers worldGuardMembers, @NotNull final String bcaFormat, @NotNull final ViewShulker viewShulker, @NotNull final TooLargeItemFix tooLargeItemFix) {
        Intrinsics.checkNotNullParameter((Object)sit, "sit");
        Intrinsics.checkNotNullParameter((Object)afterTeleportProtection, "afterTeleportProtection");
        Intrinsics.checkNotNullParameter((Object)removeDrop, "removeDrop");
        Intrinsics.checkNotNullParameter((Object)fixTp, "fixTp");
        Intrinsics.checkNotNullParameter((Object)personalTransfer, "personalTransfer");
        Intrinsics.checkNotNullParameter((Object)shulkerDispense, "shulkerDispense");
        Intrinsics.checkNotNullParameter((Object)itemRemover, "itemRemover");
        Intrinsics.checkNotNullParameter((Object)worldGuardMembers, "worldGuardMembers");
        Intrinsics.checkNotNullParameter((Object)bcaFormat, "bcaFormat");
        Intrinsics.checkNotNullParameter((Object)viewShulker, "viewShulker");
        Intrinsics.checkNotNullParameter((Object)tooLargeItemFix, "tooLargeItemFix");
        return new Configuration(sit, afterTeleportProtection, removeDrop, fixTp, personalTransfer, shulkerDispense, itemRemover, worldGuardMembers, bcaFormat, viewShulker, tooLargeItemFix);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "Configuration(sit=" + this.sit + ", afterTeleportProtection=" + this.afterTeleportProtection + ", removeDrop=" + this.removeDrop + ", fixTp=" + this.fixTp + ", personalTransfer=" + this.personalTransfer + ", shulkerDispense=" + this.shulkerDispense + ", itemRemover=" + this.itemRemover + ", worldGuardMembers=" + this.worldGuardMembers + ", bcaFormat=" + this.bcaFormat + ", viewShulker=" + this.viewShulker + ", tooLargeItemFix=" + this.tooLargeItemFix;
    }
    
    @Override
    public int hashCode() {
        int result = this.sit.hashCode();
        result = result * 31 + this.afterTeleportProtection.hashCode();
        result = result * 31 + this.removeDrop.hashCode();
        result = result * 31 + this.fixTp.hashCode();
        result = result * 31 + this.personalTransfer.hashCode();
        result = result * 31 + this.shulkerDispense.hashCode();
        result = result * 31 + this.itemRemover.hashCode();
        result = result * 31 + this.worldGuardMembers.hashCode();
        result = result * 31 + this.bcaFormat.hashCode();
        result = result * 31 + this.viewShulker.hashCode();
        result = result * 31 + this.tooLargeItemFix.hashCode();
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
        return Intrinsics.areEqual((Object)this.sit, (Object)configuration.sit) && Intrinsics.areEqual((Object)this.afterTeleportProtection, (Object)configuration.afterTeleportProtection) && Intrinsics.areEqual((Object)this.removeDrop, (Object)configuration.removeDrop) && Intrinsics.areEqual((Object)this.fixTp, (Object)configuration.fixTp) && Intrinsics.areEqual((Object)this.personalTransfer, (Object)configuration.personalTransfer) && Intrinsics.areEqual((Object)this.shulkerDispense, (Object)configuration.shulkerDispense) && Intrinsics.areEqual((Object)this.itemRemover, (Object)configuration.itemRemover) && Intrinsics.areEqual((Object)this.worldGuardMembers, (Object)configuration.worldGuardMembers) && Intrinsics.areEqual((Object)this.bcaFormat, (Object)configuration.bcaFormat) && Intrinsics.areEqual((Object)this.viewShulker, (Object)configuration.viewShulker) && Intrinsics.areEqual((Object)this.tooLargeItemFix, (Object)configuration.tooLargeItemFix);
    }
}
