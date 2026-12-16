// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.config;

import java.io.File;
import java.util.Iterator;
import net.william278.husksync.libraries.annotaml.Annotaml;
import java.nio.file.Path;
import java.util.List;
import net.william278.husksync.HuskSync;
import net.william278.husksync.libraries.annotations.NotNull;
import net.william278.husksync.libraries.annotaml.YamlKey;
import net.william278.husksync.libraries.annotaml.YamlFile;

@YamlFile(header = """
                   \u250f\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2513
                   \u2503   HuskSync Server ID config  \u2503
                   \u2503    Developed by William278   \u2503
                   \u2523\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u251b
                   \u2523\u2578 This file should contain the ID of this server as defined in your proxy config.
                   \u2517\u2578 If you join it using /server alpha, then set it to 'alpha' (case-sensitive)""")
public class Server
{
    @YamlKey("name")
    private String serverName;
    
    private Server(@NotNull final String serverName) {
        this.serverName = serverName;
    }
    
    private Server() {
    }
    
    @NotNull
    public static Server getDefault(@NotNull final HuskSync plugin) {
        return new Server(getDefaultServerName(plugin));
    }
    
    @NotNull
    private static String getDefaultServerName(@NotNull final HuskSync plugin) {
        try {
            for (final String s : List.of("HuskHomes", "HuskTowns")) {
                final File serverFile = Path.of(plugin.getDataFolder().getParent(), s, "server.yml").toFile();
                if (serverFile.exists()) {
                    return Annotaml.create(serverFile, Server.class).get().getName();
                }
            }
            final Path serverDirectory = Path.of(System.getProperty("user.dir"), new String[0]);
            return serverDirectory.getFileName().toString().trim();
        }
        catch (final Throwable e) {
            return "server";
        }
    }
    
    @Override
    public boolean equals(@NotNull final Object other) {
        if (other instanceof final Server server) {
            return server.getName().equalsIgnoreCase(this.getName());
        }
        return super.equals(other);
    }
    
    @NotNull
    public String getName() {
        return this.serverName;
    }
}
