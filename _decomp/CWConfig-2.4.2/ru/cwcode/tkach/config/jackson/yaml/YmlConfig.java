// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.jackson.yaml;

import ru.cwcode.tkach.config.server.ServerPlatform;
import ru.cwcode.tkach.config.base.Config;

public abstract class YmlConfig extends Config<YmlConfig>
{
    public String[] header() {
        return ServerPlatform.l10n.get("config.header.default", new Object[0]).split("\n");
    }
}
