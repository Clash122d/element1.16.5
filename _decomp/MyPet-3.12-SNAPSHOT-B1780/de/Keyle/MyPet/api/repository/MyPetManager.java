// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.repository;

import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import de.Keyle.MyPet.api.event.MyPetSaveEvent;
import java.util.Optional;
import de.Keyle.MyPet.api.entity.StoredMyPet;
import java.util.Iterator;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.entity.Player;
import com.google.common.collect.HashBiMap;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import com.google.common.collect.BiMap;

public abstract class MyPetManager
{
    protected final BiMap<MyPetPlayer, MyPet> mActivePlayerPets;
    protected final BiMap<MyPet, MyPetPlayer> mActivePetsPlayer;
    
    public MyPetManager() {
        this.mActivePlayerPets = (BiMap<MyPetPlayer, MyPet>)HashBiMap.create();
        this.mActivePetsPlayer = (BiMap<MyPet, MyPetPlayer>)this.mActivePlayerPets.inverse();
    }
    
    public MyPet getMyPet(final MyPetPlayer owner) {
        return (MyPet)this.mActivePlayerPets.get((Object)owner);
    }
    
    public MyPet getMyPet(final Player owner) {
        return (MyPet)this.mActivePlayerPets.get((Object)MyPetApi.getPlayerManager().getMyPetPlayer(owner));
    }
    
    public MyPet[] getAllActiveMyPets() {
        final MyPet[] allActiveMyPets = new MyPet[this.mActivePetsPlayer.keySet().size()];
        int i = 0;
        for (final MyPet myPet : this.mActivePetsPlayer.keySet()) {
            allActiveMyPets[i++] = myPet;
        }
        return allActiveMyPets;
    }
    
    public boolean hasActiveMyPet(final MyPetPlayer player) {
        return this.mActivePlayerPets.containsKey((Object)player);
    }
    
    public boolean hasActiveMyPet(final Player player) {
        if (MyPetApi.getPlayerManager().isMyPetPlayer(player)) {
            final MyPetPlayer petPlayer = MyPetApi.getPlayerManager().getMyPetPlayer(player);
            return this.hasActiveMyPet(petPlayer);
        }
        return false;
    }
    
    public boolean hasActiveMyPet(final String name) {
        if (MyPetApi.getPlayerManager().isMyPetPlayer(name)) {
            final MyPetPlayer petPlayer = MyPetApi.getPlayerManager().getMyPetPlayer(name);
            return this.hasActiveMyPet(petPlayer);
        }
        return false;
    }
    
    public abstract StoredMyPet getInactiveMyPetFromMyPet(final StoredMyPet p0);
    
    public abstract Optional<MyPet> activateMyPet(final StoredMyPet p0);
    
    public boolean deactivateMyPet(final MyPetPlayer owner, final boolean update) {
        return this.deactivateMyPet(owner, update, false);
    }
    
    public boolean deactivateMyPet(final MyPetPlayer owner, final boolean update, final boolean save) {
        if (this.mActivePlayerPets.containsKey((Object)owner)) {
            final MyPet myPet = owner.getMyPet();
            final MyPetSaveEvent event = new MyPetSaveEvent(myPet);
            Bukkit.getServer().getPluginManager().callEvent((Event)event);
            myPet.removePet();
            if (update) {
                MyPetApi.getRepository().updateMyPet(myPet, null);
            }
            if (save) {
                MyPetApi.getRepository().savePet(myPet);
            }
            this.mActivePetsPlayer.remove((Object)myPet);
            return true;
        }
        return false;
    }
    
    public int countActiveMyPets() {
        return this.mActivePetsPlayer.size();
    }
}
