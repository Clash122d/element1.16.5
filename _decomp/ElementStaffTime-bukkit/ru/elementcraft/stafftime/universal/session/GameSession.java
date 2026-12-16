// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.stafftime.universal.session;

import org.jetbrains.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.DatabaseField;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.table.DatabaseTable;

@DatabaseTable(tableName = "staff_sessions")
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u001c
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0002\b\u0003
                                                   \u0002\u0010\b
                                                   \u0002\b\u0006
                                                   \u0002\u0010\u000e
                                                   \u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R"\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010
                                                   \u0002\u0010
                                                   \u001a\u0004\b\u0006\u0010\u0007"\u0004\b\b\u0010	R \u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b\r\u0010\u000e"\u0004\b\u000f\u0010\u0010R \u0010\u0011\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b\u0012\u0010\u000e"\u0004\b\u0013\u0010\u0010R \u0010\u0014\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b\u0015\u0010\u000e"\u0004\b\u0016\u0010\u0010R\u001e\u0010\u0017\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b\u0018\u0010\u0019"\u0004\b\u001a\u0010\u001b¨\u0006\u001c""" }, d2 = { "Lru/elementcraft/stafftime/universal/session/GameSession;", "", "<init>", "()V", "id", "", "getId", "()Ljava/lang/Integer;", "setId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "playerName", "", "getPlayerName", "()Ljava/lang/String;", "setPlayerName", "(Ljava/lang/String;)V", "day", "getDay", "setDay", "server", "getServer", "setServer", "secondsPlayed", "getSecondsPlayed", "()I", "setSecondsPlayed", "(I)V", "universal" })
public final class GameSession
{
    @DatabaseField(generatedId = true)
    @Nullable
    private Integer id;
    @DatabaseField(columnName = "player_name", canBeNull = false, index = true)
    @Nullable
    private String playerName;
    @DatabaseField(columnName = "day", canBeNull = false, index = true)
    @Nullable
    private String day;
    @DatabaseField(columnName = "server", canBeNull = false)
    @Nullable
    private String server;
    @DatabaseField(columnName = "seconds_played", defaultValue = "0")
    private int secondsPlayed;
    
    @Nullable
    public final Integer getId() {
        return this.id;
    }
    
    public final void setId(@Nullable final Integer <set-?>) {
        this.id = <set-?>;
    }
    
    @Nullable
    public final String getPlayerName() {
        return this.playerName;
    }
    
    public final void setPlayerName(@Nullable final String <set-?>) {
        this.playerName = <set-?>;
    }
    
    @Nullable
    public final String getDay() {
        return this.day;
    }
    
    public final void setDay(@Nullable final String <set-?>) {
        this.day = <set-?>;
    }
    
    @Nullable
    public final String getServer() {
        return this.server;
    }
    
    public final void setServer(@Nullable final String <set-?>) {
        this.server = <set-?>;
    }
    
    public final int getSecondsPlayed() {
        return this.secondsPlayed;
    }
    
    public final void setSecondsPlayed(final int <set-?>) {
        this.secondsPlayed = <set-?>;
    }
}
