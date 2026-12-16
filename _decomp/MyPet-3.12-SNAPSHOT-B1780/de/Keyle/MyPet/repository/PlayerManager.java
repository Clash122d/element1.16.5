// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.repository;

import de.Keyle.MyPet.util.player.MyPetPlayerImpl;
import java.util.UUID;
import de.Keyle.MyPet.api.Util;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import org.bukkit.entity.Player;

public class PlayerManager extends de.Keyle.MyPet.api.repository.PlayerManager
{
    @Override
    public MyPetPlayer createMyPetPlayer(final Player player) {
        MyPetPlayer petPlayer = this.getMyPetPlayer(player);
        if (petPlayer == null) {
            final UUID offlineUUID = Util.getOfflinePlayerUUID(player.getName());
            final UUID playerUUID = player.getUniqueId();
            if (offlineUUID.equals(playerUUID)) {
                petPlayer = new MyPetPlayerImpl(UUID.randomUUID(), player.getName());
            }
            else {
                petPlayer = new MyPetPlayerImpl(UUID.randomUUID(), playerUUID, player.getName());
                ((MyPetPlayerImpl)petPlayer).setOnlineMode(true);
            }
        }
        return petPlayer;
    }
}
