// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.repository.entites;

import lombok.Generated;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CollectionTable;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.FetchType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ElementCollection;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Column;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Id;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Table;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Entity;

@Entity(name = "duels")
@Table(name = "duels")
public class DuelEntity
{
    @Id
    @Column(name = "uuid")
    private UUID uuid;
    @Column(name = "rating", nullable = false)
    private int rating;
    @Column(name = "wins", nullable = false)
    private int wins;
    @Column(name = "loses", nullable = false)
    private int loses;
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "leagues")
    private Map<Integer, LeagueEntity> leagues;
    
    public DuelEntity(final UUID uuid) {
        this.leagues = new HashMap<Integer, LeagueEntity>();
        this.uuid = uuid;
        this.rating = 0;
        this.wins = 0;
        this.loses = 0;
    }
    
    public DuelEntity(final UUID uuid, final Map<Integer, LeagueEntity> leagues) {
        this(uuid);
        this.leagues = leagues;
    }
    
    public LeagueEntity getLeagueById(final int id) {
        return this.leagues.get(id);
    }
    
    public void addLeague(final LeagueEntity leagueEntity) {
        this.leagues.put(leagueEntity.getSlotId(), leagueEntity);
    }
    
    public void removeLeague(final int id) {
        this.leagues.remove(id);
    }
    
    @Generated
    public UUID getUuid() {
        return this.uuid;
    }
    
    @Generated
    public int getRating() {
        return this.rating;
    }
    
    @Generated
    public int getWins() {
        return this.wins;
    }
    
    @Generated
    public int getLoses() {
        return this.loses;
    }
    
    @Generated
    public Map<Integer, LeagueEntity> getLeagues() {
        return this.leagues;
    }
    
    @Generated
    public void setUuid(final UUID uuid) {
        this.uuid = uuid;
    }
    
    @Generated
    public void setRating(final int rating) {
        this.rating = rating;
    }
    
    @Generated
    public void setWins(final int wins) {
        this.wins = wins;
    }
    
    @Generated
    public void setLoses(final int loses) {
        this.loses = loses;
    }
    
    @Generated
    public void setLeagues(final Map<Integer, LeagueEntity> leagues) {
        this.leagues = leagues;
    }
    
    @Generated
    public DuelEntity() {
        this.leagues = new HashMap<Integer, LeagueEntity>();
    }
}
