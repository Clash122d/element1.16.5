// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandcompass extends EssentialsCommand
{
    public Commandcompass() {
        super("compass");
    }
    
    public void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        final int bearing = (int)(user.getLocation().getYaw() + 180.0f + 360.0f) % 360;
        String dir;
        if (bearing < 23) {
            dir = user.playerTl("north", new Object[0]);
        }
        else if (bearing < 68) {
            dir = user.playerTl("northEast", new Object[0]);
        }
        else if (bearing < 113) {
            dir = user.playerTl("east", new Object[0]);
        }
        else if (bearing < 158) {
            dir = user.playerTl("southEast", new Object[0]);
        }
        else if (bearing < 203) {
            dir = user.playerTl("south", new Object[0]);
        }
        else if (bearing < 248) {
            dir = user.playerTl("southWest", new Object[0]);
        }
        else if (bearing < 293) {
            dir = user.playerTl("west", new Object[0]);
        }
        else if (bearing < 338) {
            dir = user.playerTl("northWest", new Object[0]);
        }
        else {
            dir = user.playerTl("north", new Object[0]);
        }
        user.sendTl("compassBearing", dir, bearing);
    }
}
