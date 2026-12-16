// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.dml;

import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.command.Prepared;

public class TransactionCommand extends Prepared
{
    private final int type;
    private String savepointName;
    private String transactionName;
    
    public TransactionCommand(final SessionLocal sessionLocal, final int type) {
        super(sessionLocal);
        this.type = type;
    }
    
    public void setSavepointName(final String savepointName) {
        this.savepointName = savepointName;
    }
    
    @Override
    public long update() {
        switch (this.type) {
            case 69: {
                this.session.setAutoCommit(true);
                break;
            }
            case 70: {
                this.session.setAutoCommit(false);
                break;
            }
            case 83: {
                this.session.begin();
                break;
            }
            case 71: {
                this.session.commit(false);
                break;
            }
            case 72: {
                this.session.rollback();
                break;
            }
            case 73: {
                this.session.getUser().checkAdmin();
                this.session.getDatabase().checkpoint();
                break;
            }
            case 74: {
                this.session.addSavepoint(this.savepointName);
                break;
            }
            case 75: {
                this.session.rollbackToSavepoint(this.savepointName);
                break;
            }
            case 76: {
                this.session.getUser().checkAdmin();
                this.session.getDatabase().sync();
                break;
            }
            case 77: {
                this.session.prepareCommit(this.transactionName);
                break;
            }
            case 78: {
                this.session.getUser().checkAdmin();
                this.session.setPreparedTransaction(this.transactionName, true);
                break;
            }
            case 79: {
                this.session.getUser().checkAdmin();
                this.session.setPreparedTransaction(this.transactionName, false);
                break;
            }
            case 80:
            case 82:
            case 84: {
                this.session.commit(false);
            }
            case 81: {
                this.session.getUser().checkAdmin();
                this.session.throttle();
                final Database database = this.session.getDatabase();
                if (database.setExclusiveSession(this.session, true)) {
                    database.setCompactMode(this.type);
                    database.setCloseDelay(0);
                    this.session.close();
                    break;
                }
                break;
            }
            default: {
                throw DbException.getInternalError("type=" + this.type);
            }
        }
        return 0L;
    }
    
    @Override
    public boolean isTransactional() {
        return true;
    }
    
    @Override
    public boolean needRecompile() {
        return false;
    }
    
    public void setTransactionName(final String transactionName) {
        this.transactionName = transactionName;
    }
    
    @Override
    public ResultInterface queryMeta() {
        return null;
    }
    
    @Override
    public int getType() {
        return this.type;
    }
    
    @Override
    public boolean isCacheable() {
        return true;
    }
}
