// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.Sound;
import java.util.Iterator;
import org.bukkit.entity.Player;
import org.bukkit.SoundCategory;
import org.bukkit.Location;

public class rK
{
    public static void a(final Location location, final String s, final SoundCategory soundCategory) {
        a(location, s, soundCategory, 1.0f, 1.0f);
    }
    
    public static void a(final Location location, final String s, final SoundCategory soundCategory, final float n, final float n2) {
        final Iterator<Player> iterator = rs.J(location).iterator();
        while (iterator.hasNext()) {
            iterator.next().playSound(location, s, soundCategory, n, n2);
        }
    }
    
    public static void a(final Player player, final Location location, final String s, final SoundCategory soundCategory, final float n, final float n2) {
        player.playSound(location, s, soundCategory, n, n2);
    }
    
    public static void a(final Location location, final SoundCategory soundCategory, final String s) {
        final Iterator<Player> iterator = rs.J(location).iterator();
        while (iterator.hasNext()) {
            iterator.next().stopSound(s, soundCategory);
        }
    }
    
    public static void a(final Location location, final SoundCategory soundCategory, final Sound sound) {
        final Iterator<Player> iterator = rs.J(location).iterator();
        while (iterator.hasNext()) {
            iterator.next().playSound(location, sound, soundCategory, 1.0f, 1.0f);
        }
    }
    
    public static void a(final Location location, final Sound sound, final SoundCategory soundCategory) {
        a(location, sound, soundCategory, 1.0f, 1.0f);
    }
    
    public static void a(final Location location, final Sound sound, final SoundCategory soundCategory, final float n, final float n2) {
        final Iterator<Player> iterator = rs.J(location).iterator();
        while (iterator.hasNext()) {
            iterator.next().playSound(location, sound, soundCategory, n, n2);
        }
    }
}
