// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.util;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonGenerator;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonFactory;

public interface JsonGeneratorDecorator
{
    JsonGenerator decorate(final JsonFactory p0, final JsonGenerator p1);
}
