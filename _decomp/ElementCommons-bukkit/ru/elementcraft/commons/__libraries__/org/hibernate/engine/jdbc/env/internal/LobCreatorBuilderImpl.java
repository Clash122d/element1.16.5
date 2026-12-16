// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.NonContextualLobCreator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.LobCreator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.LobCreationContext;
import java.sql.Connection;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import java.util.EnumSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.LobCreatorBuilder;

public class LobCreatorBuilderImpl implements LobCreatorBuilder
{
    private final EnumSet<LobTypes> supportedContextualLobTypes;
    
    public LobCreatorBuilderImpl(final EnumSet<LobTypes> supportedContextualLobTypes) {
        this.supportedContextualLobTypes = supportedContextualLobTypes;
    }
    
    public static LobCreatorBuilderImpl makeLobCreatorBuilder(final Dialect dialect, final Map<String, Object> configValues, final Connection jdbcConnection) {
        final EnumSet<LobTypes> supportedContextualLobTypes = LobCreationHelper.getSupportedContextualLobTypes(dialect, configValues, jdbcConnection);
        return new LobCreatorBuilderImpl(supportedContextualLobTypes);
    }
    
    public static LobCreatorBuilderImpl makeLobCreatorBuilder() {
        LobCreationLogging.LOB_MESSAGE_LOGGER.disablingContextualLOBCreationSinceConnectionNull();
        return new LobCreatorBuilderImpl(LobCreationHelper.NONE);
    }
    
    @Override
    public LobCreator buildLobCreator(final LobCreationContext lobCreationContext) {
        if (this.supportedContextualLobTypes.isEmpty()) {
            return NonContextualLobCreator.INSTANCE;
        }
        if (!this.supportedContextualLobTypes.contains(LobTypes.BLOB) || !this.supportedContextualLobTypes.contains(LobTypes.CLOB)) {
            LobCreationLogging.LOB_LOGGER.debug("Unexpected condition resolving type of LobCreator to use. Falling back to NonContextualLobCreator");
            return NonContextualLobCreator.INSTANCE;
        }
        if (!this.supportedContextualLobTypes.contains(LobTypes.NCLOB)) {
            return new BlobAndClobCreator(lobCreationContext);
        }
        return new StandardLobCreator(lobCreationContext);
    }
}
