// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.grant.configuration;

import org.jetbrains.annotations.Nullable;
import net.kyori.adventure.text.TextComponent;
import java.util.Map;
import java.util.Set;
import java.util.List;
import org.bukkit.Material;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapperKt;
import net.kyori.adventure.text.ComponentLike;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000,
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0019
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010	\u001a\u00020\u0005\u0012\b\b\u0002\u0010
                                                   \u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ	\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0017\u001a\u00020\u0005H\u00c6\u0003J	\u0010\u0018\u001a\u00020\u0005H\u00c6\u0003J	\u0010\u0019\u001a\u00020\u0005H\u00c6\u0003J	\u0010\u001a\u001a\u00020\u0005H\u00c6\u0003J	\u0010\u001b\u001a\u00020\u0005H\u00c6\u0003J	\u0010\u001c\u001a\u00020\u0005H\u00c6\u0003JO\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010	\u001a\u00020\u00052\b\b\u0002\u0010
                                                   \u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010!\u001a\u00020"H\u00d6\u0001J	\u0010#\u001a\u00020$H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010	\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010
                                                   \u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0015\u0010\u0010¨\u0006%""" }, d2 = { "Lru/elementcraft/grant/configuration/GrantElementGuiConfiguration;", "", "title", "Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "fireButton", "Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;", "waterButton", "earthButton", "airButton", "infoButton", "exitButton", "<init>", "(Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;)V", "getTitle", "()Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "getFireButton", "()Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;", "getWaterButton", "getEarthButton", "getAirButton", "getInfoButton", "getExitButton", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "", "element-grant" })
public final class GrantElementGuiConfiguration
{
    @NotNull
    private final ComponentWrapper title;
    @NotNull
    private final ItemConfiguration fireButton;
    @NotNull
    private final ItemConfiguration waterButton;
    @NotNull
    private final ItemConfiguration earthButton;
    @NotNull
    private final ItemConfiguration airButton;
    @NotNull
    private final ItemConfiguration infoButton;
    @NotNull
    private final ItemConfiguration exitButton;
    
    public GrantElementGuiConfiguration(@NotNull final ComponentWrapper title, @NotNull final ItemConfiguration fireButton, @NotNull final ItemConfiguration waterButton, @NotNull final ItemConfiguration earthButton, @NotNull final ItemConfiguration airButton, @NotNull final ItemConfiguration infoButton, @NotNull final ItemConfiguration exitButton) {
        Intrinsics.checkNotNullParameter((Object)title, "title");
        Intrinsics.checkNotNullParameter((Object)fireButton, "fireButton");
        Intrinsics.checkNotNullParameter((Object)waterButton, "waterButton");
        Intrinsics.checkNotNullParameter((Object)earthButton, "earthButton");
        Intrinsics.checkNotNullParameter((Object)airButton, "airButton");
        Intrinsics.checkNotNullParameter((Object)infoButton, "infoButton");
        Intrinsics.checkNotNullParameter((Object)exitButton, "exitButton");
        this.title = title;
        this.fireButton = fireButton;
        this.waterButton = waterButton;
        this.earthButton = earthButton;
        this.airButton = airButton;
        this.infoButton = infoButton;
        this.exitButton = exitButton;
    }
    
    @NotNull
    public final ComponentWrapper getTitle() {
        return this.title;
    }
    
    @NotNull
    public final ItemConfiguration getFireButton() {
        return this.fireButton;
    }
    
    @NotNull
    public final ItemConfiguration getWaterButton() {
        return this.waterButton;
    }
    
    @NotNull
    public final ItemConfiguration getEarthButton() {
        return this.earthButton;
    }
    
    @NotNull
    public final ItemConfiguration getAirButton() {
        return this.airButton;
    }
    
    @NotNull
    public final ItemConfiguration getInfoButton() {
        return this.infoButton;
    }
    
    @NotNull
    public final ItemConfiguration getExitButton() {
        return this.exitButton;
    }
    
    @NotNull
    public final ComponentWrapper component1() {
        return this.title;
    }
    
    @NotNull
    public final ItemConfiguration component2() {
        return this.fireButton;
    }
    
    @NotNull
    public final ItemConfiguration component3() {
        return this.waterButton;
    }
    
    @NotNull
    public final ItemConfiguration component4() {
        return this.earthButton;
    }
    
    @NotNull
    public final ItemConfiguration component5() {
        return this.airButton;
    }
    
    @NotNull
    public final ItemConfiguration component6() {
        return this.infoButton;
    }
    
    @NotNull
    public final ItemConfiguration component7() {
        return this.exitButton;
    }
    
    @NotNull
    public final GrantElementGuiConfiguration copy(@NotNull final ComponentWrapper title, @NotNull final ItemConfiguration fireButton, @NotNull final ItemConfiguration waterButton, @NotNull final ItemConfiguration earthButton, @NotNull final ItemConfiguration airButton, @NotNull final ItemConfiguration infoButton, @NotNull final ItemConfiguration exitButton) {
        Intrinsics.checkNotNullParameter((Object)title, "title");
        Intrinsics.checkNotNullParameter((Object)fireButton, "fireButton");
        Intrinsics.checkNotNullParameter((Object)waterButton, "waterButton");
        Intrinsics.checkNotNullParameter((Object)earthButton, "earthButton");
        Intrinsics.checkNotNullParameter((Object)airButton, "airButton");
        Intrinsics.checkNotNullParameter((Object)infoButton, "infoButton");
        Intrinsics.checkNotNullParameter((Object)exitButton, "exitButton");
        return new GrantElementGuiConfiguration(title, fireButton, waterButton, earthButton, airButton, infoButton, exitButton);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "GrantElementGuiConfiguration(title=" + this.title + ", fireButton=" + this.fireButton + ", waterButton=" + this.waterButton + ", earthButton=" + this.earthButton + ", airButton=" + this.airButton + ", infoButton=" + this.infoButton + ", exitButton=" + this.exitButton;
    }
    
    @Override
    public int hashCode() {
        int result = this.title.hashCode();
        result = result * 31 + this.fireButton.hashCode();
        result = result * 31 + this.waterButton.hashCode();
        result = result * 31 + this.earthButton.hashCode();
        result = result * 31 + this.airButton.hashCode();
        result = result * 31 + this.infoButton.hashCode();
        result = result * 31 + this.exitButton.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GrantElementGuiConfiguration)) {
            return false;
        }
        final GrantElementGuiConfiguration grantElementGuiConfiguration = (GrantElementGuiConfiguration)other;
        return Intrinsics.areEqual((Object)this.title, (Object)grantElementGuiConfiguration.title) && Intrinsics.areEqual((Object)this.fireButton, (Object)grantElementGuiConfiguration.fireButton) && Intrinsics.areEqual((Object)this.waterButton, (Object)grantElementGuiConfiguration.waterButton) && Intrinsics.areEqual((Object)this.earthButton, (Object)grantElementGuiConfiguration.earthButton) && Intrinsics.areEqual((Object)this.airButton, (Object)grantElementGuiConfiguration.airButton) && Intrinsics.areEqual((Object)this.infoButton, (Object)grantElementGuiConfiguration.infoButton) && Intrinsics.areEqual((Object)this.exitButton, (Object)grantElementGuiConfiguration.exitButton);
    }
    
    public GrantElementGuiConfiguration() {
        this(null, null, null, null, null, null, null, 127, null);
    }
}
