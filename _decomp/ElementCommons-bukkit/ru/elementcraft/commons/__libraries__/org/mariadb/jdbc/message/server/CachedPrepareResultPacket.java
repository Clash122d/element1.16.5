// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.server;

import java.util.Iterator;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.export.Prepare;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Client;
import java.io.IOException;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Reader;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ReadableByteBuf;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.BasePreparedStatement;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

public final class CachedPrepareResultPacket extends PrepareResultPacket
{
    private final AtomicBoolean closing;
    private final AtomicBoolean cached;
    private final List<BasePreparedStatement> statements;
    
    public CachedPrepareResultPacket(final ReadableByteBuf buffer, final Reader reader, final Context context) throws IOException {
        super(buffer, reader, context);
        this.closing = new AtomicBoolean();
        this.cached = new AtomicBoolean();
        this.statements = new ArrayList<BasePreparedStatement>();
    }
    
    @Override
    public void close(final Client con) throws SQLException {
        if (!this.cached.get() && this.closing.compareAndSet(false, true)) {
            con.closePrepare(this);
        }
    }
    
    @Override
    public void decrementUse(final Client con, final BasePreparedStatement preparedStatement) throws SQLException {
        this.statements.remove(preparedStatement);
        if (this.statements.size() == 0 && !this.cached.get()) {
            this.close(con);
        }
    }
    
    public void incrementUse(final BasePreparedStatement preparedStatement) {
        if (this.closing.get()) {
            return;
        }
        if (preparedStatement != null) {
            this.statements.add(preparedStatement);
        }
    }
    
    public void unCache(final Client con) {
        this.cached.set(false);
        if (this.statements.size() <= 0) {
            try {
                this.close(con);
            }
            catch (final SQLException ex) {}
        }
    }
    
    public boolean cache() {
        return !this.closing.get() && this.cached.compareAndSet(false, true);
    }
    
    @Override
    public int getStatementId() {
        return this.statementId;
    }
    
    public void reset() {
        this.statementId = -1;
        for (final BasePreparedStatement stmt : this.statements) {
            stmt.reset();
        }
    }
}
