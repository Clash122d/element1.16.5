// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.serverlib.forks;

import com.fastasyncworldedit.serverlib.CheckType;
import com.fastasyncworldedit.serverlib.PackagePresenceCheck;

public final class Yatopia extends PackagePresenceCheck
{
    public Yatopia() {
        super(CheckType.UNSAFE_FORK, new String[] { "org.yatopiamc", "net.yatopia", "dev.tr7zw.yatopia", "yatopiamc.org", "yatopia.net", "yatopia.tr7zw" });
    }
    
    @Override
    public String[] explain() {
        return new String[] { "You are running a server fork that is known to be extremely dangerous and lead to data loss", "due to an extremely volatile patch set.", "", "It is strongly recommended you switch to a more stable,", "high-performing server software, like Paper or Tuinity.", "", "By continuing to use this fork you acknowledge you are running an unsupported server version." };
    }
}
