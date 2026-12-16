// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.internal.version;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Arrays;
import org.bukkit.Server;
import java.util.LinkedHashMap;
import java.util.Map;

public class SupportedServerSoftware<ImplementationProvider>
{
    private final Map<ServerSoftware, ImplementationProvider> supportedVersions;
    
    public SupportedServerSoftware() {
        this.supportedVersions = new LinkedHashMap<ServerSoftware, ImplementationProvider>();
    }
    
    public void registerSupportedVersion(final ServerSoftware software, final ImplementationProvider implementationSupplier) {
        this.supportedVersions.put(software, implementationSupplier);
    }
    
    public void registerSupportedVersion(final ImplementationProvider implementationSupplier, final ServerSoftware... softwares) {
        for (final ServerSoftware software : softwares) {
            this.registerSupportedVersion(software, implementationSupplier);
        }
    }
    
    public ImplementationProvider getImplementationProvider(final ServerSoftware software) {
        return this.supportedVersions.get(software);
    }
    
    public static String getUnsupportedPlatformMessage(final Server server) {
        return server.getName() + " is not supported. Please run InvSee++ on (a fork of) one of the following server software: " + Arrays.stream(MinecraftPlatform.values()).map((Function<? super MinecraftPlatform, ?>)MinecraftPlatform::toString).collect((Collector<? super Object, ?, String>)Collectors.joining(", ", "[", "]")) + ".";
    }
    
    public String getUnsupportedVersionMessage(final MinecraftPlatform platform, final Server server) {
        return platform + " version " + server.getVersion() + " is not supported by this release of InvSee++. Please use one of the following " + platform + " versions: " + this.supportedVersions.keySet().stream().filter(software -> software.getPlatform() == platform).map(software -> software.getVersion().toString()).collect((Collector<? super Object, ?, String>)Collectors.joining(", ", "[", "]")) + ". Alternatively you can try upgrading InvSee++ if any of the versions listed here is older than your server's Minecraft version. InvSee++ is available on SpigotMC (recommended): https://www.spigotmc.org/resources/invsee.82342/ and on GitHub: https://github.com/Jannyboy11/InvSee-plus-plus/releases";
    }
}
