// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.commands;

import java.util.List;
import com.sekwah.advancedportals.core.connector.containers.CommandSenderContainer;

public interface SubCommand
{
    void onCommand(final CommandSenderContainer p0, final String[] p1);
    
    boolean hasPermission(final CommandSenderContainer p0);
    
    List<String> onTabComplete(final CommandSenderContainer p0, final String[] p1);
    
    String getBasicHelpText();
    
    String getDetailedHelpText();
    
    public interface SubCommandOnInit
    {
        void registered();
    }
}
