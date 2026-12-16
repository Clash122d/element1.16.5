// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.hu.vissy.texttable.dataconverter;

public class TrivialDataConverter<T> implements DataConverter<T>
{
    @Override
    public String convert(final T data) {
        return (data == null) ? "" : data.toString();
    }
}
