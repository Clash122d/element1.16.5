// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.objects.impl;

import java.util.Collections;
import com.google.common.collect.ImmutableList;
import me.jasperjh.animatedscoreboard.objects.ScoreboardPlayer;
import java.lang.reflect.InvocationTargetException;
import java.util.Optional;
import me.jasperjh.animatedscoreboard.enums.ScoreboardState;
import me.jasperjh.animatedscoreboard.objects.PlayerScoreboard;
import org.bukkit.entity.Player;
import me.jasperjh.animatedscoreboard.util.ScoreboardReflection;
import me.jasperjh.animatedscoreboard.objects.ScoreboardImplementation;

public class PacketImplementation implements ScoreboardImplementation
{
    private static final String ALWAYS = "always";
    private final ScoreboardReflection scoreboardReflection;
    
    public PacketImplementation() throws ClassNotFoundException, NoSuchFieldException, SecurityException, NoSuchMethodException, IllegalArgumentException, IllegalAccessException {
        this.scoreboardReflection = new ScoreboardReflection();
    }
    
    @Override
    public boolean hasMaxLength() {
        return false;
    }
    
    @Override
    public boolean hasScoreboard(final Player player, final String name) {
        return player != null && name != null;
    }
    
    @Override
    public boolean isInitialized(final PlayerScoreboard playerScoreboard) {
        return playerScoreboard.getState() != ScoreboardState.UNINITIALIZED;
    }
    
    @Override
    public void initialize(final PlayerScoreboard playerScoreboard, final String title) {
        try {
            if (this.isValid(playerScoreboard)) {
                final ScoreboardPlayer scoreboardPlayer = playerScoreboard.getScoreboardPlayer();
                if (scoreboardPlayer == null) {
                    return;
                }
                playerScoreboard.setState(ScoreboardState.INITIALIZING);
                Object packet = this.scoreboardReflection.getPacketPlayOutScoreboardObjectiveConstructor().newInstance();
                this.scoreboardReflection.getPacketPlayOutScoreboardObjectiveName().set(packet, playerScoreboard.getScoreboardPlayer().getObjectiveName());
                this.scoreboardReflection.getPacketPlayOutScoreboardObjectiveDisplayName().set(packet, this.scoreboardReflection.fromString(title));
                this.scoreboardReflection.getPacketPlayOutScoreboardObjectiveHealthDisplay().set(packet, this.scoreboardReflection.getIntegerHealthDisplay());
                this.scoreboardReflection.getPacketPlayOutScoreboardObjectiveMode().set(packet, 0);
                if (this.scoreboardReflection.isNewerThan1_20_3()) {
                    Object format;
                    if (playerScoreboard.isHidingScores()) {
                        format = (this.scoreboardReflection.isNewerThan1_20_5() ? Optional.ofNullable(this.scoreboardReflection.getBlankNumberFormat()) : this.scoreboardReflection.getBlankNumberFormat());
                    }
                    else {
                        format = (this.scoreboardReflection.isNewerThan1_20_5() ? Optional.empty() : null);
                    }
                    this.scoreboardReflection.getPacketPlayOutScoreboardObjectiveNumberFormat().set(packet, format);
                }
                this.scoreboardReflection.sendPacket(playerScoreboard.getScoreboardPlayer(), packet);
                packet = this.scoreboardReflection.getPacketPlayOutScoreboardDisplayObjectiveConstructor().newInstance();
                this.scoreboardReflection.getPacketPlayOutScoreboardDisplayObjectivePosition().set(packet, this.scoreboardReflection.getDisplaySlotSidebar());
                this.scoreboardReflection.getPacketPlayOutScoreboardDisplayObjectiveName().set(packet, playerScoreboard.getScoreboardPlayer().getObjectiveName());
                this.scoreboardReflection.sendPacket(playerScoreboard.getScoreboardPlayer(), packet);
                playerScoreboard.setState(ScoreboardState.INITIALIZED);
            }
        }
        catch (final InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public boolean isValid(final PlayerScoreboard playerScoreboard) {
        return playerScoreboard != null && playerScoreboard.getScoreboardPlayer() != null && playerScoreboard.getScoreboardPlayer().getPlayer() != null;
    }
    
    @Override
    public void setTitle(final PlayerScoreboard playerScoreboard, final String title) {
        try {
            final ScoreboardPlayer scoreboardPlayer = playerScoreboard.getScoreboardPlayer();
            if (scoreboardPlayer == null) {
                return;
            }
            final Object packet = this.scoreboardReflection.getPacketPlayOutScoreboardObjectiveConstructor().newInstance();
            this.scoreboardReflection.getPacketPlayOutScoreboardObjectiveName().set(packet, scoreboardPlayer.getObjectiveName());
            this.scoreboardReflection.getPacketPlayOutScoreboardObjectiveDisplayName().set(packet, this.scoreboardReflection.fromString(title));
            this.scoreboardReflection.getPacketPlayOutScoreboardObjectiveHealthDisplay().set(packet, this.scoreboardReflection.getIntegerHealthDisplay());
            this.scoreboardReflection.getPacketPlayOutScoreboardObjectiveMode().set(packet, 2);
            if (this.scoreboardReflection.isNewerThan1_20_3()) {
                Object format;
                if (playerScoreboard.isHidingScores()) {
                    format = (this.scoreboardReflection.isNewerThan1_20_5() ? Optional.ofNullable(this.scoreboardReflection.getBlankNumberFormat()) : this.scoreboardReflection.getBlankNumberFormat());
                }
                else {
                    format = (this.scoreboardReflection.isNewerThan1_20_5() ? Optional.empty() : null);
                }
                this.scoreboardReflection.getPacketPlayOutScoreboardObjectiveNumberFormat().set(packet, format);
            }
            this.scoreboardReflection.sendPacket(scoreboardPlayer.getPlayer(), packet);
        }
        catch (final InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public void setLine(final Player player, final String teamName, final String prefix, final String suffix, final boolean forceLegacy) {
        try {
            final Object packet = this.scoreboardReflection.getPacketPlayOutScoreboardTeamConstructor().newInstance();
            this.scoreboardReflection.getPacketPlayOutScoreboardTeamName().set(packet, teamName);
            this.scoreboardReflection.getPacketPlayOutScoreboardTeamMode().set(packet, 2);
            if (this.scoreboardReflection.isVersionSpecificNMS()) {
                this.scoreboardReflection.getPacketPlayOutScoreboardTeamDisplayName().set(packet, this.scoreboardReflection.fromString(teamName));
                this.scoreboardReflection.getPacketPlayOutScoreboardTeamPrefix().set(packet, this.scoreboardReflection.fromString(prefix));
                this.scoreboardReflection.getPacketPlayOutScoreboardTeamSuffix().set(packet, this.scoreboardReflection.fromString(suffix));
                if (forceLegacy) {
                    this.scoreboardReflection.getPacketPlayOutScoreboardTeamColor().set(packet, this.scoreboardReflection.getChatColorWhite());
                }
            }
            else {
                final Object teamData = this.scoreboardReflection.getScoreboardTeamDataConstructor().newInstance();
                this.scoreboardReflection.getScoreboardTeamDataDisplayName().set(teamData, this.scoreboardReflection.fromString(teamName));
                this.scoreboardReflection.getScoreboardTeamDataPrefix().set(teamData, this.scoreboardReflection.fromString(prefix));
                this.scoreboardReflection.getScoreboardTeamDataSuffix().set(teamData, this.scoreboardReflection.fromString(suffix));
                this.scoreboardReflection.getScoreboardTeamDataColor().set(teamData, this.scoreboardReflection.getChatColorWhite());
                this.scoreboardReflection.getScoreboardTeamDataNametagVisibility().set(teamData, "always");
                this.scoreboardReflection.getScoreboardTeamDataCollisionRule().set(teamData, "always");
                this.scoreboardReflection.getPacketPlayOutScoreboardTeamNames().set(packet, ImmutableList.of());
                this.scoreboardReflection.getPacketPlayOutScoreboardTeamData().set(packet, Optional.of(teamData));
            }
            this.scoreboardReflection.sendPacket(player, packet);
        }
        catch (final InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public void remove(final PlayerScoreboard playerScoreboard) {
        try {
            final Object packet = this.scoreboardReflection.getPacketPlayOutScoreboardObjectiveConstructor().newInstance();
            this.scoreboardReflection.getPacketPlayOutScoreboardObjectiveName().set(packet, playerScoreboard.getScoreboardPlayer().getObjectiveName());
            this.scoreboardReflection.getPacketPlayOutScoreboardObjectiveMode().set(packet, 1);
            if (this.scoreboardReflection.isNewerThan1_20_3()) {
                final Object format = this.scoreboardReflection.isNewerThan1_20_5() ? Optional.empty() : null;
                this.scoreboardReflection.getPacketPlayOutScoreboardObjectiveNumberFormat().set(packet, format);
            }
            if (this.isValid(playerScoreboard)) {
                this.scoreboardReflection.sendPacket(playerScoreboard.getScoreboardPlayer(), packet);
            }
        }
        catch (final InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public void updateScore(final PlayerScoreboard playerScoreboard, final String teamMember, final int score, final boolean hideScore) {
        try {
            Object packet;
            if (this.scoreboardReflection.isNewerThan1_20_3()) {
                final Object numberFormat = hideScore ? this.scoreboardReflection.getBlankNumberFormat() : null;
                if (this.scoreboardReflection.isNewerThan1_20_5()) {
                    packet = this.scoreboardReflection.getPacketPlayOutScoreboardScoreRecordConstructor().invoke(teamMember, playerScoreboard.getScoreboardPlayer().getObjectiveName(), score, Optional.empty(), Optional.ofNullable(numberFormat));
                }
                else {
                    packet = this.scoreboardReflection.getPacketPlayOutScoreboardScoreRecordConstructor().invoke(teamMember, playerScoreboard.getScoreboardPlayer().getObjectiveName(), score, null, numberFormat);
                }
            }
            else {
                packet = this.scoreboardReflection.getPacketPlayOutScoreboardScoreConstructor().newInstance();
                this.scoreboardReflection.getPacketPlayOutScoreboardScoreName().set(packet, teamMember);
                this.scoreboardReflection.getPacketPlayOutScoreboardScoreObjectiveName().set(packet, playerScoreboard.getScoreboardPlayer().getObjectiveName());
                this.scoreboardReflection.getPacketPlayOutScoreboardScoreValue().set(packet, score);
                this.scoreboardReflection.getPacketPlayOutScoreboardScoreAction().set(packet, this.scoreboardReflection.getScoreboardActionChange());
            }
            if (this.isValid(playerScoreboard)) {
                this.scoreboardReflection.sendPacket(playerScoreboard.getScoreboardPlayer(), packet);
            }
        }
        catch (final InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public void resetScores(final Player player, final PlayerScoreboard playerScoreboard, final String name) {
        try {
            if (this.scoreboardReflection.isNewerThan1_20_3()) {
                final Object packet = this.scoreboardReflection.getClientBoundResetScorePacketConstructor().invoke(name, playerScoreboard.getScoreboardPlayer().getObjectiveName());
                this.scoreboardReflection.sendPacket(player, packet);
            }
            else {
                final Object packet = this.scoreboardReflection.getPacketPlayOutScoreboardScoreConstructor().newInstance();
                this.scoreboardReflection.getPacketPlayOutScoreboardScoreName().set(packet, name);
                this.scoreboardReflection.getPacketPlayOutScoreboardScoreAction().set(packet, this.scoreboardReflection.getScoreboardActionRemove());
                this.scoreboardReflection.sendPacket(player, packet);
            }
        }
        catch (final InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public void registerTeam(final Player player, final String name, final String teamMember, final boolean forceLegacy) {
        try {
            final Object packet = this.scoreboardReflection.getPacketPlayOutScoreboardTeamConstructor().newInstance();
            this.scoreboardReflection.getPacketPlayOutScoreboardTeamName().set(packet, name);
            this.scoreboardReflection.getPacketPlayOutScoreboardTeamNames().set(packet, Collections.singletonList(teamMember));
            this.scoreboardReflection.getPacketPlayOutScoreboardTeamMode().set(packet, 0);
            if (this.scoreboardReflection.isVersionSpecificNMS()) {
                this.scoreboardReflection.getPacketPlayOutScoreboardTeamDisplayName().set(packet, this.scoreboardReflection.fromString(name));
                this.scoreboardReflection.getPacketPlayOutScoreboardTeamPrefix().set(packet, this.scoreboardReflection.fromString(""));
                this.scoreboardReflection.getPacketPlayOutScoreboardTeamSuffix().set(packet, this.scoreboardReflection.fromString(""));
                if (forceLegacy) {
                    this.scoreboardReflection.getPacketPlayOutScoreboardTeamColor().set(packet, this.scoreboardReflection.getChatColorWhite());
                }
            }
            else {
                final Object teamData = this.scoreboardReflection.getScoreboardTeamDataConstructor().newInstance();
                this.scoreboardReflection.getScoreboardTeamDataDisplayName().set(teamData, this.scoreboardReflection.fromString(name));
                this.scoreboardReflection.getScoreboardTeamDataPrefix().set(teamData, this.scoreboardReflection.fromString(""));
                this.scoreboardReflection.getScoreboardTeamDataSuffix().set(teamData, this.scoreboardReflection.fromString(""));
                this.scoreboardReflection.getScoreboardTeamDataColor().set(teamData, this.scoreboardReflection.getChatColorWhite());
                this.scoreboardReflection.getScoreboardTeamDataNametagVisibility().set(teamData, "always");
                this.scoreboardReflection.getScoreboardTeamDataCollisionRule().set(teamData, "always");
                this.scoreboardReflection.getPacketPlayOutScoreboardTeamData().set(packet, Optional.of(teamData));
            }
            this.scoreboardReflection.sendPacket(player, packet);
        }
        catch (final InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public void unregisterTeam(final Player player, final String name) {
        try {
            final Object packet = this.scoreboardReflection.getPacketPlayOutScoreboardTeamConstructor().newInstance();
            this.scoreboardReflection.getPacketPlayOutScoreboardTeamName().set(packet, name);
            this.scoreboardReflection.getPacketPlayOutScoreboardTeamMode().set(packet, 1);
            if (!this.scoreboardReflection.isVersionSpecificNMS()) {
                this.scoreboardReflection.getPacketPlayOutScoreboardTeamNames().set(packet, ImmutableList.of());
                this.scoreboardReflection.getPacketPlayOutScoreboardTeamData().set(packet, Optional.empty());
            }
            this.scoreboardReflection.sendPacket(player, packet);
        }
        catch (final InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
            e.printStackTrace();
        }
    }
}
