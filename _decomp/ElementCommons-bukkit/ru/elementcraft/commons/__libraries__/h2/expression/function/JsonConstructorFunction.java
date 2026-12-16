// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.function;

import ru.elementcraft.commons.__libraries__.h2.expression.TypedValueExpression;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.expression.Format;
import ru.elementcraft.commons.__libraries__.h2.expression.Subquery;
import ru.elementcraft.commons.__libraries__.h2.util.json.JsonConstructorUtils;
import ru.elementcraft.commons.__libraries__.h2.value.ValueJson;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.io.ByteArrayOutputStream;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionWithFlags;
import ru.elementcraft.commons.__libraries__.h2.expression.OperationN;

public final class JsonConstructorFunction extends OperationN implements ExpressionWithFlags, NamedExpression
{
    private final boolean array;
    private int flags;
    
    public JsonConstructorFunction(final boolean array) {
        super(new Expression[4]);
        this.array = array;
    }
    
    @Override
    public void setFlags(final int flags) {
        this.flags = flags;
    }
    
    @Override
    public int getFlags() {
        return this.flags;
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        return this.array ? this.jsonArray(sessionLocal, this.args) : this.jsonObject(sessionLocal, this.args);
    }
    
    private Value jsonObject(final SessionLocal sessionLocal, final Expression[] array) {
        final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(123);
        int i = 0;
        while (i < array.length) {
            final String string = array[i++].getValue(sessionLocal).getString();
            if (string == null) {
                throw DbException.getInvalidValueException("JSON_OBJECT key", "NULL");
            }
            Value value = array[i++].getValue(sessionLocal);
            if (value == ValueNull.INSTANCE) {
                if ((this.flags & 0x1) != 0x0) {
                    continue;
                }
                value = ValueJson.NULL;
            }
            JsonConstructorUtils.jsonObjectAppend(byteArrayOutputStream, string, value);
        }
        return JsonConstructorUtils.jsonObjectFinish(byteArrayOutputStream, this.flags);
    }
    
    private Value jsonArray(final SessionLocal sessionLocal, final Expression[] array) {
        final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(91);
        final int length = array.length;
        Label_0217: {
            if (length == 1) {
                final Expression expression = array[0];
                if (expression instanceof Subquery) {
                    final Iterator<Value> iterator = ((Subquery)expression).getAllRows(sessionLocal).iterator();
                    while (iterator.hasNext()) {
                        JsonConstructorUtils.jsonArrayAppend(byteArrayOutputStream, iterator.next(), this.flags);
                    }
                    break Label_0217;
                }
                if (expression instanceof Format) {
                    final Format format = (Format)expression;
                    final Expression subexpression = format.getSubexpression(0);
                    if (subexpression instanceof Subquery) {
                        final Iterator<Value> iterator2 = ((Subquery)subexpression).getAllRows(sessionLocal).iterator();
                        while (iterator2.hasNext()) {
                            JsonConstructorUtils.jsonArrayAppend(byteArrayOutputStream, format.getValue(iterator2.next()), this.flags);
                        }
                        break Label_0217;
                    }
                }
            }
            int i = 0;
            while (i < length) {
                JsonConstructorUtils.jsonArrayAppend(byteArrayOutputStream, array[i++].getValue(sessionLocal), this.flags);
            }
        }
        byteArrayOutputStream.write(93);
        return ValueJson.getInternal(byteArrayOutputStream.toByteArray());
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        final boolean optimizeArguments = this.optimizeArguments(sessionLocal, true);
        this.type = TypeInfo.TYPE_JSON;
        if (optimizeArguments) {
            return TypedValueExpression.getTypedIfNull(this.getValue(sessionLocal), this.type);
        }
        return this;
    }
    
    @Override
    public StringBuilder getUnenclosedSQL(final StringBuilder sb, final int n) {
        sb.append(this.getName()).append('(');
        if (this.array) {
            Expression.writeExpressions(sb, this.args, n);
        }
        else {
            int i = 0;
            while (i < this.args.length) {
                if (i > 0) {
                    sb.append(", ");
                }
                this.args[i++].getUnenclosedSQL(sb, n).append(": ");
                this.args[i++].getUnenclosedSQL(sb, n);
            }
        }
        return getJsonFunctionFlagsSQL(sb, this.flags, this.array).append(')');
    }
    
    public static StringBuilder getJsonFunctionFlagsSQL(final StringBuilder sb, final int n, final boolean b) {
        if ((n & 0x1) != 0x0) {
            if (!b) {
                sb.append(" ABSENT ON NULL");
            }
        }
        else if (b) {
            sb.append(" NULL ON NULL");
        }
        if (!b && (n & 0x2) != 0x0) {
            sb.append(" WITH UNIQUE KEYS");
        }
        return sb;
    }
    
    @Override
    public String getName() {
        return this.array ? "JSON_ARRAY" : "JSON_OBJECT";
    }
}
