// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.util;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm.CommaSeparatedStringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.internal.AliasConstantsHelper;
import java.util.BitSet;
import java.util.List;
import java.util.ArrayList;
import java.util.StringTokenizer;
import java.util.Arrays;
import java.util.Iterator;

public final class StringHelper
{
    private static final int ALIAS_TRUNCATE_LENGTH = 10;
    public static final String WHITESPACE = " \n\r\f\t";
    public static final String[] EMPTY_STRINGS;
    
    private StringHelper() {
    }
    
    public static int lastIndexOfLetter(final String string) {
        for (int i = 0; i < string.length(); ++i) {
            final char character = string.charAt(i);
            if (!Character.isLetter(character) && '_' != character) {
                return i - 1;
            }
        }
        return string.length() - 1;
    }
    
    public static String join(final String separator, final String[] strings) {
        final int length = strings.length;
        if (length == 0) {
            return "";
        }
        final int firstStringLength = (strings[0] != null) ? strings[0].length() : 4;
        final StringBuilder buf = new StringBuilder(length * firstStringLength).append(strings[0]);
        for (int i = 1; i < length; ++i) {
            buf.append(separator).append(strings[i]);
        }
        return buf.toString();
    }
    
    public static String join(final String separator, final Object[] values) {
        final int length = values.length;
        if (length == 0) {
            return "";
        }
        final int firstStringLength = (values[0] != null) ? values[0].toString().length() : 4;
        final StringBuilder buf = new StringBuilder(length * firstStringLength).append(values[0]);
        for (int i = 1; i < length; ++i) {
            buf.append(separator).append(values[i]);
        }
        return buf.toString();
    }
    
    public static String join(final String separator, final Iterable<?> objects) {
        return join(separator, objects.iterator());
    }
    
    public static String join(final String separator, final Iterator<?> objects) {
        final StringBuilder buf = new StringBuilder();
        if (objects.hasNext()) {
            buf.append(objects.next());
        }
        while (objects.hasNext()) {
            buf.append(separator).append(objects.next());
        }
        return buf.toString();
    }
    
    public static String joinWithQualifierAndSuffix(final String[] values, final String qualifier, final String suffix, final String deliminator) {
        final int length = values.length;
        if (length == 0) {
            return "";
        }
        final StringBuilder buf = new StringBuilder(length * (values[0].length() + suffix.length())).append(qualify(qualifier, values[0])).append(suffix);
        for (int i = 1; i < length; ++i) {
            buf.append(deliminator).append(qualify(qualifier, values[i])).append(suffix);
        }
        return buf.toString();
    }
    
    public static String[] add(final String[] x, final String sep, final String[] y) {
        final String[] result = new String[x.length];
        for (int i = 0; i < x.length; ++i) {
            result[i] = x[i] + sep + y[i];
        }
        return result;
    }
    
    public static String repeat(final String string, final int times) {
        final StringBuilder buf = new StringBuilder(string.length() * times);
        for (int i = 0; i < times; ++i) {
            buf.append(string);
        }
        return buf.toString();
    }
    
    public static String repeat(final String string, final int times, final String deliminator) {
        final StringBuilder buf = new StringBuilder(string.length() * times + deliminator.length() * (times - 1)).append(string);
        for (int i = 1; i < times; ++i) {
            buf.append(deliminator).append(string);
        }
        return buf.toString();
    }
    
    public static String repeat(final char character, final int times) {
        final char[] buffer = new char[times];
        Arrays.fill(buffer, character);
        return new String(buffer);
    }
    
    public static void repeat(final String string, final int times, final String separator, final StringBuilder buffer) {
        buffer.append(string);
        for (int i = 1; i < times; ++i) {
            buffer.append(separator).append(string);
        }
    }
    
    public static String replace(final String template, final String placeholder, final String replacement) {
        return replace(template, placeholder, replacement, false);
    }
    
    public static String[] replace(final String[] templates, final String placeholder, final String replacement) {
        final String[] result = new String[templates.length];
        for (int i = 0; i < templates.length; ++i) {
            result[i] = replace(templates[i], placeholder, replacement);
        }
        return result;
    }
    
    public static String replace(final String template, final String placeholder, final String replacement, final boolean wholeWords) {
        return replace(template, placeholder, replacement, wholeWords, false);
    }
    
    public static String replace(final String template, final String placeholder, final String replacement, final boolean wholeWords, final boolean encloseInParensIfNecessary) {
        if (template == null) {
            return null;
        }
        final int loc = indexOfPlaceHolder(template, placeholder, wholeWords);
        if (loc < 0) {
            return template;
        }
        final String beforePlaceholder = template.substring(0, loc);
        final String afterPlaceholder = template.substring(loc + placeholder.length());
        return replace(beforePlaceholder, afterPlaceholder, placeholder, replacement, wholeWords, encloseInParensIfNecessary);
    }
    
    public static String replace(final String beforePlaceholder, final String afterPlaceholder, final String placeholder, final String replacement, final boolean wholeWords, final boolean encloseInParensIfNecessary) {
        final boolean actuallyReplace = !wholeWords || afterPlaceholder.length() == 0 || !Character.isJavaIdentifierPart(afterPlaceholder.charAt(0));
        final boolean encloseInParens = actuallyReplace && encloseInParensIfNecessary && getLastNonWhitespaceCharacter(beforePlaceholder) != '(' && (getLastNonWhitespaceCharacter(beforePlaceholder) != ',' || getFirstNonWhitespaceCharacter(afterPlaceholder) != ')');
        final StringBuilder buf = new StringBuilder(beforePlaceholder);
        if (encloseInParens) {
            buf.append('(');
        }
        buf.append(actuallyReplace ? replacement : placeholder);
        if (encloseInParens) {
            buf.append(')');
        }
        buf.append(replace(afterPlaceholder, placeholder, replacement, wholeWords, encloseInParensIfNecessary));
        return buf.toString();
    }
    
    private static int indexOfPlaceHolder(final String template, final String placeholder, final boolean wholeWords) {
        if (wholeWords) {
            int placeholderIndex = -1;
            boolean isPartialPlaceholderMatch;
            do {
                placeholderIndex = template.indexOf(placeholder, placeholderIndex + 1);
                isPartialPlaceholderMatch = (placeholderIndex != -1 && template.length() > placeholderIndex + placeholder.length() && Character.isJavaIdentifierPart(template.charAt(placeholderIndex + placeholder.length())));
            } while (placeholderIndex != -1 && isPartialPlaceholderMatch);
            return placeholderIndex;
        }
        return template.indexOf(placeholder);
    }
    
    public static int indexOfIdentifierWord(final String str, final String word) {
        if (str == null || str.length() == 0 || word == null || word.length() == 0) {
            return -1;
        }
        for (int position = str.indexOf(word); position >= 0 && position < str.length(); position = str.indexOf(word, position + 1)) {
            if ((position == 0 || !Character.isJavaIdentifierPart(str.charAt(position - 1))) && (position + word.length() == str.length() || !Character.isJavaIdentifierPart(str.charAt(position + word.length())))) {
                return position;
            }
        }
        return -1;
    }
    
    public static char getLastNonWhitespaceCharacter(final String str) {
        if (str != null && str.length() > 0) {
            for (int i = str.length() - 1; i >= 0; --i) {
                final char ch = str.charAt(i);
                if (!Character.isWhitespace(ch)) {
                    return ch;
                }
            }
        }
        return '\0';
    }
    
    public static char getFirstNonWhitespaceCharacter(final String str) {
        if (str != null && str.length() > 0) {
            for (int i = 0; i < str.length(); ++i) {
                final char ch = str.charAt(i);
                if (!Character.isWhitespace(ch)) {
                    return ch;
                }
            }
        }
        return '\0';
    }
    
    public static String replaceOnce(final String template, final String placeholder, final String replacement) {
        if (template == null) {
            return null;
        }
        final int loc = template.indexOf(placeholder);
        if (loc < 0) {
            return template;
        }
        return template.substring(0, loc) + replacement + template.substring(loc + placeholder.length());
    }
    
    public static String[] split(final String separators, final String list) {
        return split(separators, list, false);
    }
    
    public static String[] split(final String separators, final String list, final boolean include) {
        final StringTokenizer tokens = new StringTokenizer(list, separators, include);
        final String[] result = new String[tokens.countTokens()];
        int i = 0;
        while (tokens.hasMoreTokens()) {
            result[i++] = tokens.nextToken();
        }
        return result;
    }
    
    public static String[] splitTrimmingTokens(final String separators, final String list, final boolean include) {
        final StringTokenizer tokens = new StringTokenizer(list, separators, include);
        final String[] result = new String[tokens.countTokens()];
        int i = 0;
        while (tokens.hasMoreTokens()) {
            result[i++] = tokens.nextToken().trim();
        }
        return result;
    }
    
    public static String[] splitFull(final String separators, final String list) {
        final List<String> parts = new ArrayList<String>();
        int prevIndex;
        int index;
        for (prevIndex = 0; (index = list.indexOf(separators, prevIndex)) != -1; prevIndex = index + separators.length()) {
            parts.add(list.substring(prevIndex, index));
        }
        parts.add(list.substring(prevIndex));
        return parts.toArray(new String[0]);
    }
    
    public static String unqualify(final String qualifiedName) {
        final int loc = qualifiedName.lastIndexOf(46);
        return (loc < 0) ? qualifiedName : qualifiedName.substring(loc + 1);
    }
    
    public static String qualifier(final String qualifiedName) {
        final int loc = qualifiedName.lastIndexOf(46);
        return (loc < 0) ? "" : qualifiedName.substring(0, loc);
    }
    
    public static String collapse(final String name) {
        if (name == null) {
            return null;
        }
        final int breakPoint = name.lastIndexOf(46);
        if (breakPoint < 0) {
            return name;
        }
        return collapseQualifier(name.substring(0, breakPoint), true) + name.substring(breakPoint);
    }
    
    public static String collapseQualifier(final String qualifier, final boolean includeDots) {
        final StringTokenizer tokenizer = new StringTokenizer(qualifier, ".");
        final StringBuilder sb = new StringBuilder();
        sb.append(tokenizer.nextToken().charAt(0));
        while (tokenizer.hasMoreTokens()) {
            if (includeDots) {
                sb.append('.');
            }
            sb.append(tokenizer.nextToken().charAt(0));
        }
        return sb.toString();
    }
    
    public static String partiallyUnqualify(final String name, final String qualifierBase) {
        if (name == null || !name.startsWith(qualifierBase)) {
            return name;
        }
        return name.substring(qualifierBase.length() + 1);
    }
    
    public static String collapseQualifierBase(final String name, final String qualifierBase) {
        if (name == null || !name.startsWith(qualifierBase)) {
            return collapse(name);
        }
        return collapseQualifier(qualifierBase, true) + name.substring(qualifierBase.length());
    }
    
    public static String[] suffix(final String[] columns, final String suffix) {
        if (suffix == null) {
            return columns;
        }
        final String[] qualified = new String[columns.length];
        for (int i = 0; i < columns.length; ++i) {
            qualified[i] = suffix(columns[i], suffix);
        }
        return qualified;
    }
    
    private static String suffix(final String name, final String suffix) {
        return (suffix == null) ? name : (name + suffix);
    }
    
    public static String root(final String qualifiedName) {
        final int loc = qualifiedName.indexOf(46);
        return (loc < 0) ? qualifiedName : qualifiedName.substring(0, loc);
    }
    
    public static String unroot(final String qualifiedName) {
        final int loc = qualifiedName.indexOf(46);
        return (loc < 0) ? qualifiedName : qualifiedName.substring(loc + 1);
    }
    
    public static String toString(final Object[] array) {
        final int len = array.length;
        if (len == 0) {
            return "";
        }
        final StringBuilder buf = new StringBuilder(len * 12);
        for (int i = 0; i < len - 1; ++i) {
            buf.append(array[i]).append(", ");
        }
        return buf.append(array[len - 1]).toString();
    }
    
    public static String[] multiply(final String string, final Iterator<String> placeholders, final Iterator<String[]> replacements) {
        String[] result = { string };
        while (placeholders.hasNext()) {
            result = multiply(result, placeholders.next(), replacements.next());
        }
        return result;
    }
    
    private static String[] multiply(final String[] strings, final String placeholder, final String[] replacements) {
        final String[] results = new String[replacements.length * strings.length];
        int n = 0;
        for (final String replacement : replacements) {
            for (final String string : strings) {
                results[n++] = replaceOnce(string, placeholder, replacement);
            }
        }
        return results;
    }
    
    public static int count(final String text, final String match) {
        int count = 0;
        for (int index = text.indexOf(match); index > -1; index = text.indexOf(match, index + 1)) {
            ++count;
        }
        return count;
    }
    
    public static int count(String text, final char match) {
        if (text == null) {
            return 0;
        }
        text = text.trim();
        if (text.isEmpty()) {
            return 0;
        }
        int count = 0;
        for (int i = 0, max = text.length(); i < max; ++i) {
            final char check = text.charAt(i);
            if (check == match) {
                ++count;
            }
        }
        return count;
    }
    
    public static int countUnquoted(final String string, final char character) {
        if ('\'' == character) {
            throw new IllegalArgumentException("Unquoted count of quotes is invalid");
        }
        if (string == null) {
            return 0;
        }
        int count = 0;
        final int stringLength = string.length();
        boolean inQuote = false;
        for (int indx = 0; indx < stringLength; ++indx) {
            final char c = string.charAt(indx);
            if (inQuote) {
                if ('\'' == c) {
                    inQuote = false;
                }
            }
            else if ('\'' == c) {
                inQuote = true;
            }
            else if (c == character) {
                ++count;
            }
        }
        return count;
    }
    
    public static boolean isNotEmpty(final String string) {
        return string != null && !string.isEmpty();
    }
    
    public static boolean isEmpty(final String string) {
        return string == null || string.isEmpty();
    }
    
    public static boolean isBlank(final String string) {
        return string == null || string.isBlank();
    }
    
    public static String qualify(final String prefix, final String name) {
        if (name == null || prefix == null) {
            throw new NullPointerException("prefix or name were null attempting to build qualified name");
        }
        return prefix + "." + name;
    }
    
    public static String qualifyConditionally(final String prefix, final String name) {
        if (name == null) {
            throw new NullPointerException("name was null attempting to build qualified name");
        }
        return isEmpty(prefix) ? name : (prefix + "." + name);
    }
    
    public static String qualifyConditionallyIfNot(final String prefix, final String name) {
        if (name == null) {
            throw new NullPointerException("name was null attempting to build qualified name");
        }
        if (name.indexOf(46) > 0 || isEmpty(prefix)) {
            return name;
        }
        return prefix + "." + name;
    }
    
    public static String[] qualify(final String prefix, final String[] names) {
        if (prefix == null) {
            return names;
        }
        final int len = names.length;
        final String[] qualified = new String[len];
        for (int i = 0; i < len; ++i) {
            qualified[i] = qualify(prefix, names[i]);
        }
        return qualified;
    }
    
    public static int firstIndexOfChar(final String sqlString, final BitSet keys, final int startindex) {
        for (int i = startindex, size = sqlString.length(); i < size; ++i) {
            if (keys.get(sqlString.charAt(i))) {
                return i;
            }
        }
        return -1;
    }
    
    public static int firstIndexOfChar(final String sqlString, final String string, final int startindex) {
        final BitSet keys = new BitSet();
        for (int i = 0, size = string.length(); i < size; ++i) {
            keys.set(string.charAt(i));
        }
        return firstIndexOfChar(sqlString, keys, startindex);
    }
    
    public static String truncate(final String string, final int length) {
        if (string.length() <= length) {
            return string;
        }
        return string.substring(0, length);
    }
    
    public static String generateAlias(final String description) {
        return generateAliasRoot(description);
    }
    
    public static String generateAlias(final String description, final int unique) {
        return generateAliasRoot(description) + AliasConstantsHelper.get(unique);
    }
    
    private static String generateAliasRoot(final String description) {
        String result = truncate(unqualifyEntityName(description), 10).toLowerCase(Locale.ROOT).replace('/', '_').replace('$', '_');
        result = cleanAlias(result);
        if (Character.isDigit(result.charAt(result.length() - 1))) {
            return result;
        }
        return result;
    }
    
    private static String cleanAlias(final String alias) {
        final char[] chars = alias.toCharArray();
        if (!Character.isLetter(chars[0])) {
            for (int i = 1; i < chars.length; ++i) {
                if (Character.isLetter(chars[i])) {
                    return alias.substring(i);
                }
            }
        }
        return alias;
    }
    
    public static String unqualifyEntityName(final String entityName) {
        String result = unqualify(entityName);
        final int slashPos = result.indexOf(47);
        if (slashPos > 0) {
            result = result.substring(0, slashPos - 1);
        }
        return result;
    }
    
    public static String moveAndToBeginning(String filter) {
        if (!isBlank(filter)) {
            filter += " and ";
            if (filter.startsWith(" and ")) {
                filter = filter.substring(4);
            }
        }
        return filter;
    }
    
    public static boolean isQuoted(final String name) {
        if (name == null || name.isEmpty()) {
            return false;
        }
        final char first = name.charAt(0);
        final char last = name.charAt(name.length() - 1);
        return first == last && (first == '`' || first == '\"');
    }
    
    public static String unquote(final String name) {
        return isQuoted(name) ? name.substring(1, name.length() - 1) : name;
    }
    
    public static boolean isQuoted(final String name, final Dialect dialect) {
        if (name == null || name.isEmpty()) {
            return false;
        }
        final char first = name.charAt(0);
        final char last = name.charAt(name.length() - 1);
        return (first == last && (first == '`' || first == '\"')) || (first == dialect.openQuote() && last == dialect.closeQuote());
    }
    
    public static String unquote(final String name, final Dialect dialect) {
        return isQuoted(name, dialect) ? name.substring(1, name.length() - 1) : name;
    }
    
    public static String[] unquote(final String[] names, final Dialect dialect) {
        if (names == null) {
            return null;
        }
        int failedIndex = -1;
        final int length = names.length;
        for (int i = 0; i < length; ++i) {
            if (isQuoted(names[i], dialect)) {
                failedIndex = i;
                break;
            }
        }
        if (failedIndex == -1) {
            return names;
        }
        final String[] unquoted = new String[length];
        System.arraycopy(names, 0, unquoted, 0, failedIndex);
        for (int j = failedIndex; j < length; ++j) {
            unquoted[j] = unquote(names[j], dialect);
        }
        return unquoted;
    }
    
    public static String nullIfEmpty(final String value) {
        return isEmpty(value) ? null : value;
    }
    
    public static String subStringNullIfEmpty(final String value, final Character startChar) {
        if (isEmpty(value)) {
            return null;
        }
        final int index = value.indexOf(startChar);
        if (index != -1) {
            return value.substring(index + 1);
        }
        return value;
    }
    
    public static List<String> parseCommaSeparatedString(final String incomingString) {
        return CommaSeparatedStringHelper.parseCommaSeparatedString(incomingString);
    }
    
    public static <T> String join(final Collection<T> values, final Renderer<T> renderer) {
        final StringBuilder buffer = new StringBuilder();
        for (final T value : values) {
            buffer.append(String.join(", ", renderer.render(value)));
        }
        return buffer.toString();
    }
    
    public static String coalesce(final String fallbackValue, final String... values) {
        for (int i = 0; i < values.length; ++i) {
            if (isNotEmpty(values[i])) {
                return values[i];
            }
        }
        return fallbackValue;
    }
    
    public static String coalesce(final String fallbackValue, final String value) {
        if (isNotEmpty(value)) {
            return value;
        }
        return fallbackValue;
    }
    
    public static String getNonEmptyOrConjunctionIfBothNonEmpty(final String firstExpression, final String secondExpression) {
        final boolean isFirstExpressionNonEmpty = isNotEmpty(firstExpression);
        final boolean isSecondExpressionNonEmpty = isNotEmpty(secondExpression);
        if (isFirstExpressionNonEmpty && isSecondExpressionNonEmpty) {
            return "( " + firstExpression + " ) and ( " + secondExpression + " )";
        }
        if (isFirstExpressionNonEmpty) {
            return firstExpression;
        }
        if (isSecondExpressionNonEmpty) {
            return secondExpression;
        }
        return null;
    }
    
    public static String safeInterning(final String string) {
        if (string == null) {
            return null;
        }
        return string.intern();
    }
    
    static {
        EMPTY_STRINGS = ArrayHelper.EMPTY_STRING_ARRAY;
    }
    
    public interface Renderer<T>
    {
        String render(final T p0);
    }
}
