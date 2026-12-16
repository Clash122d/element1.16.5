// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.shopgiver;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import java.util.UUID;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000>
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0010\b
                                                   \u0002\b\u0002
                                                   \u0002\u0010	
                                                   \u0002\b&
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u000e
                                                   \u0000\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012
                                                   \b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012
                                                   \b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012
                                                   \b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012
                                                   \b\u0002\u0010	\u001a\u0004\u0018\u00010\b\u0012
                                                   \b\u0002\u0010
                                                   \u001a\u0004\u0018\u00010\u000b\u0012
                                                   \b\u0002\u0010\f\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J	\u0010*\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\bH\u00c6\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\bH\u00c6\u0003J\u0010\u0010/\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003¢\u0006\u0002\u0010 J\u000b\u00100\u001a\u0004\u0018\u00010\bH\u00c6\u0003J	\u00101\u001a\u00020\u000eH\u00c6\u0003Jj\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032
                                                   \b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052
                                                   \b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052
                                                   \b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2
                                                   \b\u0002\u0010	\u001a\u0004\u0018\u00010\b2
                                                   \b\u0002\u0010
                                                   \u001a\u0004\u0018\u00010\u000b2
                                                   \b\u0002\u0010\f\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\r\u001a\u00020\u000eH\u00c6\u0001¢\u0006\u0002\u00103J\u0013\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u00107\u001a\u00020\u000bH\u00d6\u0001J	\u00108\u001a\u000209H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b\u0013\u0010\u0014"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b\u0017\u0010\u0014"\u0004\b\u0018\u0010\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b\u0019\u0010\u001a"\u0004\b\u001b\u0010\u001cR\u001c\u0010	\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b\u001d\u0010\u001a"\u0004\b\u001e\u0010\u001cR\u001e\u0010
                                                   \u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010
                                                   \u0002\u0010#\u001a\u0004\b\u001f\u0010 "\u0004\b!\u0010"R\u001c\u0010\f\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b$\u0010\u001a"\u0004\b%\u0010\u001cR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b&\u0010'"\u0004\b(\u0010)¨\u0006:""" }, d2 = { "Lru/elementcraft/shopgiver/AttackerModifier;", "", "uuid", "Ljava/util/UUID;", "suyuki", "Lru/elementcraft/shopgiver/DamageHandler;", "spiritSovoliki", "azula", "Lru/elementcraft/shopgiver/DamageModifier;", "roku", "instantDamage", "", "bendEnchantDamageModifier", "lightningCooldown", "", "<init>", "(Ljava/util/UUID;Lru/elementcraft/shopgiver/DamageHandler;Lru/elementcraft/shopgiver/DamageHandler;Lru/elementcraft/shopgiver/DamageModifier;Lru/elementcraft/shopgiver/DamageModifier;Ljava/lang/Integer;Lru/elementcraft/shopgiver/DamageModifier;J)V", "getUuid", "()Ljava/util/UUID;", "getSuyuki", "()Lru/elementcraft/shopgiver/DamageHandler;", "setSuyuki", "(Lru/elementcraft/shopgiver/DamageHandler;)V", "getSpiritSovoliki", "setSpiritSovoliki", "getAzula", "()Lru/elementcraft/shopgiver/DamageModifier;", "setAzula", "(Lru/elementcraft/shopgiver/DamageModifier;)V", "getRoku", "setRoku", "getInstantDamage", "()Ljava/lang/Integer;", "setInstantDamage", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getBendEnchantDamageModifier", "setBendEnchantDamageModifier", "getLightningCooldown", "()J", "setLightningCooldown", "(J)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/util/UUID;Lru/elementcraft/shopgiver/DamageHandler;Lru/elementcraft/shopgiver/DamageHandler;Lru/elementcraft/shopgiver/DamageModifier;Lru/elementcraft/shopgiver/DamageModifier;Ljava/lang/Integer;Lru/elementcraft/shopgiver/DamageModifier;J)Lru/elementcraft/shopgiver/AttackerModifier;", "equals", "", "other", "hashCode", "toString", "", "element-shop-giver" })
public final class AttackerModifier
{
    @NotNull
    private final UUID uuid;
    @Nullable
    private DamageHandler suyuki;
    @Nullable
    private DamageHandler spiritSovoliki;
    @Nullable
    private DamageModifier azula;
    @Nullable
    private DamageModifier roku;
    @Nullable
    private Integer instantDamage;
    @Nullable
    private DamageModifier bendEnchantDamageModifier;
    private long lightningCooldown;
    
    public AttackerModifier(@NotNull final UUID uuid, @Nullable final DamageHandler suyuki, @Nullable final DamageHandler spiritSovoliki, @Nullable final DamageModifier azula, @Nullable final DamageModifier roku, @Nullable final Integer instantDamage, @Nullable final DamageModifier bendEnchantDamageModifier, final long lightningCooldown) {
        Intrinsics.checkNotNullParameter((Object)uuid, "uuid");
        this.uuid = uuid;
        this.suyuki = suyuki;
        this.spiritSovoliki = spiritSovoliki;
        this.azula = azula;
        this.roku = roku;
        this.instantDamage = instantDamage;
        this.bendEnchantDamageModifier = bendEnchantDamageModifier;
        this.lightningCooldown = lightningCooldown;
    }
    
    @NotNull
    public final UUID getUuid() {
        return this.uuid;
    }
    
    @Nullable
    public final DamageHandler getSuyuki() {
        return this.suyuki;
    }
    
    public final void setSuyuki(@Nullable final DamageHandler <set-?>) {
        this.suyuki = <set-?>;
    }
    
    @Nullable
    public final DamageHandler getSpiritSovoliki() {
        return this.spiritSovoliki;
    }
    
    public final void setSpiritSovoliki(@Nullable final DamageHandler <set-?>) {
        this.spiritSovoliki = <set-?>;
    }
    
    @Nullable
    public final DamageModifier getAzula() {
        return this.azula;
    }
    
    public final void setAzula(@Nullable final DamageModifier <set-?>) {
        this.azula = <set-?>;
    }
    
    @Nullable
    public final DamageModifier getRoku() {
        return this.roku;
    }
    
    public final void setRoku(@Nullable final DamageModifier <set-?>) {
        this.roku = <set-?>;
    }
    
    @Nullable
    public final Integer getInstantDamage() {
        return this.instantDamage;
    }
    
    public final void setInstantDamage(@Nullable final Integer <set-?>) {
        this.instantDamage = <set-?>;
    }
    
    @Nullable
    public final DamageModifier getBendEnchantDamageModifier() {
        return this.bendEnchantDamageModifier;
    }
    
    public final void setBendEnchantDamageModifier(@Nullable final DamageModifier <set-?>) {
        this.bendEnchantDamageModifier = <set-?>;
    }
    
    public final long getLightningCooldown() {
        return this.lightningCooldown;
    }
    
    public final void setLightningCooldown(final long <set-?>) {
        this.lightningCooldown = <set-?>;
    }
    
    @NotNull
    public final UUID component1() {
        return this.uuid;
    }
    
    @Nullable
    public final DamageHandler component2() {
        return this.suyuki;
    }
    
    @Nullable
    public final DamageHandler component3() {
        return this.spiritSovoliki;
    }
    
    @Nullable
    public final DamageModifier component4() {
        return this.azula;
    }
    
    @Nullable
    public final DamageModifier component5() {
        return this.roku;
    }
    
    @Nullable
    public final Integer component6() {
        return this.instantDamage;
    }
    
    @Nullable
    public final DamageModifier component7() {
        return this.bendEnchantDamageModifier;
    }
    
    public final long component8() {
        return this.lightningCooldown;
    }
    
    @NotNull
    public final AttackerModifier copy(@NotNull final UUID uuid, @Nullable final DamageHandler suyuki, @Nullable final DamageHandler spiritSovoliki, @Nullable final DamageModifier azula, @Nullable final DamageModifier roku, @Nullable final Integer instantDamage, @Nullable final DamageModifier bendEnchantDamageModifier, final long lightningCooldown) {
        Intrinsics.checkNotNullParameter((Object)uuid, "uuid");
        return new AttackerModifier(uuid, suyuki, spiritSovoliki, azula, roku, instantDamage, bendEnchantDamageModifier, lightningCooldown);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "AttackerModifier(uuid=" + this.uuid + ", suyuki=" + this.suyuki + ", spiritSovoliki=" + this.spiritSovoliki + ", azula=" + this.azula + ", roku=" + this.roku + ", instantDamage=" + this.instantDamage + ", bendEnchantDamageModifier=" + this.bendEnchantDamageModifier + ", lightningCooldown=" + this.lightningCooldown;
    }
    
    @Override
    public int hashCode() {
        int result = this.uuid.hashCode();
        result = result * 31 + ((this.suyuki == null) ? 0 : this.suyuki.hashCode());
        result = result * 31 + ((this.spiritSovoliki == null) ? 0 : this.spiritSovoliki.hashCode());
        result = result * 31 + ((this.azula == null) ? 0 : this.azula.hashCode());
        result = result * 31 + ((this.roku == null) ? 0 : this.roku.hashCode());
        result = result * 31 + ((this.instantDamage == null) ? 0 : this.instantDamage.hashCode());
        result = result * 31 + ((this.bendEnchantDamageModifier == null) ? 0 : this.bendEnchantDamageModifier.hashCode());
        result = result * 31 + Long.hashCode(this.lightningCooldown);
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AttackerModifier)) {
            return false;
        }
        final AttackerModifier attackerModifier = (AttackerModifier)other;
        return Intrinsics.areEqual((Object)this.uuid, (Object)attackerModifier.uuid) && Intrinsics.areEqual((Object)this.suyuki, (Object)attackerModifier.suyuki) && Intrinsics.areEqual((Object)this.spiritSovoliki, (Object)attackerModifier.spiritSovoliki) && Intrinsics.areEqual((Object)this.azula, (Object)attackerModifier.azula) && Intrinsics.areEqual((Object)this.roku, (Object)attackerModifier.roku) && Intrinsics.areEqual((Object)this.instantDamage, (Object)attackerModifier.instantDamage) && Intrinsics.areEqual((Object)this.bendEnchantDamageModifier, (Object)attackerModifier.bendEnchantDamageModifier) && this.lightningCooldown == attackerModifier.lightningCooldown;
    }
}
