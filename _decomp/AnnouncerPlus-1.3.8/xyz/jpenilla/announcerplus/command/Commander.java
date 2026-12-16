// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.command;

import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.audience.Audience;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003" }, d2 = { "Lxyz/jpenilla/announcerplus/command/Commander;", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/audience/Audience;", "Player", "AnnouncerPlus" })
public interface Commander extends Audience
{
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002" }, d2 = { "Lxyz/jpenilla/announcerplus/command/Commander$Player;", "Lxyz/jpenilla/announcerplus/command/Commander;", "AnnouncerPlus" })
    public interface Player extends Commander
    {
    }
}
