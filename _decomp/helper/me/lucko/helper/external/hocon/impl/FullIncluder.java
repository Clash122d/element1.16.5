// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.external.hocon.impl;

import me.lucko.helper.external.hocon.ConfigIncluderClasspath;
import me.lucko.helper.external.hocon.ConfigIncluderURL;
import me.lucko.helper.external.hocon.ConfigIncluderFile;
import me.lucko.helper.external.hocon.ConfigIncluder;

interface FullIncluder extends ConfigIncluder, ConfigIncluderFile, ConfigIncluderURL, ConfigIncluderClasspath
{
}
