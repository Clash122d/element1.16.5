// 
// Decompiled by Procyon v0.6.0
// 

package com.meldiron.commandsync;

import java.util.Calendar;
import java.text.SimpleDateFormat;
import java.io.IOException;
import java.io.OutputStream;
import java.io.FileOutputStream;
import java.io.File;
import java.io.PrintStream;

public class Debugger
{
    private PrintStream ps;
    private final Boolean log;
    
    public Debugger(final CommandSync plugin, final Boolean log) {
        this.log = log;
        if (log) {
            try {
                final File file = new File(plugin.getDataFolder(), "log.txt");
                if (!file.exists()) {
                    file.createNewFile();
                }
                this.ps = new PrintStream(new FileOutputStream(file));
            }
            catch (final IOException e) {
                e.printStackTrace();
            }
        }
    }
    
    public void debug(final String debug) {
        System.out.println("[CommandSync] " + debug);
        if (this.log) {
            this.ps.println(new SimpleDateFormat("HH:mm:ss").format(Calendar.getInstance().getTime()) + ": " + debug);
        }
    }
    
    public void close() {
        if (this.log) {
            this.ps.close();
        }
    }
}
