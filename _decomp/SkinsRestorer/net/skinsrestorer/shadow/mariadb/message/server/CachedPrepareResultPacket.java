// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.message.server;

import java.util.Iterator;
import java.sql.SQLException;
import net.skinsrestorer.shadow.mariadb.export.Prepare;
import net.skinsrestorer.shadow.mariadb.client.Client;
import java.io.IOException;
import java.util.ArrayList;
import net.skinsrestorer.shadow.mariadb.client.Context;
import net.skinsrestorer.shadow.mariadb.client.socket.Reader;
import net.skinsrestorer.shadow.mariadb.client.ReadableByteBuf;
import net.skinsrestorer.shadow.mariadb.ServerPreparedStatement;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

public final class CachedPrepareResultPacket extends PrepareResultPacket
{
    private final AtomicBoolean closing;
    private final AtomicBoolean cached;
    private final List<ServerPreparedStatement> statements;
    
    public CachedPrepareResultPacket(final ReadableByteBuf buffer, final Reader reader, final Context context) throws IOException {
        super(buffer, reader, context);
        this.closing = new AtomicBoolean();
        this.cached = new AtomicBoolean();
        this.statements = new ArrayList<ServerPreparedStatement>();
    }
    
    @Override
    public void close(final Client con) throws SQLException {
        if (!this.cached.get() && this.closing.compareAndSet(false, true)) {
            con.closePrepare(this);
        }
    }
    
    @Override
    public void decrementUse(final Client con, final ServerPreparedStatement preparedStatement) throws SQLException {
        this.statements.remove(preparedStatement);
        if (this.statements.size() == 0 && !this.cached.get()) {
            this.close(con);
        }
    }
    
    public void incrementUse(final ServerPreparedStatement preparedStatement) {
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
        for (final ServerPreparedStatement stmt : this.statements) {
            stmt.reset();
        }
    }
}
