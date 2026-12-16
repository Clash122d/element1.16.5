// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.condition;

import ru.elementcraft.commons.__libraries__.h2.table.ColumnResolver;
import java.util.regex.PatternSyntaxException;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBoolean;
import ru.elementcraft.commons.__libraries__.h2.index.IndexCondition;
import ru.elementcraft.commons.__libraries__.h2.value.DataType;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionColumn;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarchar;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarcharIgnoreCase;
import ru.elementcraft.commons.__libraries__.h2.expression.SearchedCase;
import ru.elementcraft.commons.__libraries__.h2.expression.ValueExpression;
import ru.elementcraft.commons.__libraries__.h2.expression.TypedValueExpression;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import java.util.regex.Pattern;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.value.CompareMode;

public final class CompareLike extends Condition
{
    private static final int MATCH = 0;
    private static final int ONE = 1;
    private static final int ANY = 2;
    private final CompareMode compareMode;
    private final String defaultEscape;
    private final LikeType likeType;
    private Expression left;
    private final boolean not;
    private final boolean whenOperand;
    private Expression right;
    private Expression escape;
    private boolean isInit;
    private char[] patternChars;
    private String patternString;
    private int[] patternTypes;
    private int patternLength;
    private Pattern patternRegexp;
    private boolean ignoreCase;
    private boolean fastCompare;
    private boolean invalidPattern;
    private boolean shortcutToStartsWith;
    private boolean shortcutToEndsWith;
    private boolean shortcutToContains;
    
    public CompareLike(final Database database, final Expression expression, final boolean b, final boolean b2, final Expression expression2, final Expression expression3, final LikeType likeType) {
        this(database.getCompareMode(), database.getSettings().defaultEscape, expression, b, b2, expression2, expression3, likeType);
    }
    
    public CompareLike(final CompareMode compareMode, final String defaultEscape, final Expression left, final boolean not, final boolean whenOperand, final Expression right, final Expression escape, final LikeType likeType) {
        this.compareMode = compareMode;
        this.defaultEscape = defaultEscape;
        this.likeType = likeType;
        this.left = left;
        this.not = not;
        this.whenOperand = whenOperand;
        this.right = right;
        this.escape = escape;
    }
    
    private static Character getEscapeChar(final String s) {
        return (s == null || s.isEmpty()) ? null : Character.valueOf(s.charAt(0));
    }
    
    @Override
    public boolean needParentheses() {
        return true;
    }
    
    @Override
    public StringBuilder getUnenclosedSQL(final StringBuilder sb, final int n) {
        return this.getWhenSQL(this.left.getSQL(sb, n, 0), n);
    }
    
    @Override
    public StringBuilder getWhenSQL(final StringBuilder sb, final int n) {
        if (this.not) {
            sb.append(" NOT");
        }
        switch (this.likeType) {
            case LIKE:
            case ILIKE: {
                sb.append((this.likeType == LikeType.LIKE) ? " LIKE " : " ILIKE ");
                this.right.getSQL(sb, n, 0);
                if (this.escape != null) {
                    this.escape.getSQL(sb.append(" ESCAPE "), n, 0);
                    break;
                }
                break;
            }
            case REGEXP: {
                sb.append(" REGEXP ");
                this.right.getSQL(sb, n, 0);
                break;
            }
            default: {
                throw DbException.getUnsupportedException(this.likeType.name());
            }
        }
        return sb;
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        this.left = this.left.optimize(sessionLocal);
        this.right = this.right.optimize(sessionLocal);
        if (this.likeType == LikeType.ILIKE || this.left.getType().getValueType() == 4) {
            this.ignoreCase = true;
        }
        if (this.escape != null) {
            this.escape = this.escape.optimize(sessionLocal);
        }
        if (this.whenOperand) {
            return this;
        }
        if (this.left.isValueSet() && this.left.getValue(sessionLocal) == ValueNull.INSTANCE) {
            return TypedValueExpression.UNKNOWN;
        }
        if (this.right.isValueSet() && (this.escape == null || this.escape.isValueSet())) {
            if (this.left.isValueSet()) {
                return ValueExpression.getBoolean(this.getValue(sessionLocal));
            }
            final Value value = this.right.getValue(sessionLocal);
            if (value == ValueNull.INSTANCE) {
                return TypedValueExpression.UNKNOWN;
            }
            final Value value2 = (this.escape == null) ? null : this.escape.getValue(sessionLocal);
            if (value2 == ValueNull.INSTANCE) {
                return TypedValueExpression.UNKNOWN;
            }
            final String string = value.getString();
            this.initPattern(string, this.getEscapeChar(value2));
            if (this.invalidPattern) {
                return TypedValueExpression.UNKNOWN;
            }
            if (this.likeType != LikeType.REGEXP && "%".equals(string)) {
                return new SearchedCase(new Expression[] { new NullPredicate(this.left, true, false), ValueExpression.getBoolean(!this.not), TypedValueExpression.UNKNOWN }).optimize(sessionLocal);
            }
            if (this.isFullMatch()) {
                return new Comparison(this.not ? 1 : 0, this.left, ValueExpression.get(this.ignoreCase ? ValueVarcharIgnoreCase.get(this.patternString) : ValueVarchar.get(this.patternString)), false).optimize(sessionLocal);
            }
            this.isInit = true;
        }
        return this;
    }
    
    private Character getEscapeChar(final Value value) {
        if (value == null) {
            return getEscapeChar(this.defaultEscape);
        }
        final String string = value.getString();
        Character c;
        if (string == null) {
            c = getEscapeChar(this.defaultEscape);
        }
        else if (string.length() == 0) {
            c = null;
        }
        else {
            if (string.length() > 1) {
                throw DbException.get(22025, string);
            }
            c = string.charAt(0);
        }
        return c;
    }
    
    @Override
    public void createIndexConditions(final SessionLocal sessionLocal, final TableFilter tableFilter) {
        if (this.not || this.whenOperand || this.likeType == LikeType.REGEXP || !(this.left instanceof ExpressionColumn)) {
            return;
        }
        final ExpressionColumn expressionColumn = (ExpressionColumn)this.left;
        if (tableFilter != expressionColumn.getTableFilter() || !TypeInfo.haveSameOrdering(expressionColumn.getType(), this.ignoreCase ? TypeInfo.TYPE_VARCHAR_IGNORECASE : TypeInfo.TYPE_VARCHAR)) {
            return;
        }
        if (!this.right.isEverything(ExpressionVisitor.INDEPENDENT_VISITOR)) {
            return;
        }
        if (this.escape != null && !this.escape.isEverything(ExpressionVisitor.INDEPENDENT_VISITOR)) {
            return;
        }
        final String string = this.right.getValue(sessionLocal).getString();
        if (!this.isInit) {
            final Value value = (this.escape == null) ? null : this.escape.getValue(sessionLocal);
            if (value == ValueNull.INSTANCE) {
                throw DbException.getInternalError();
            }
            this.initPattern(string, this.getEscapeChar(value));
        }
        if (this.invalidPattern) {
            return;
        }
        if (this.patternLength <= 0 || this.patternTypes[0] != 0) {
            return;
        }
        if (!DataType.isStringType(expressionColumn.getColumn().getType().getValueType())) {
            return;
        }
        int n = 0;
        final StringBuilder sb = new StringBuilder();
        while (n < this.patternLength && this.patternTypes[n] == 0) {
            sb.append(this.patternChars[n++]);
        }
        final String string2 = sb.toString();
        if (n == this.patternLength) {
            tableFilter.addIndexCondition(IndexCondition.get(0, expressionColumn, ValueExpression.get(ValueVarchar.get(string2))));
        }
        else if (string2.length() > 0) {
            tableFilter.addIndexCondition(IndexCondition.get(5, expressionColumn, ValueExpression.get(ValueVarchar.get(string2))));
            final char char1 = string2.charAt(string2.length() - 1);
            for (char c = '\u0001'; c < '\u07d0'; ++c) {
                final String string3 = string2.substring(0, string2.length() - 1) + (char)(char1 + c);
                if (this.compareMode.compareString(string2, string3, this.ignoreCase) < 0) {
                    tableFilter.addIndexCondition(IndexCondition.get(2, expressionColumn, ValueExpression.get(ValueVarchar.get(string3))));
                    break;
                }
            }
        }
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        return this.getValue(sessionLocal, this.left.getValue(sessionLocal));
    }
    
    @Override
    public boolean getWhenValue(final SessionLocal sessionLocal, final Value value) {
        if (!this.whenOperand) {
            return super.getWhenValue(sessionLocal, value);
        }
        return this.getValue(sessionLocal, value).isTrue();
    }
    
    private Value getValue(final SessionLocal sessionLocal, final Value value) {
        if (value == ValueNull.INSTANCE) {
            return ValueNull.INSTANCE;
        }
        if (!this.isInit) {
            final Value value2 = this.right.getValue(sessionLocal);
            if (value2 == ValueNull.INSTANCE) {
                return ValueNull.INSTANCE;
            }
            final String string = value2.getString();
            final Value value3 = (this.escape == null) ? null : this.escape.getValue(sessionLocal);
            if (value3 == ValueNull.INSTANCE) {
                return ValueNull.INSTANCE;
            }
            this.initPattern(string, this.getEscapeChar(value3));
        }
        if (this.invalidPattern) {
            return ValueNull.INSTANCE;
        }
        final String string2 = value.getString();
        boolean b;
        if (this.likeType == LikeType.REGEXP) {
            b = this.patternRegexp.matcher(string2).find();
        }
        else if (this.shortcutToStartsWith) {
            b = string2.regionMatches(this.ignoreCase, 0, this.patternString, 0, this.patternLength - 1);
        }
        else if (this.shortcutToEndsWith) {
            b = string2.regionMatches(this.ignoreCase, string2.length() - this.patternLength + 1, this.patternString, 1, this.patternLength - 1);
        }
        else if (this.shortcutToContains) {
            final String substring = this.patternString.substring(1, this.patternString.length() - 1);
            if (this.ignoreCase) {
                b = containsIgnoreCase(string2, substring);
            }
            else {
                b = string2.contains(substring);
            }
        }
        else {
            b = this.compareAt(string2, 0, 0, string2.length(), this.patternChars, this.patternTypes);
        }
        return ValueBoolean.get(this.not ^ b);
    }
    
    private static boolean containsIgnoreCase(final String s, final String other) {
        final int length = other.length();
        if (length == 0) {
            return true;
        }
        final char lowerCase = Character.toLowerCase(other.charAt(0));
        final char upperCase = Character.toUpperCase(other.charAt(0));
        for (int i = s.length() - length; i >= 0; --i) {
            final char char1 = s.charAt(i);
            if (char1 == lowerCase || char1 == upperCase) {
                if (s.regionMatches(true, i, other, 0, length)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    private boolean compareAt(final String s, int i, int j, final int n, final char[] array, final int[] array2) {
        while (i < this.patternLength) {
            switch (array2[i]) {
                case 0: {
                    if (j >= n || !this.compare(array, s, i, j++)) {
                        return false;
                    }
                    break;
                }
                case 1: {
                    if (j++ >= n) {
                        return false;
                    }
                    break;
                }
                case 2: {
                    if (++i >= this.patternLength) {
                        return true;
                    }
                    while (j < n) {
                        if (this.compare(array, s, i, j) && this.compareAt(s, i, j, n, array, array2)) {
                            return true;
                        }
                        ++j;
                    }
                    return false;
                }
                default: {
                    throw DbException.getInternalError(Integer.toString(array2[i]));
                }
            }
            ++i;
        }
        return j == n;
    }
    
    private boolean compare(final char[] array, final String s, final int n, final int index) {
        return array[n] == s.charAt(index) || (!this.fastCompare && this.compareMode.equalsChars(this.patternString, n, s, index, this.ignoreCase));
    }
    
    @Override
    public boolean isWhenConditionOperand() {
        return this.whenOperand;
    }
    
    public boolean test(final String s, final String s2, final char c) {
        this.initPattern(s, c);
        return this.test(s2);
    }
    
    public boolean test(final String s) {
        return !this.invalidPattern && this.compareAt(s, 0, 0, s.length(), this.patternChars, this.patternTypes);
    }
    
    public void initPattern(final String regex, final Character c) {
        if (this.compareMode.getName().equals("OFF") && !this.ignoreCase) {
            this.fastCompare = true;
        }
        if (this.likeType == LikeType.REGEXP) {
            this.patternString = regex;
            try {
                if (this.ignoreCase) {
                    this.patternRegexp = Pattern.compile(regex, 2);
                }
                else {
                    this.patternRegexp = Pattern.compile(regex);
                }
            }
            catch (final PatternSyntaxException ex) {
                throw DbException.get(22025, ex, regex);
            }
            return;
        }
        this.patternLength = 0;
        if (regex == null) {
            this.patternTypes = null;
            this.patternChars = null;
            return;
        }
        final int length = regex.length();
        this.patternChars = new char[length];
        this.patternTypes = new int[length];
        int n = 0;
        for (int i = 0; i < length; ++i) {
            char c2 = regex.charAt(i);
            int n2;
            if (c != null && c == c2) {
                if (i >= length - 1) {
                    this.invalidPattern = true;
                    return;
                }
                c2 = regex.charAt(++i);
                n2 = 0;
                n = 0;
            }
            else if (c2 == '%') {
                if (n != 0) {
                    continue;
                }
                n2 = 2;
                n = 1;
            }
            else if (c2 == '_') {
                n2 = 1;
            }
            else {
                n2 = 0;
                n = 0;
            }
            this.patternTypes[this.patternLength] = n2;
            this.patternChars[this.patternLength++] = c2;
        }
        for (int j = 0; j < this.patternLength - 1; ++j) {
            if (this.patternTypes[j] == 2 && this.patternTypes[j + 1] == 1) {
                this.patternTypes[j] = 1;
                this.patternTypes[j + 1] = 2;
            }
        }
        this.patternString = new String(this.patternChars, 0, this.patternLength);
        this.shortcutToStartsWith = false;
        this.shortcutToEndsWith = false;
        this.shortcutToContains = false;
        if (this.compareMode.getName().equals("OFF") && this.patternLength > 1) {
            int n3;
            for (n3 = 0; n3 < this.patternLength && this.patternTypes[n3] == 0; ++n3) {}
            if (n3 == this.patternLength - 1 && this.patternTypes[this.patternLength - 1] == 2) {
                this.shortcutToStartsWith = true;
                return;
            }
        }
        if (this.compareMode.getName().equals("OFF") && this.patternLength > 1 && this.patternTypes[0] == 2) {
            int n4;
            for (n4 = 1; n4 < this.patternLength && this.patternTypes[n4] == 0; ++n4) {}
            if (n4 == this.patternLength) {
                this.shortcutToEndsWith = true;
                return;
            }
        }
        if (this.compareMode.getName().equals("OFF") && this.patternLength > 2 && this.patternTypes[0] == 2) {
            int n5;
            for (n5 = 1; n5 < this.patternLength && this.patternTypes[n5] == 0; ++n5) {}
            if (n5 == this.patternLength - 1 && this.patternTypes[this.patternLength - 1] == 2) {
                this.shortcutToContains = true;
            }
        }
    }
    
    private boolean isFullMatch() {
        if (this.patternTypes == null) {
            return false;
        }
        final int[] patternTypes = this.patternTypes;
        for (int length = patternTypes.length, i = 0; i < length; ++i) {
            if (patternTypes[i] != 0) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public Expression getNotIfPossible(final SessionLocal sessionLocal) {
        if (this.whenOperand) {
            return null;
        }
        return new CompareLike(this.compareMode, this.defaultEscape, this.left, !this.not, false, this.right, this.escape, this.likeType);
    }
    
    @Override
    public void mapColumns(final ColumnResolver columnResolver, final int n, final int n2) {
        this.left.mapColumns(columnResolver, n, n2);
        this.right.mapColumns(columnResolver, n, n2);
        if (this.escape != null) {
            this.escape.mapColumns(columnResolver, n, n2);
        }
    }
    
    @Override
    public void setEvaluatable(final TableFilter tableFilter, final boolean b) {
        this.left.setEvaluatable(tableFilter, b);
        this.right.setEvaluatable(tableFilter, b);
        if (this.escape != null) {
            this.escape.setEvaluatable(tableFilter, b);
        }
    }
    
    @Override
    public void updateAggregate(final SessionLocal sessionLocal, final int n) {
        this.left.updateAggregate(sessionLocal, n);
        this.right.updateAggregate(sessionLocal, n);
        if (this.escape != null) {
            this.escape.updateAggregate(sessionLocal, n);
        }
    }
    
    @Override
    public boolean isEverything(final ExpressionVisitor expressionVisitor) {
        return this.left.isEverything(expressionVisitor) && this.right.isEverything(expressionVisitor) && (this.escape == null || this.escape.isEverything(expressionVisitor));
    }
    
    @Override
    public int getCost() {
        return this.left.getCost() + this.right.getCost() + 3;
    }
    
    @Override
    public int getSubexpressionCount() {
        return (this.escape == null) ? 2 : 3;
    }
    
    @Override
    public Expression getSubexpression(final int n) {
        switch (n) {
            case 0: {
                return this.left;
            }
            case 1: {
                return this.right;
            }
            case 2: {
                if (this.escape != null) {
                    return this.escape;
                }
                break;
            }
        }
        throw new IndexOutOfBoundsException();
    }
    
    public enum LikeType
    {
        LIKE, 
        ILIKE, 
        REGEXP;
    }
}
