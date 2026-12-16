// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.function;

import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.command.Command;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBoolean;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public final class SessionControlFunction extends Function1
{
    public static final int ABORT_SESSION = 0;
    public static final int CANCEL_SESSION = 1;
    private static final String[] NAMES;
    private final int function;
    
    public SessionControlFunction(final Expression expression, final int function) {
        super(expression);
        this.function = function;
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        final Value value = this.arg.getValue(sessionLocal);
        if (value == ValueNull.INSTANCE) {
            return ValueNull.INSTANCE;
        }
        final int int1 = value.getInt();
        sessionLocal.getUser().checkAdmin();
        final SessionLocal[] sessions = sessionLocal.getDatabase().getSessions(false);
        final int length = sessions.length;
        int i = 0;
    Label_0177:
        while (i < length) {
            final SessionLocal sessionLocal2 = sessions[i];
            if (sessionLocal2.getId() == int1) {
                final Command currentCommand = sessionLocal2.getCurrentCommand();
                switch (this.function) {
                    case 0: {
                        if (currentCommand != null) {
                            currentCommand.cancel();
                        }
                        sessionLocal2.close();
                        return ValueBoolean.TRUE;
                    }
                    case 1: {
                        if (currentCommand != null) {
                            currentCommand.cancel();
                            return ValueBoolean.TRUE;
                        }
                        break Label_0177;
                    }
                    default: {
                        throw DbException.getInternalError("function=" + this.function);
                    }
                }
            }
            else {
                ++i;
            }
        }
        return ValueBoolean.FALSE;
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        this.arg = this.arg.optimize(sessionLocal);
        this.type = TypeInfo.TYPE_BOOLEAN;
        return this;
    }
    
    @Override
    public boolean isEverything(final ExpressionVisitor expressionVisitor) {
        switch (expressionVisitor.getType()) {
            case 2:
            case 5:
            case 8: {
                return false;
            }
            default: {
                return super.isEverything(expressionVisitor);
            }
        }
    }
    
    @Override
    public String getName() {
        return SessionControlFunction.NAMES[this.function];
    }
    
    static {
        NAMES = new String[] { "ABORT_SESSION", "CANCEL_SESSION" };
    }
}
