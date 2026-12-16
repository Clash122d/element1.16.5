// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.stafftime.paper.configuration;

import org.jetbrains.annotations.Nullable;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.paper.configuration.configurate.type.MenuTemplate;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000&
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b
                                                   
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J	\u0010
                                                   \u001a\u00020\u0003H\u00c6\u0003J	\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001J	\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b	\u0010\b¨\u0006\u0014""" }, d2 = { "Lru/elementcraft/stafftime/paper/configuration/MenuConfiguration;", "", "mainMenu", "Lru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate;", "dayMenu", "<init>", "(Lru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate;Lru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate;)V", "getMainMenu", "()Lru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate;", "getDayMenu", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "paper" })
public final class MenuConfiguration
{
    @NotNull
    private final MenuTemplate mainMenu;
    @NotNull
    private final MenuTemplate dayMenu;
    
    public MenuConfiguration(@NotNull final MenuTemplate mainMenu, @NotNull final MenuTemplate dayMenu) {
        Intrinsics.checkNotNullParameter((Object)mainMenu, "mainMenu");
        Intrinsics.checkNotNullParameter((Object)dayMenu, "dayMenu");
        this.mainMenu = mainMenu;
        this.dayMenu = dayMenu;
    }
    
    @NotNull
    public final MenuTemplate getMainMenu() {
        return this.mainMenu;
    }
    
    @NotNull
    public final MenuTemplate getDayMenu() {
        return this.dayMenu;
    }
    
    @NotNull
    public final MenuTemplate component1() {
        return this.mainMenu;
    }
    
    @NotNull
    public final MenuTemplate component2() {
        return this.dayMenu;
    }
    
    @NotNull
    public final MenuConfiguration copy(@NotNull final MenuTemplate mainMenu, @NotNull final MenuTemplate dayMenu) {
        Intrinsics.checkNotNullParameter((Object)mainMenu, "mainMenu");
        Intrinsics.checkNotNullParameter((Object)dayMenu, "dayMenu");
        return new MenuConfiguration(mainMenu, dayMenu);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "MenuConfiguration(mainMenu=" + this.mainMenu + ", dayMenu=" + this.dayMenu;
    }
    
    @Override
    public int hashCode() {
        int result = this.mainMenu.hashCode();
        result = result * 31 + this.dayMenu.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MenuConfiguration)) {
            return false;
        }
        final MenuConfiguration menuConfiguration = (MenuConfiguration)other;
        return Intrinsics.areEqual((Object)this.mainMenu, (Object)menuConfiguration.mainMenu) && Intrinsics.areEqual((Object)this.dayMenu, (Object)menuConfiguration.dayMenu);
    }
    
    public MenuConfiguration() {
        this(null, null, 3, null);
    }
}
