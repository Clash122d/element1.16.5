// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.LobCreator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.LobCreationContext;

public interface LobCreatorBuilder
{
    LobCreator buildLobCreator(final LobCreationContext p0);
}
