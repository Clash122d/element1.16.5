// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtitles.database.callable;

import java.sql.ResultSet;

@FunctionalInterface
public interface ResultCallback
{
    void execute(final ResultSet resultSet) throws Exception;
}
