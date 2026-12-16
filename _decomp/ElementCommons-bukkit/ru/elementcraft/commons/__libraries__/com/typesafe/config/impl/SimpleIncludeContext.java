// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.typesafe.config.impl;

import ru.elementcraft.commons.__libraries__.com.typesafe.config.ConfigSyntax;
import ru.elementcraft.commons.__libraries__.com.typesafe.config.ConfigParseable;
import ru.elementcraft.commons.__libraries__.com.typesafe.config.ConfigParseOptions;
import ru.elementcraft.commons.__libraries__.com.typesafe.config.ConfigIncludeContext;

class SimpleIncludeContext implements ConfigIncludeContext
{
    private final Parseable parseable;
    private final ConfigParseOptions options;
    
    SimpleIncludeContext(final Parseable parseable) {
        this.parseable = parseable;
        this.options = SimpleIncluder.clearForInclude(parseable.options());
    }
    
    private SimpleIncludeContext(final Parseable parseable, final ConfigParseOptions options) {
        this.parseable = parseable;
        this.options = options;
    }
    
    SimpleIncludeContext withParseable(final Parseable parseable) {
        if (parseable == this.parseable) {
            return this;
        }
        return new SimpleIncludeContext(parseable);
    }
    
    @Override
    public ConfigParseable relativeTo(final String filename) {
        if (ConfigImpl.traceLoadsEnabled()) {
            ConfigImpl.trace("Looking for '" + filename + "' relative to " + this.parseable);
        }
        if (this.parseable != null) {
            return this.parseable.relativeTo(filename);
        }
        return null;
    }
    
    @Override
    public ConfigParseOptions parseOptions() {
        return this.options;
    }
    
    @Override
    public ConfigIncludeContext setParseOptions(final ConfigParseOptions options) {
        return new SimpleIncludeContext(this.parseable, options.setSyntax(null).setOriginDescription(null));
    }
}
