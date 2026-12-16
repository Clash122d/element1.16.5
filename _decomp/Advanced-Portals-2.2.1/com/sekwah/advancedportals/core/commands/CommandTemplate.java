// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.commands;

import java.util.List;
import com.sekwah.advancedportals.core.connector.containers.CommandSenderContainer;

public interface CommandTemplate
{
    void onCommand(final CommandSenderContainer p0, final String p1, final String[] p2);
    
    List<String> onTabComplete(final CommandSenderContainer p0, final String[] p1);
}
