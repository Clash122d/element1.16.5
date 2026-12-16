// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait;

import org.bukkit.event.player.PlayerJoinEvent;
import java.util.Collection;
import net.citizensnpcs.Settings;
import org.bukkit.entity.LivingEntity;
import net.citizensnpcs.api.event.DespawnReason;
import org.bukkit.scoreboard.Scoreboard;
import net.citizensnpcs.util.Util;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import org.bukkit.scoreboard.Team;
import java.util.Iterator;
import net.citizensnpcs.util.NMS;
import net.citizensnpcs.api.npc.NPC;
import net.citizensnpcs.api.CitizensAPI;
import java.util.HashSet;
import java.util.Set;
import net.citizensnpcs.api.LocationLookup;
import net.citizensnpcs.api.persistence.Persist;
import org.bukkit.ChatColor;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("scoreboardtrait")
public class ScoreboardTrait extends Trait
{
    private boolean changed;
    @Persist
    private ChatColor color;
    private String lastName;
    private final LocationLookup.PerPlayerMetadata<Boolean> metadata;
    private ChatColor previousGlowingColor;
    @Persist
    private final Set<String> tags;
    private static boolean SUPPORT_COLLIDABLE_SETOPTION;
    private static boolean SUPPORT_GLOWING_COLOR;
    private static boolean SUPPORT_TAGS;
    private static boolean SUPPORT_TEAM_SETOPTION;
    
    public ScoreboardTrait() {
        super("scoreboardtrait");
        this.tags = new HashSet<String>();
        this.metadata = CitizensAPI.getLocationLookup().registerMetadata("scoreboard", (meta, event) -> {
            CitizensAPI.getNPCRegistry().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final NPC npc = iterator.next();
                final ScoreboardTrait trait = npc.getTraitNullable(ScoreboardTrait.class);
                if (trait == null) {
                    continue;
                }
                else {
                    final Team team = trait.getTeam();
                    if (team != null) {
                        if (meta.has(event.getPlayer().getUniqueId(), team.getName())) {
                            continue;
                        }
                        else {
                            NMS.sendTeamPacket(event.getPlayer(), team, 0);
                            meta.set(event.getPlayer().getUniqueId(), team.getName(), true);
                        }
                    }
                    else {
                        continue;
                    }
                }
            }
        });
    }
    
    public void addTag(final String tag) {
        this.tags.add(tag);
    }
    
    private void clearClientTeams(final Team team) {
        for (final Player player : Bukkit.getOnlinePlayers()) {
            if (this.metadata.remove(player.getUniqueId(), team.getName())) {
                NMS.sendTeamPacket(player, team, 1);
            }
        }
    }
    
    public void createTeam(final String entityName) {
        final String teamName = Util.getTeamName(this.npc.getUniqueId());
        this.npc.data().set(NPC.Metadata.SCOREBOARD_FAKE_TEAM_NAME, teamName);
        final Scoreboard scoreboard = Util.getDummyScoreboard();
        Team team = scoreboard.getTeam(teamName);
        if (team == null) {
            team = scoreboard.registerNewTeam(teamName);
        }
        if (!team.hasEntry(entityName)) {
            this.clearClientTeams(team);
        }
        team.addEntry(entityName);
    }
    
    public ChatColor getColor() {
        return this.color;
    }
    
    public Set<String> getTags() {
        return this.tags;
    }
    
    private Team getTeam() {
        final String teamName = this.npc.data().get(NPC.Metadata.SCOREBOARD_FAKE_TEAM_NAME, "");
        if (teamName.isEmpty()) {
            return null;
        }
        return Util.getDummyScoreboard().getTeam(teamName);
    }
    
    @Override
    public void onDespawn(final DespawnReason reason) {
        this.previousGlowingColor = null;
        final String name = this.lastName;
        final String teamName = this.npc.data().get(NPC.Metadata.SCOREBOARD_FAKE_TEAM_NAME, "");
        if (teamName.isEmpty()) {
            return;
        }
        final Team team = Util.getDummyScoreboard().getTeam(teamName);
        this.npc.data().remove(NPC.Metadata.SCOREBOARD_FAKE_TEAM_NAME);
        if (team == null || name == null || !team.hasEntry(name)) {
            return;
        }
        Bukkit.getScheduler().scheduleSyncDelayedTask(CitizensAPI.getPlugin(), () -> {
            if (!this.npc.isSpawned()) {
                try {
                    team.getSize();
                }
                catch (final IllegalStateException ex) {
                    return;
                }
                if (team.getSize() == 1) {
                    this.clearClientTeams(team);
                    team.unregister();
                }
                else {
                    team.removeEntry(name);
                }
            }
        }, (reason == DespawnReason.DEATH && this.npc.getEntity() instanceof LivingEntity) ? 20L : 2L);
    }
    
    @Override
    public void onRemove() {
        this.onDespawn();
    }
    
    @Override
    public void onSpawn() {
        this.changed = true;
    }
    
    public void removeTag(final String tag) {
        this.tags.remove(tag);
    }
    
    public void setColor(final ChatColor color) {
        this.color = color;
    }
    
    public void update() {
        final String forceVisible = this.npc.data().get(NPC.Metadata.NAMEPLATE_VISIBLE, true).toString();
        final boolean nameVisibility = !this.npc.requiresNameHologram() && (forceVisible.equals("true") || forceVisible.equals("hover"));
        final Team team = this.getTeam();
        if (team == null) {
            return;
        }
        if (!Settings.Setting.USE_SCOREBOARD_TEAMS.asBoolean()) {
            for (final Player player : Bukkit.getOnlinePlayers()) {
                this.metadata.remove(player.getUniqueId(), team.getName());
                NMS.sendTeamPacket(player, team, 1);
            }
            team.unregister();
            this.npc.data().remove(NPC.Metadata.SCOREBOARD_FAKE_TEAM_NAME);
            return;
        }
        if (this.npc.isSpawned()) {
            this.lastName = ((this.npc.getEntity() instanceof Player && this.npc.getEntity().getName() != null) ? this.npc.getEntity().getName() : this.npc.getUniqueId().toString());
        }
        final Set<String> newTags = new HashSet<String>(this.tags);
        if (ScoreboardTrait.SUPPORT_TAGS) {
            try {
                if (!this.npc.getEntity().getScoreboardTags().equals(this.tags)) {
                    this.changed = true;
                    final Iterator<String> iterator = this.npc.getEntity().getScoreboardTags().iterator();
                    while (iterator.hasNext()) {
                        final String oldTag = iterator.next();
                        if (!newTags.remove(oldTag)) {
                            iterator.remove();
                        }
                    }
                    for (final String tag : newTags) {
                        this.npc.getEntity().addScoreboardTag(tag);
                    }
                }
            }
            catch (final NoSuchMethodError e) {
                ScoreboardTrait.SUPPORT_TAGS = false;
            }
        }
        if (ScoreboardTrait.SUPPORT_TEAM_SETOPTION) {
            try {
                final Team.OptionStatus visibility = nameVisibility ? Team.OptionStatus.ALWAYS : Team.OptionStatus.NEVER;
                if (visibility != team.getOption(Team.Option.NAME_TAG_VISIBILITY)) {
                    this.changed = true;
                }
                team.setOption(Team.Option.NAME_TAG_VISIBILITY, visibility);
            }
            catch (final NoSuchMethodError e) {
                ScoreboardTrait.SUPPORT_TEAM_SETOPTION = false;
            }
            catch (final NoClassDefFoundError e2) {
                ScoreboardTrait.SUPPORT_TEAM_SETOPTION = false;
            }
        }
        else {
            NMS.setTeamNameTagVisible(team, nameVisibility);
        }
        if (ScoreboardTrait.SUPPORT_COLLIDABLE_SETOPTION) {
            try {
                final Team.OptionStatus collide = this.npc.data().get(NPC.Metadata.COLLIDABLE, !this.npc.isProtected()) ? Team.OptionStatus.ALWAYS : Team.OptionStatus.NEVER;
                if (collide != team.getOption(Team.Option.COLLISION_RULE)) {
                    this.changed = true;
                }
                team.setOption(Team.Option.COLLISION_RULE, collide);
            }
            catch (final NoSuchMethodError e) {
                ScoreboardTrait.SUPPORT_COLLIDABLE_SETOPTION = false;
            }
            catch (final NoClassDefFoundError e2) {
                ScoreboardTrait.SUPPORT_COLLIDABLE_SETOPTION = false;
            }
        }
        if (this.color != null) {
            if (ScoreboardTrait.SUPPORT_GLOWING_COLOR && Util.getMinecraftRevision().contains("1_12_R1")) {
                ScoreboardTrait.SUPPORT_GLOWING_COLOR = false;
            }
            if (ScoreboardTrait.SUPPORT_GLOWING_COLOR) {
                try {
                    if (team.getColor() == null || this.previousGlowingColor == null || (this.previousGlowingColor != null && this.color != this.previousGlowingColor)) {
                        team.setColor(this.color);
                        this.previousGlowingColor = this.color;
                        this.changed = true;
                    }
                }
                catch (final NoSuchMethodError err) {
                    ScoreboardTrait.SUPPORT_GLOWING_COLOR = false;
                }
            }
            else if (team.getPrefix() == null || team.getPrefix().length() == 0 || this.previousGlowingColor == null || (this.previousGlowingColor != null && !team.getPrefix().equals(this.previousGlowingColor.toString()))) {
                team.setPrefix(this.color.toString());
                this.previousGlowingColor = this.color;
                this.changed = true;
            }
        }
        if (!this.changed) {
            return;
        }
        for (final Player player2 : Bukkit.getOnlinePlayers()) {
            if (player2.hasMetadata("NPC")) {
                continue;
            }
            if (this.metadata.has(player2.getUniqueId(), team.getName())) {
                NMS.sendTeamPacket(player2, team, 2);
            }
            else {
                NMS.sendTeamPacket(player2, team, 0);
                this.metadata.set(player2.getUniqueId(), team.getName(), true);
            }
        }
    }
    
    static {
        ScoreboardTrait.SUPPORT_COLLIDABLE_SETOPTION = true;
        ScoreboardTrait.SUPPORT_GLOWING_COLOR = true;
        ScoreboardTrait.SUPPORT_TAGS = true;
        ScoreboardTrait.SUPPORT_TEAM_SETOPTION = true;
    }
}
