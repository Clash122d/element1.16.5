// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.dump;

import java.util.Set;

record VersionInfo(String javaVersion, String operatingSystem, int serverProtocol, String serverVersion, Set<String> enabledProtocols, String platformName, String platformVersion, String pluginVersion, String implementationVersion, Set<String> subPlatforms) {}
