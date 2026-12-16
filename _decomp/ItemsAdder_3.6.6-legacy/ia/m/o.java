// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.UUID;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

public class O extends N
{
    private final String ct = "ia_player_stats";
    
    public O(final Plugin plugin, final G g) {
        super(plugin, g);
    }
    
    @Override
    public boolean b(final Player player, final String s) {
        return player.getPersistentDataContainer().has(new NamespacedKey("ia_player_stats", s));
    }
    
    @Override
    public void a(final Player player, final String s, final int i) {
        player.getPersistentDataContainer().set(new NamespacedKey("ia_player_stats", s), PersistentDataType.INTEGER, (Object)i);
    }
    
    @Override
    public void c(final Player player, final String s) {
        final NamespacedKey namespacedKey = new NamespacedKey("ia_player_stats", s);
        player.getPersistentDataContainer().set(namespacedKey, PersistentDataType.INTEGER, (Object)((int)player.getPersistentDataContainer().getOrDefault(namespacedKey, PersistentDataType.INTEGER, (Object)0) + 1));
    }
    
    @Override
    public void d(final Player player, final String s) {
        final NamespacedKey namespacedKey = new NamespacedKey("ia_player_stats", s);
        player.getPersistentDataContainer().set(namespacedKey, PersistentDataType.INTEGER, (Object)((int)player.getPersistentDataContainer().getOrDefault(namespacedKey, PersistentDataType.INTEGER, (Object)0) - 1));
    }
    
    @Override
    public int b(final Player player, final String s, final int i) {
        return (int)player.getPersistentDataContainer().getOrDefault(new NamespacedKey("ia_player_stats", s), PersistentDataType.INTEGER, (Object)i);
    }
    
    @Override
    public void a(final Player player, final String s, final float f) {
        player.getPersistentDataContainer().set(new NamespacedKey("ia_player_stats", s), PersistentDataType.FLOAT, (Object)f);
    }
    
    @Override
    public float b(final Player player, final String s, final float f) {
        return (float)player.getPersistentDataContainer().getOrDefault(new NamespacedKey("ia_player_stats", s), PersistentDataType.FLOAT, (Object)f);
    }
    
    @Override
    public int e(final Player player, final String s) {
        return (int)player.getPersistentDataContainer().getOrDefault(new NamespacedKey("ia_player_stats", s), PersistentDataType.INTEGER, (Object)0);
    }
    
    @Override
    void a(final UUID uuid) {
    }
    
    @Override
    public void O() {
    }
    
    @Override
    public void g(final boolean b) {
    }
}
