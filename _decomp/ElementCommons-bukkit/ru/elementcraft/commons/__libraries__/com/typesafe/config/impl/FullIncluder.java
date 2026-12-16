// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.typesafe.config.impl;

import ru.elementcraft.commons.__libraries__.com.typesafe.config.ConfigIncluderClasspath;
import ru.elementcraft.commons.__libraries__.com.typesafe.config.ConfigIncluderURL;
import ru.elementcraft.commons.__libraries__.com.typesafe.config.ConfigIncluderFile;
import ru.elementcraft.commons.__libraries__.com.typesafe.config.ConfigIncluder;

interface FullIncluder extends ConfigIncluder, ConfigIncluderFile, ConfigIncluderURL, ConfigIncluderClasspath
{
}
