// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command;

import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.h2.engine.DbObject;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import ru.elementcraft.commons.__libraries__.h2.result.ResultWithGeneratedKeys;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.expression.ParameterInterface;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Parameter;
import java.util.ArrayList;

class CommandList extends Command
{
    private CommandContainer command;
    private final ArrayList<Prepared> commands;
    private final ArrayList<Parameter> parameters;
    private String remaining;
    private Command remainingCommand;
    
    CommandList(final SessionLocal sessionLocal, final String s, final CommandContainer command, final ArrayList<Prepared> commands, final ArrayList<Parameter> parameters, final String remaining) {
        super(sessionLocal, s);
        this.command = command;
        this.commands = commands;
        this.parameters = parameters;
        this.remaining = remaining;
    }
    
    @Override
    public ArrayList<? extends ParameterInterface> getParameters() {
        return this.parameters;
    }
    
    private void executeRemaining() {
        for (final Prepared prepared : this.commands) {
            prepared.prepare();
            if (prepared.isQuery()) {
                prepared.query(0L);
            }
            else {
                prepared.update();
            }
        }
        if (this.remaining != null) {
            this.remainingCommand = this.session.prepareLocal(this.remaining);
            this.remaining = null;
            if (this.remainingCommand.isQuery()) {
                this.remainingCommand.query(0L);
            }
            else {
                this.remainingCommand.update(null);
            }
        }
    }
    
    @Override
    public ResultWithGeneratedKeys update(final Object o) {
        final ResultWithGeneratedKeys executeUpdate = this.command.executeUpdate(null);
        this.executeRemaining();
        return executeUpdate;
    }
    
    @Override
    public ResultInterface query(final long n) {
        final ResultInterface query = this.command.query(n);
        this.executeRemaining();
        return query;
    }
    
    @Override
    public void stop() {
        this.command.stop();
        final Iterator<Prepared> iterator = this.commands.iterator();
        while (iterator.hasNext()) {
            CommandContainer.clearCTE(this.session, iterator.next());
        }
        if (this.remainingCommand != null) {
            this.remainingCommand.stop();
        }
    }
    
    @Override
    public boolean isQuery() {
        return this.command.isQuery();
    }
    
    @Override
    public boolean isTransactional() {
        return true;
    }
    
    @Override
    public boolean isReadOnly() {
        return false;
    }
    
    @Override
    public ResultInterface queryMeta() {
        return this.command.queryMeta();
    }
    
    @Override
    public int getCommandType() {
        return this.command.getCommandType();
    }
    
    @Override
    public Set<DbObject> getDependencies() {
        final HashSet set = new HashSet();
        final Iterator<Prepared> iterator = this.commands.iterator();
        while (iterator.hasNext()) {
            iterator.next().collectDependencies(set);
        }
        return set;
    }
    
    @Override
    protected boolean isCurrentCommandADefineCommand() {
        return this.command.isCurrentCommandADefineCommand();
    }
}
