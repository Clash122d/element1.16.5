// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.data;

import lombok.Generated;
import java.io.Writer;
import java.io.IOException;
import me.realized.duels.util.Log;
import me.realized.duels.util.json.JsonUtil;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Charsets;
import java.io.FileOutputStream;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Lists;
import org.bukkit.Bukkit;
import java.util.Iterator;
import me.realized.duels.repository.entites.LeagueEntity;
import me.realized.duels.config.modern.rating.LeagueMenuConfiguration;
import java.util.Map;
import me.realized.duels.api.kit.Kit;
import org.jetbrains.annotations.NotNull;
import java.util.Collections;
import me.realized.duels.api.user.MatchInfo;
import me.realized.duels.repository.entites.DuelEntity;
import org.bukkit.entity.Player;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import me.realized.duels.config.modern.rating.RatingConfiguration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import me.realized.duels.repository.DuelsRepository;
import java.io.File;
import me.realized.duels.api.user.User;

public class UserData implements User
{
    private static final String ERROR_USER_SAVE = "An error occurred while saving userdata of %s!";
    transient File folder;
    transient int defaultRating;
    transient int matchesToDisplay;
    transient DuelsRepository duelsRepository;
    transient ConfigurationProvider<RatingConfiguration> configurationProvider;
    private UUID uuid;
    private String name;
    private boolean requests;
    private final List<MatchData> matches;
    
    private UserData() {
        this.requests = true;
        this.matches = new ArrayList<MatchData>();
    }
    
    public UserData(final File folder, final int defaultRating, final int matchesToDisplay, final DuelsRepository duelsRepository, final ConfigurationProvider<RatingConfiguration> configurationProvider, final Player player) {
        this.requests = true;
        this.matches = new ArrayList<MatchData>();
        this.folder = folder;
        this.defaultRating = defaultRating;
        this.matchesToDisplay = matchesToDisplay;
        this.duelsRepository = duelsRepository;
        this.configurationProvider = configurationProvider;
        this.uuid = player.getUniqueId();
        this.name = player.getName();
    }
    
    @Override
    public void setWins(final int wins) {
        final DuelEntity duelEntity = this.getDuelEntity();
        if (duelEntity != null) {
            duelEntity.setWins(wins);
            this.duelsRepository.saveAsync(duelEntity);
        }
    }
    
    @Override
    public void setLosses(final int losses) {
        final DuelEntity duelEntity = this.getDuelEntity();
        if (duelEntity != null) {
            duelEntity.setLoses(losses);
            this.duelsRepository.saveAsync(duelEntity);
        }
    }
    
    @Override
    public boolean canRequest() {
        return this.requests;
    }
    
    @Override
    public void setRequests(final boolean requests) {
        this.requests = requests;
        if (!this.isOnline()) {
            this.trySave();
        }
    }
    
    @NotNull
    @Override
    public List<MatchInfo> getMatches() {
        return Collections.unmodifiableList((List<? extends MatchInfo>)this.matches);
    }
    
    @Override
    public int getRating() {
        return this.getRatingUnsafe();
    }
    
    @Override
    public int getRating(@NotNull final Kit kit) {
        return this.getRatingUnsafe();
    }
    
    @Override
    public void resetRating() {
        this.setRating(this.defaultRating);
    }
    
    @Override
    public void resetRating(@NotNull final Kit kit) {
        this.setRating(this.defaultRating);
    }
    
    @Override
    public void reset() {
        this.setWins(0);
        this.setLosses(0);
        this.matches.clear();
        this.setRating(0);
        if (!this.isOnline()) {
            this.trySave();
        }
    }
    
    public DuelEntity getDuelEntity() {
        return this.duelsRepository.getCachedDuelEntityByUUID(this.uuid).getData();
    }
    
    private int getWinsUnsafe() {
        final DuelEntity duelEntity = this.getDuelEntity();
        return (duelEntity != null) ? duelEntity.getWins() : 0;
    }
    
    private int getLosesUnsafe() {
        final DuelEntity duelEntity = this.getDuelEntity();
        return (duelEntity != null) ? duelEntity.getLoses() : 0;
    }
    
    private int getRatingUnsafe() {
        final DuelEntity duelEntity = this.getDuelEntity();
        return (duelEntity != null) ? duelEntity.getRating() : this.defaultRating;
    }
    
    public int setRating(int rating) {
        if (rating < 0) {
            rating = 0;
        }
        final DuelEntity duelEntity = this.getDuelEntity();
        if (duelEntity != null) {
            duelEntity.setRating(rating);
            final Map<Integer, LeagueMenuConfiguration> config = ((RatingConfiguration)this.configurationProvider.get()).getMenu().getLeagues();
            for (final Map.Entry<Integer, LeagueMenuConfiguration> entry : config.entrySet()) {
                if (duelEntity.getLeagueById(entry.getKey()) != null) {
                    continue;
                }
                duelEntity.addLeague(new LeagueEntity(entry.getKey(), false, false, false));
            }
            for (final Map.Entry<Integer, LeagueMenuConfiguration> entry : config.entrySet()) {
                final LeagueEntity entity = duelEntity.getLeagueById(entry.getKey());
                final LeagueMenuConfiguration leagueMenuConfiguration = entry.getValue();
                if (rating >= leagueMenuConfiguration.getMinRating()) {
                    entity.setAllowed(true);
                }
            }
            this.duelsRepository.saveAsync(duelEntity);
        }
        return rating;
    }
    
    @Override
    public int getWins() {
        return this.getWinsUnsafe();
    }
    
    @Override
    public int getLosses() {
        return this.getLosesUnsafe();
    }
    
    private boolean isOnline() {
        return Bukkit.getPlayer(this.uuid) != null;
    }
    
    public void addWin() {
        final int wins = this.getWinsUnsafe();
        this.setWins(wins + 1);
    }
    
    public void addLoss() {
        final int losses = this.getLosesUnsafe();
        this.setLosses(losses + 1);
    }
    
    public void addMatch(final MatchData matchData) {
        if (!this.matches.isEmpty() && this.matches.size() >= this.matchesToDisplay) {
            this.matches.remove(0);
        }
        this.matches.add(matchData);
    }
    
    void refreshMatches() {
        if (this.matches.size() < this.matchesToDisplay) {
            return;
        }
        final List<MatchData> division = Lists.newArrayList((Iterable)this.matches.subList(this.matches.size() - this.matchesToDisplay, this.matches.size()));
        this.matches.clear();
        this.matches.addAll(division);
    }
    
    public void trySave() {
        final File file = new File(this.folder, String.valueOf(this.uuid) + ".json");
        try {
            if (!file.exists()) {
                file.createNewFile();
            }
            try (final Writer writer = new OutputStreamWriter(new FileOutputStream(file), Charsets.UTF_8)) {
                JsonUtil.getObjectWriter().writeValue(writer, (Object)this);
                writer.flush();
            }
        }
        catch (final IOException ex) {
            Log.error(String.format("An error occurred while saving userdata of %s!", this.name), ex);
        }
    }
    
    @Override
    public String toString() {
        return "UserData{uuid=" + String.valueOf(this.uuid) + ", name='" + this.name + "', wins=" + this.getWins() + ", losses=" + this.getLosses() + ", requests=" + this.requests + ", matches=" + String.valueOf(this.matches) + ", rating=" + this.getRatingUnsafe();
    }
    
    @Generated
    @Override
    public UUID getUuid() {
        return this.uuid;
    }
    
    @Generated
    @Override
    public String getName() {
        return this.name;
    }
    
    @Generated
    public void setName(final String name) {
        this.name = name;
    }
}
