// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocol;

import java.util.SortedSet;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.api.protocol.version.ServerProtocolVersion;

record ServerProtocolVersionRange(ProtocolVersion lowestSupportedProtocolVersion, ProtocolVersion highestSupportedProtocolVersion, SortedSet<ProtocolVersion> supportedProtocolVersions) implements ServerProtocolVersion {}
