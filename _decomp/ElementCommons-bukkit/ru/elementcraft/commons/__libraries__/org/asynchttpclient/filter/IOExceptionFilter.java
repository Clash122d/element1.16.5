// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.filter;

public interface IOExceptionFilter
{
     <T> FilterContext<T> filter(final FilterContext<T> p0) throws FilterException;
}
