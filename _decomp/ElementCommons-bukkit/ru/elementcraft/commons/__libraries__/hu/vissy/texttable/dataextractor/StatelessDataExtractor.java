// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.hu.vissy.texttable.dataextractor;

import java.util.function.Function;

public class StatelessDataExtractor<D, T> extends DataExtractor<D, Void, T>
{
    public StatelessDataExtractor(final Function<D, T> rowDataExtractor) {
        super((d, s) -> rowDataExtractor.apply(d), () -> null, s -> null);
    }
}
