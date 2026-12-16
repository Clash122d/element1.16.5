// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.function;

import ru.elementcraft.commons.__libraries__.h2.expression.TypedValueExpression;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarchar;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public final class XMLFunction extends FunctionN
{
    public static final int XMLATTR = 0;
    public static final int XMLCDATA = 1;
    public static final int XMLCOMMENT = 2;
    public static final int XMLNODE = 3;
    public static final int XMLSTARTDOC = 4;
    public static final int XMLTEXT = 5;
    private static final String[] NAMES;
    private final int function;
    
    public XMLFunction(final int function) {
        super(new Expression[4]);
        this.function = function;
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        switch (this.function) {
            case 3: {
                return this.xmlNode(sessionLocal);
            }
            case 4: {
                return ValueVarchar.get(StringUtils.xmlStartDoc(), sessionLocal);
            }
            default: {
                return super.getValue(sessionLocal);
            }
        }
    }
    
    private Value xmlNode(final SessionLocal sessionLocal) {
        final Value value = this.args[0].getValue(sessionLocal);
        if (value == ValueNull.INSTANCE) {
            return ValueNull.INSTANCE;
        }
        final int length = this.args.length;
        final String s = (length >= 2) ? this.args[1].getValue(sessionLocal).getString() : null;
        final String s2 = (length >= 3) ? this.args[2].getValue(sessionLocal).getString() : null;
        boolean boolean1;
        if (length >= 4) {
            final Value value2 = this.args[3].getValue(sessionLocal);
            if (value2 == ValueNull.INSTANCE) {
                return ValueNull.INSTANCE;
            }
            boolean1 = value2.getBoolean();
        }
        else {
            boolean1 = true;
        }
        return ValueVarchar.get(StringUtils.xmlNode(value.getString(), s, s2, boolean1), sessionLocal);
    }
    
    @Override
    protected Value getValue(final SessionLocal sessionLocal, Value value, final Value value2, final Value value3) {
        switch (this.function) {
            case 0: {
                value = ValueVarchar.get(StringUtils.xmlAttr(value.getString(), value2.getString()), sessionLocal);
                break;
            }
            case 1: {
                value = ValueVarchar.get(StringUtils.xmlCData(value.getString()), sessionLocal);
                break;
            }
            case 2: {
                value = ValueVarchar.get(StringUtils.xmlComment(value.getString()), sessionLocal);
                break;
            }
            case 5: {
                value = ValueVarchar.get(StringUtils.xmlText(value.getString(), value2 != null && value2.getBoolean()), sessionLocal);
                break;
            }
            default: {
                throw DbException.getInternalError("function=" + this.function);
            }
        }
        return value;
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        final boolean optimizeArguments = this.optimizeArguments(sessionLocal, true);
        int j = 0;
        int i = 0;
        switch (this.function) {
            case 0: {
                i = (j = 2);
                break;
            }
            case 3: {
                i = 1;
                j = 4;
                break;
            }
            case 1:
            case 2: {
                i = (j = 1);
                break;
            }
            case 4: {
                i = (j = 0);
                break;
            }
            case 5: {
                i = 1;
                j = 2;
                break;
            }
            default: {
                throw DbException.getInternalError("function=" + this.function);
            }
        }
        final int length = this.args.length;
        if (length < i || length > j) {
            throw DbException.get(7001, this.getName(), i + ".." + j);
        }
        this.type = TypeInfo.TYPE_VARCHAR;
        if (optimizeArguments) {
            return TypedValueExpression.getTypedIfNull(this.getValue(sessionLocal), this.type);
        }
        return this;
    }
    
    @Override
    public String getName() {
        return XMLFunction.NAMES[this.function];
    }
    
    static {
        NAMES = new String[] { "XMLATTR", "XMLCDATA", "XMLCOMMENT", "XMLNODE", "XMLSTARTDOC", "XMLTEXT" };
    }
}
