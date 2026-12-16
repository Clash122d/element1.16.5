// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.stafftime.paper.menu;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import ru.boomearo.menuinv.api.session.InventorySessionImpl;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u0012
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b""" }, d2 = { "Lru/elementcraft/stafftime/paper/menu/StaffTimeSession;", "Lru/boomearo/menuinv/api/session/InventorySessionImpl;", "day", "", "<init>", "(Ljava/lang/String;)V", "getDay", "()Ljava/lang/String;", "paper" })
public final class StaffTimeSession extends InventorySessionImpl
{
    @NotNull
    private final String day;
    
    public StaffTimeSession(@NotNull final String day) {
        Intrinsics.checkNotNullParameter((Object)day, "day");
        this.day = day;
    }
    
    @NotNull
    public final String getDay() {
        return this.day;
    }
}
