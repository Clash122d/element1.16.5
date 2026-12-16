// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.hook.hooks;

import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.entity.Player;
import me.realized.duels.config.Config;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.util.hook.PluginHook;

public class MyPetHook extends PluginHook<DuelsPlugin>
{
    public static final String NAME = "MyPet";
    private final Config config;
    
    public MyPetHook(final DuelsPlugin plugin) {
        super(plugin, "MyPet");
        this.config = plugin.getConfiguration();
        try {
            final Class<?> apiClass = Class.forName("de.Keyle.MyPet.MyPetApi");
            apiClass.getMethod("getMyPetManager", (Class<?>[])new Class[0]);
            final Class<?> managerClass = Class.forName("de.Keyle.MyPet.api.repository.MyPetManager");
            managerClass.getMethod("getMyPet", Player.class);
        }
        catch (final ClassNotFoundException | NoSuchMethodException ex) {
            throw new RuntimeException("This version of " + this.getName() + " is not supported. Please try upgrading to the latest version.");
        }
    }
    
    public void removePet(final Player player) {
        if (!this.config.isMyPetDespawn()) {
            return;
        }
        final MyPet pet = MyPetApi.getMyPetManager().getMyPet(player);
        if (pet == null) {
            return;
        }
        pet.removePet(false);
    }
}
