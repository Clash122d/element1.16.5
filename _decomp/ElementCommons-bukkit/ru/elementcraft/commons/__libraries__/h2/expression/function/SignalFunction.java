// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.function;

import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import java.util.regex.Pattern;

public final class SignalFunction extends Function2
{
    private static final Pattern SIGNAL_PATTERN;
    
    public SignalFunction(final Expression expression, final Expression expression2) {
        super(expression, expression2);
    }
    
    public Value getValue(final SessionLocal sessionLocal, final Value value, final Value value2) {
        final String string = value.getString();
        if (string.startsWith("00") || !SignalFunction.SIGNAL_PATTERN.matcher(string).matches()) {
            throw DbException.getInvalidValueException("SQLSTATE", string);
        }
        throw DbException.fromUser(string, value2.getString());
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        this.left = this.left.optimize(sessionLocal);
        this.right = this.right.optimize(sessionLocal);
        this.type = TypeInfo.TYPE_NULL;
        return this;
    }
    
    @Override
    public String getName() {
        return "SIGNAL";
    }
    
    static {
        SIGNAL_PATTERN = Pattern.compile("[0-9A-Z]{5}");
    }
}
