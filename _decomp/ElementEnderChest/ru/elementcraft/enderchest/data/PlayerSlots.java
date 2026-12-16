// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.enderchest.data;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.DatabaseField;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.table.DatabaseTable;

@DatabaseTable(tableName = "player_rows")
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u0012
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0002\b
                                                   \b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b\u0007\u0010\b"\u0004\b	\u0010
                                                   R\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b\u000b\u0010\b"\u0004\b\f\u0010
                                                   ¨\u0006""" }, d2 = { "Lru/elementcraft/enderchest/data/PlayerSlots;", "", "username", "", "rows", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getUsername", "()Ljava/lang/String;", "setUsername", "(Ljava/lang/String;)V", "getRows", "setRows", "element-ender-chest" })
public final class PlayerSlots
{
    @DatabaseField(id = true)
    @NotNull
    private String username;
    @DatabaseField(canBeNull = false)
    @NotNull
    private String rows;
    
    public PlayerSlots(@NotNull final String username, @NotNull final String rows) {
        Intrinsics.checkNotNullParameter((Object)username, "username");
        Intrinsics.checkNotNullParameter((Object)rows, "rows");
        this.username = username;
        this.rows = rows;
    }
    
    @NotNull
    public final String getUsername() {
        return this.username;
    }
    
    public final void setUsername(@NotNull final String <set-?>) {
        Intrinsics.checkNotNullParameter((Object)<set-?>, "<set-?>");
        this.username = <set-?>;
    }
    
    @NotNull
    public final String getRows() {
        return this.rows;
    }
    
    public final void setRows(@NotNull final String <set-?>) {
        Intrinsics.checkNotNullParameter((Object)<set-?>, "<set-?>");
        this.rows = <set-?>;
    }
    
    public PlayerSlots() {
        this(null, null, 3, null);
    }
}
