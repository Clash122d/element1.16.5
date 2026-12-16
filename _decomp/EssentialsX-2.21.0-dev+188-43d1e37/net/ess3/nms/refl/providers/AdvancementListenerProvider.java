// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.nms.refl.providers;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Event;
import net.ess3.provider.AbstractAchievementEvent;
import org.bukkit.Bukkit;
import org.bukkit.event.player.PlayerAdvancementDoneEvent;
import java.lang.reflect.Method;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles;
import net.ess3.nms.refl.ReflUtil;
import java.lang.invoke.MethodHandle;
import org.bukkit.event.Listener;

public class AdvancementListenerProvider implements Listener
{
    private final Object language;
    private final MethodHandle languageGetOrDefault;
    
    public AdvancementListenerProvider() throws Throwable {
        Class<?> languageClass;
        if (ReflUtil.isMojMap()) {
            languageClass = ReflUtil.getClassCached("net.minecraft.locale.Language");
        }
        else if (ReflUtil.getNmsVersionObject().isHigherThanOrEqualTo(ReflUtil.V1_17_R1)) {
            languageClass = ReflUtil.getClassCached("net.minecraft.locale.LocaleLanguage");
        }
        else {
            languageClass = ReflUtil.getNMSClass("LocaleLanguage");
        }
        final Method iWishICouldUseMethodHandles = languageClass.getDeclaredMethod(ReflUtil.isMojMap() ? "getInstance" : "a", (Class<?>[])new Class[0]);
        iWishICouldUseMethodHandles.setAccessible(true);
        this.language = iWishICouldUseMethodHandles.invoke(null, new Object[0]);
        this.languageGetOrDefault = MethodHandles.lookup().findVirtual(languageClass, ReflUtil.isMojMap() ? "getOrDefault" : "a", MethodType.methodType(String.class, String.class));
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onAdvancement(final PlayerAdvancementDoneEvent event) {
        try {
            final String key = "advancements." + event.getAdvancement().getKey().getKey().replace('/', '.') + ".title";
            final String translation = this.languageGetOrDefault.invoke(this.language, key);
            if (!key.equals(translation)) {
                Bukkit.getPluginManager().callEvent((Event)new AbstractAchievementEvent(event.getPlayer(), translation));
            }
        }
        catch (final Throwable throwable) {
            throwable.printStackTrace();
        }
    }
}
