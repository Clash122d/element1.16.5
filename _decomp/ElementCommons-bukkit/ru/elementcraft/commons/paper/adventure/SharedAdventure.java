// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.paper.adventure;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.plugin.Plugin;
import net.kyori.adventure.platform.bukkit.BukkitAudiences;
import kotlin.Lazy;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\f
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B	\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005""" }, d2 = { "Lru/elementcraft/commons/paper/adventure/SharedAdventure;", "", "<init>", "()V", "Companion", "paper" })
public final class SharedAdventure
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private static final Lazy<BukkitAudiences> audiences$delegate;
    
    private SharedAdventure() {
    }
    
    private static final BukkitAudiences audiences_delegate$lambda$0() {
        return BukkitAudiences.create((Plugin)JavaPlugin.getProvidingPlugin((Class)SharedAdventure.Companion.getClass()));
    }
    
    public static final /* synthetic */ Lazy access$getAudiences$delegate$cp() {
        return SharedAdventure.audiences$delegate;
    }
    
    static {
        Companion = new Companion(null);
        audiences$delegate = LazyKt__LazyJVMKt.lazy((Function0<? extends BukkitAudiences>)SharedAdventure::audiences_delegate$lambda$0);
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000\u0018
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0002\b\u0003
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B	\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\u00070\u0005¢\u0006\u0002\b\u00068FX\u0086\u0084\u0002¢\u0006\f
                                                       \u0004\b	\u0010
                                                       \u001a\u0004\b\u0007\u0010\b¨\u0006\u000b""" }, d2 = { "Lru/elementcraft/commons/paper/adventure/SharedAdventure$Companion;", "", "<init>", "()V", "audiences", "Lnet/kyori/adventure/platform/bukkit/BukkitAudiences;", "Lorg/jetbrains/annotations/NotNull;", "getAudiences", "()Lnet/kyori/adventure/platform/bukkit/BukkitAudiences;", "audiences$delegate", "Lkotlin/Lazy;", "paper" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final BukkitAudiences getAudiences() {
            return SharedAdventure.access$getAudiences$delegate$cp().getValue();
        }
    }
}
