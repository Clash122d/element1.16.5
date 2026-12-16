// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.com.typesafe.config.impl;

import xyz.jpenilla.announcerplus.lib.com.typesafe.config.ConfigIncluderClasspath;
import xyz.jpenilla.announcerplus.lib.com.typesafe.config.ConfigIncluderURL;
import xyz.jpenilla.announcerplus.lib.com.typesafe.config.ConfigIncluderFile;
import xyz.jpenilla.announcerplus.lib.com.typesafe.config.ConfigIncluder;

interface FullIncluder extends ConfigIncluder, ConfigIncluderFile, ConfigIncluderURL, ConfigIncluderClasspath
{
}
