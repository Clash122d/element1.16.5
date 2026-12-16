// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.function;

import ru.elementcraft.commons.__libraries__.h2.expression.TypedValueExpression;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import java.util.regex.Matcher;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarchar;
import ru.elementcraft.commons.__libraries__.h2.engine.Mode;
import java.util.regex.PatternSyntaxException;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBoolean;
import java.util.regex.Pattern;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public final class RegexpFunction extends FunctionN
{
    public static final int REGEXP_LIKE = 0;
    public static final int REGEXP_REPLACE = 1;
    public static final int REGEXP_SUBSTR = 2;
    private static final String[] NAMES;
    private final int function;
    
    public RegexpFunction(final int function) {
        super(new Expression[(function == 0) ? 3 : 6]);
        this.function = function;
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        final Value value = this.args[0].getValue(sessionLocal);
        final Value value2 = this.args[1].getValue(sessionLocal);
        final int length = this.args.length;
        Value value4 = null;
        switch (this.function) {
            case 0: {
                final Value value3 = (length >= 3) ? this.args[2].getValue(sessionLocal) : null;
                if (value == ValueNull.INSTANCE || value2 == ValueNull.INSTANCE || value3 == ValueNull.INSTANCE) {
                    return ValueNull.INSTANCE;
                }
                final String string = value2.getString();
                final int regexpFlags = makeRegexpFlags((value3 != null) ? value3.getString() : null, false);
                try {
                    value4 = ValueBoolean.get(Pattern.compile(string, regexpFlags).matcher(value.getString()).find());
                    break;
                }
                catch (final PatternSyntaxException ex) {
                    throw DbException.get(22025, ex, string);
                }
            }
            case 1: {
                final String string2 = value.getString();
                if (sessionLocal.getMode().getEnum() == Mode.ModeEnum.Oracle) {
                    final String string3 = this.args[2].getValue(sessionLocal).getString();
                    final int n = (length >= 4) ? this.args[3].getValue(sessionLocal).getInt() : 1;
                    final int n2 = (length >= 5) ? this.args[4].getValue(sessionLocal).getInt() : 0;
                    final String s = (length >= 6) ? this.args[5].getValue(sessionLocal).getString() : null;
                    if (string2 == null) {
                        value4 = ValueNull.INSTANCE;
                    }
                    else {
                        final String string4 = value2.getString();
                        value4 = regexpReplace(sessionLocal, string2, (string4 != null) ? string4 : "", (string3 != null) ? string3 : "", n, n2, s);
                    }
                    break;
                }
                if (length > 4) {
                    throw DbException.get(7001, this.getName(), "3..4");
                }
                final Value value5 = this.args[2].getValue(sessionLocal);
                final Value value6 = (length == 4) ? this.args[3].getValue(sessionLocal) : null;
                if (value == ValueNull.INSTANCE || value2 == ValueNull.INSTANCE || value5 == ValueNull.INSTANCE || value6 == ValueNull.INSTANCE) {
                    value4 = ValueNull.INSTANCE;
                }
                else {
                    value4 = regexpReplace(sessionLocal, string2, value2.getString(), value5.getString(), 1, 0, (value6 != null) ? value6.getString() : null);
                }
                break;
            }
            case 2: {
                value4 = regexpSubstr(value, value2, (length >= 3) ? this.args[2].getValue(sessionLocal) : null, (length >= 4) ? this.args[3].getValue(sessionLocal) : null, (length >= 5) ? this.args[4].getValue(sessionLocal) : null, (length >= 6) ? this.args[5].getValue(sessionLocal) : null, sessionLocal);
                break;
            }
            default: {
                throw DbException.getInternalError("function=" + this.function);
            }
        }
        return value4;
    }
    
    private static Value regexpReplace(final SessionLocal sessionLocal, final String input, final String regex, String string, final int n, int n2, final String s) {
        final Mode mode = sessionLocal.getMode();
        if (mode.regexpReplaceBackslashReferences && (string.indexOf(92) >= 0 || string.indexOf(36) >= 0)) {
            final StringBuilder sb = new StringBuilder();
            for (int i = 0; i < string.length(); ++i) {
                char c = string.charAt(i);
                if (c == '$') {
                    sb.append('\\');
                }
                else if (c == '\\' && ++i < string.length()) {
                    c = string.charAt(i);
                    sb.append((char)((c >= '0' && c <= '9') ? 36 : 92));
                }
                sb.append(c);
            }
            string = sb.toString();
        }
        final boolean b = mode.getEnum() == Mode.ModeEnum.PostgreSQL;
        final int regexpFlags = makeRegexpFlags(s, b);
        if (b && (s == null || s.isEmpty() || !s.contains("g"))) {
            n2 = 1;
        }
        try {
            final Matcher region = Pattern.compile(regex, regexpFlags).matcher(input).region(n - 1, input.length());
            if (n2 == 0) {
                return ValueVarchar.get(region.replaceAll(string), sessionLocal);
            }
            final StringBuffer sb2 = new StringBuffer();
            int n3 = 1;
            while (region.find()) {
                if (n3 == n2) {
                    region.appendReplacement(sb2, string);
                    break;
                }
                ++n3;
            }
            region.appendTail(sb2);
            return ValueVarchar.get(sb2.toString(), sessionLocal);
        }
        catch (final PatternSyntaxException ex) {
            throw DbException.get(22025, ex, regex);
        }
        catch (final StringIndexOutOfBoundsException | IllegalArgumentException ex2) {
            throw DbException.get(22025, (Throwable)ex2, string);
        }
    }
    
    private static Value regexpSubstr(final Value value, final Value value2, final Value value3, final Value value4, final Value value5, final Value value6, final SessionLocal sessionLocal) {
        if (value == ValueNull.INSTANCE || value2 == ValueNull.INSTANCE || value3 == ValueNull.INSTANCE || value4 == ValueNull.INSTANCE || value6 == ValueNull.INSTANCE) {
            return ValueNull.INSTANCE;
        }
        final String string = value2.getString();
        final int start = (value3 != null) ? (value3.getInt() - 1) : 0;
        final int n = (value4 != null) ? value4.getInt() : 1;
        final String s = (value5 != null) ? value5.getString() : null;
        final int group = (value6 != null) ? value6.getInt() : 0;
        final int regexpFlags = makeRegexpFlags(s, false);
        try {
            final Matcher matcher = Pattern.compile(string, regexpFlags).matcher(value.getString());
            boolean b = matcher.find(start);
            for (int n2 = 1; n2 < n && b; b = matcher.find(), ++n2) {}
            if (!b) {
                return ValueNull.INSTANCE;
            }
            return ValueVarchar.get(matcher.group(group), sessionLocal);
        }
        catch (final PatternSyntaxException ex) {
            throw DbException.get(22025, ex, string);
        }
        catch (final IndexOutOfBoundsException ex2) {
            return ValueNull.INSTANCE;
        }
    }
    
    private static int makeRegexpFlags(final String s, final boolean b) {
        int n = 64;
        if (s != null) {
            for (int i = 0; i < s.length(); ++i) {
                switch (s.charAt(i)) {
                    case 'i': {
                        n |= 0x2;
                        break;
                    }
                    case 'c': {
                        n &= 0xFFFFFFFD;
                        break;
                    }
                    case 'n': {
                        n |= 0x20;
                        break;
                    }
                    case 'm': {
                        n |= 0x8;
                        break;
                    }
                    case 'g': {
                        if (b) {
                            break;
                        }
                        throw DbException.get(90008, s);
                    }
                }
            }
        }
        return n;
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        final boolean optimizeArguments = this.optimizeArguments(sessionLocal, true);
        int i = 0;
        int j = 0;
        switch (this.function) {
            case 0: {
                i = 2;
                j = 3;
                this.type = TypeInfo.TYPE_BOOLEAN;
                break;
            }
            case 1: {
                i = 3;
                j = 6;
                this.type = TypeInfo.TYPE_VARCHAR;
                break;
            }
            case 2: {
                i = 2;
                j = 6;
                this.type = TypeInfo.TYPE_VARCHAR;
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
        if (optimizeArguments) {
            return TypedValueExpression.getTypedIfNull(this.getValue(sessionLocal), this.type);
        }
        return this;
    }
    
    @Override
    public String getName() {
        return RegexpFunction.NAMES[this.function];
    }
    
    static {
        NAMES = new String[] { "REGEXP_LIKE", "REGEXP_REPLACE", "REGEXP_SUBSTR" };
    }
}
