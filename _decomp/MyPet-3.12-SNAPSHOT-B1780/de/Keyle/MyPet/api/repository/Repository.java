// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.repository;

import org.bukkit.entity.Player;
import java.util.UUID;
import de.Keyle.MyPet.api.entity.MyPetType;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import de.Keyle.MyPet.api.entity.StoredMyPet;
import java.util.List;

public interface Repository
{
    void disable();
    
    void save();
    
    void init() throws RepositoryInitException;
    
    List<StoredMyPet> getAllMyPets();
    
    List<MyPetPlayer> getAllMyPetPlayers();
    
    void cleanup(final long p0, final RepositoryCallback<Integer> p1);
    
    void countMyPets(final RepositoryCallback<Integer> p0);
    
    void countMyPets(final MyPetType p0, final RepositoryCallback<Integer> p1);
    
    void hasMyPets(final MyPetPlayer p0, final RepositoryCallback<Boolean> p1);
    
    void getMyPets(final MyPetPlayer p0, final RepositoryCallback<List<StoredMyPet>> p1);
    
    void getMyPet(final UUID p0, final RepositoryCallback<StoredMyPet> p1);
    
    void removeMyPet(final UUID p0, final RepositoryCallback<Boolean> p1);
    
    void removeMyPet(final StoredMyPet p0, final RepositoryCallback<Boolean> p1);
    
    void addMyPet(final StoredMyPet p0, final RepositoryCallback<Boolean> p1);
    
    boolean savePet(final StoredMyPet p0);
    
    void updateMyPet(final StoredMyPet p0, final RepositoryCallback<Boolean> p1);
    
    void isMyPetPlayer(final Player p0, final RepositoryCallback<Boolean> p1);
    
    void getMyPetPlayer(final UUID p0, final RepositoryCallback<MyPetPlayer> p1);
    
    void getMyPetPlayer(final Player p0, final RepositoryCallback<MyPetPlayer> p1);
    
    void updateMyPetPlayer(final MyPetPlayer p0, final RepositoryCallback<Boolean> p1);
    
    void addMyPetPlayer(final MyPetPlayer p0, final RepositoryCallback<Boolean> p1);
    
    void removeMyPetPlayer(final MyPetPlayer p0, final RepositoryCallback<Boolean> p1);
}
