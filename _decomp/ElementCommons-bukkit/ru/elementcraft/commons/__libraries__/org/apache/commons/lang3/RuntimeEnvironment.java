// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3;

import java.util.stream.Stream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class RuntimeEnvironment
{
    private static Boolean containsLine(final String path, final String line) {
        try (final Stream<String> stream = Files.lines(Paths.get(path, new String[0]))) {
            return stream.anyMatch(test -> test.contains(line));
        }
        catch (final IOException e) {
            return false;
        }
    }
    
    public static Boolean inContainer() {
        return inDocker() || inPodman();
    }
    
    static Boolean inDocker() {
        return containsLine("/proc/1/cgroup", "/docker");
    }
    
    static Boolean inPodman() {
        return containsLine("/proc/1/environ", "container=podman");
    }
    
    static Boolean inWsl() {
        return containsLine("/proc/1/environ", "container=wslcontainer_host_id");
    }
    
    @Deprecated
    public RuntimeEnvironment() {
    }
}
