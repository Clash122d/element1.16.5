// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.locale.wrapper.adventure;

import java.util.Iterator;
import ru.cwcode.tkach.locale.platform.MiniLocale;
import java.util.Set;
import java.util.Arrays;
import java.util.HashSet;
import net.kyori.adventure.audience.Audience;
import java.util.UUID;
import java.util.Collection;

public class AudienceWrapper
{
    public static Audience wrap(final Collection<UUID> pretenders, final UUID... anotherPretenders) {
        final Set<Audience> players = new HashSet<Audience>();
        addIfOnline(players, pretenders);
        addIfOnline(players, Arrays.asList(anotherPretenders));
        return Audience.audience(players);
    }
    
    public static Audience wrap(final UUID... pretenders) {
        final Set<Audience> players = new HashSet<Audience>();
        addIfOnline(players, Arrays.asList(pretenders));
        return Audience.audience(players);
    }
    
    public static Audience wrap(final String... pretenders) {
        final Set<Audience> players = new HashSet<Audience>();
        for (final String pretender : pretenders) {
            final Audience player = MiniLocale.getInstance().getPlayer(pretender);
            if (player != null) {
                players.add(player);
            }
        }
        return Audience.audience(players);
    }
    
    public static void addIfOnline(final Set<Audience> players, final Iterable<? extends UUID> pretenders) {
        for (final UUID pretender : pretenders) {
            final Audience player = MiniLocale.getInstance().getOnlinePlayer(pretender);
            if (player != null) {
                players.add(player);
            }
        }
    }
    
    public static Audience onlinePlayers() {
        return MiniLocale.getInstance().getOnlinePlayers();
    }
}
