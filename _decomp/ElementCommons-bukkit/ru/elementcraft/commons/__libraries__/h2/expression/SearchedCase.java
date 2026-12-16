// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression;

import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;

public final class SearchedCase extends OperationN
{
    public SearchedCase() {
        super(new Expression[4]);
    }
    
    public SearchedCase(final Expression[] array) {
        super(array);
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        final int n = this.args.length - 1;
        for (int i = 0; i < n; i += 2) {
            if (this.args[i].getBooleanValue(sessionLocal)) {
                return this.args[i + 1].getValue(sessionLocal).convertTo(this.type, sessionLocal);
            }
        }
        if ((n & 0x1) == 0x0) {
            return this.args[n].getValue(sessionLocal).convertTo(this.type, sessionLocal);
        }
        return ValueNull.INSTANCE;
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        TypeInfo type = TypeInfo.TYPE_UNKNOWN;
        final int n = this.args.length - 1;
        int n2 = 1;
        for (int i = 0; i < n; i += 2) {
            final Expression optimize = this.args[i].optimize(sessionLocal);
            final Expression optimize2 = this.args[i + 1].optimize(sessionLocal);
            if (n2 != 0) {
                if (optimize.isConstant()) {
                    if (optimize.getBooleanValue(sessionLocal)) {
                        return optimize2;
                    }
                }
                else {
                    n2 = 0;
                }
            }
            this.args[i] = optimize;
            this.args[i + 1] = optimize2;
            type = SimpleCase.combineTypes(type, optimize2);
        }
        if ((n & 0x1) == 0x0) {
            final Expression optimize3 = this.args[n].optimize(sessionLocal);
            if (n2 != 0) {
                return optimize3;
            }
            this.args[n] = optimize3;
            type = SimpleCase.combineTypes(type, optimize3);
        }
        else if (n2 != 0) {
            return ValueExpression.NULL;
        }
        if (type.getValueType() == -1) {
            type = TypeInfo.TYPE_VARCHAR;
        }
        this.type = type;
        return this;
    }
    
    @Override
    public StringBuilder getUnenclosedSQL(final StringBuilder sb, final int n) {
        sb.append("CASE");
        final int n2 = this.args.length - 1;
        for (int i = 0; i < n2; i += 2) {
            sb.append(" WHEN ");
            this.args[i].getUnenclosedSQL(sb, n);
            sb.append(" THEN ");
            this.args[i + 1].getUnenclosedSQL(sb, n);
        }
        if ((n2 & 0x1) == 0x0) {
            sb.append(" ELSE ");
            this.args[n2].getUnenclosedSQL(sb, n);
        }
        return sb.append(" END");
    }
}
