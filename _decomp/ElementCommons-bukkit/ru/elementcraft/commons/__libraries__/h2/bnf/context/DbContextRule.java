// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.bnf.context;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.bnf.RuleList;
import ru.elementcraft.commons.__libraries__.h2.bnf.RuleElement;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.h2.bnf.Bnf;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.util.ParserUtil;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.bnf.Sentence;
import ru.elementcraft.commons.__libraries__.h2.bnf.BnfVisitor;
import ru.elementcraft.commons.__libraries__.h2.bnf.RuleHead;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.h2.bnf.Rule;

public class DbContextRule implements Rule
{
    public static final int COLUMN = 0;
    public static final int TABLE = 1;
    public static final int TABLE_ALIAS = 2;
    public static final int NEW_TABLE_ALIAS = 3;
    public static final int COLUMN_ALIAS = 4;
    public static final int SCHEMA = 5;
    public static final int PROCEDURE = 6;
    private final DbContents contents;
    private final int type;
    private String columnType;
    
    public DbContextRule(final DbContents contents, final int type) {
        this.contents = contents;
        this.type = type;
    }
    
    public void setColumnType(final String columnType) {
        this.columnType = columnType;
    }
    
    @Override
    public void setLinks(final HashMap<String, RuleHead> hashMap) {
    }
    
    @Override
    public void accept(final BnfVisitor bnfVisitor) {
    }
    
    @Override
    public boolean autoComplete(final Sentence sentence) {
        String query;
        final String anObject = query = sentence.getQuery();
        final String queryUpper = sentence.getQueryUpper();
        switch (this.type) {
            case 5: {
                final DbSchema[] schemas = this.contents.getSchemas();
                String s = null;
                DbSchema lastMatchedSchema = null;
                for (final DbSchema dbSchema : schemas) {
                    final String upperEnglish = StringUtils.toUpperEnglish(dbSchema.name);
                    if (queryUpper.startsWith(upperEnglish)) {
                        if (s == null || upperEnglish.length() > s.length()) {
                            s = upperEnglish;
                            lastMatchedSchema = dbSchema;
                        }
                    }
                    else if ((query.length() == 0 || upperEnglish.startsWith(queryUpper)) && query.length() < upperEnglish.length()) {
                        sentence.add(upperEnglish, upperEnglish.substring(query.length()), this.type);
                        sentence.add(dbSchema.quotedName + ".", dbSchema.quotedName.substring(query.length()) + ".", 0);
                    }
                }
                if (s != null) {
                    sentence.setLastMatchedSchema(lastMatchedSchema);
                    query = query.substring(s.length());
                    break;
                }
                break;
            }
            case 1: {
                DbSchema dbSchema2 = sentence.getLastMatchedSchema();
                if (dbSchema2 == null) {
                    dbSchema2 = this.contents.getDefaultSchema();
                }
                final DbTableOrView[] tables = dbSchema2.getTables();
                String s2 = null;
                DbTableOrView lastMatchedTable = null;
                for (final DbTableOrView dbTableOrView : tables) {
                    String prefix = queryUpper;
                    String prefix2 = StringUtils.toUpperEnglish(dbTableOrView.getName());
                    if (dbTableOrView.getQuotedName().length() > prefix2.length()) {
                        prefix2 = dbTableOrView.getQuotedName();
                        prefix = anObject;
                    }
                    if (prefix.startsWith(prefix2)) {
                        if (s2 == null || prefix2.length() > s2.length()) {
                            s2 = prefix2;
                            lastMatchedTable = dbTableOrView;
                        }
                    }
                    else if ((query.length() == 0 || prefix2.startsWith(prefix)) && query.length() < prefix2.length()) {
                        sentence.add(dbTableOrView.getQuotedName(), dbTableOrView.getQuotedName().substring(query.length()), 0);
                    }
                }
                if (s2 != null) {
                    sentence.setLastMatchedTable(lastMatchedTable);
                    sentence.addTable(lastMatchedTable);
                    query = query.substring(s2.length());
                    break;
                }
                break;
            }
            case 3: {
                query = autoCompleteTableAlias(sentence, true);
                break;
            }
            case 2: {
                query = autoCompleteTableAlias(sentence, false);
                break;
            }
            case 4: {
                int k = 0;
                if (anObject.indexOf(32) < 0) {
                    break;
                }
                while (k < queryUpper.length()) {
                    final char char1 = queryUpper.charAt(k);
                    if (char1 != '_' && !Character.isLetterOrDigit(char1)) {
                        break;
                    }
                    ++k;
                }
                if (k == 0) {
                    break;
                }
                final String substring = queryUpper.substring(0, k);
                if (ParserUtil.isKeyword(substring, false)) {
                    break;
                }
                query = query.substring(substring.length());
                break;
            }
            case 0: {
                final HashSet<DbTableOrView> tables2 = sentence.getTables();
                String s3 = null;
                final DbTableOrView lastMatchedTable2 = sentence.getLastMatchedTable();
                if (lastMatchedTable2 != null && lastMatchedTable2.getColumns() != null) {
                    for (final DbColumn dbColumn : lastMatchedTable2.getColumns()) {
                        String prefix3 = queryUpper;
                        String prefix4 = StringUtils.toUpperEnglish(dbColumn.getName());
                        if (dbColumn.getQuotedName().length() > prefix4.length()) {
                            prefix4 = dbColumn.getQuotedName();
                            prefix3 = anObject;
                        }
                        if (prefix3.startsWith(prefix4) && this.testColumnType(dbColumn)) {
                            final String substring2 = query.substring(prefix4.length());
                            if (s3 == null || substring2.length() < s3.length()) {
                                s3 = substring2;
                            }
                            else if ((query.length() == 0 || prefix4.startsWith(prefix3)) && query.length() < prefix4.length()) {
                                sentence.add(dbColumn.getName(), dbColumn.getName().substring(query.length()), 0);
                            }
                        }
                    }
                }
                final DbSchema[] schemas2 = this.contents.getSchemas();
                for (int length4 = schemas2.length, n = 0; n < length4; ++n) {
                    for (final DbTableOrView o : schemas2[n].getTables()) {
                        if (o == lastMatchedTable2 || tables2 == null || tables2.contains(o)) {
                            if (o != null) {
                                if (o.getColumns() != null) {
                                    for (final DbColumn dbColumn2 : o.getColumns()) {
                                        final String upperEnglish2 = StringUtils.toUpperEnglish(dbColumn2.getName());
                                        if (this.testColumnType(dbColumn2)) {
                                            if (queryUpper.startsWith(upperEnglish2)) {
                                                final String substring3 = query.substring(upperEnglish2.length());
                                                if (s3 == null || substring3.length() < s3.length()) {
                                                    s3 = substring3;
                                                }
                                            }
                                            else if ((query.length() == 0 || upperEnglish2.startsWith(queryUpper)) && query.length() < upperEnglish2.length()) {
                                                sentence.add(dbColumn2.getName(), dbColumn2.getName().substring(query.length()), 0);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (s3 != null) {
                    query = s3;
                    break;
                }
                break;
            }
            case 6: {
                this.autoCompleteProcedure(sentence);
                break;
            }
            default: {
                throw DbException.getInternalError("type=" + this.type);
            }
        }
        if (!query.equals(anObject)) {
            while (Bnf.startWithSpace(query)) {
                query = query.substring(1);
            }
            sentence.setQuery(query);
            return true;
        }
        return false;
    }
    
    private boolean testColumnType(final DbColumn dbColumn) {
        if (this.columnType == null) {
            return true;
        }
        final String dataType = dbColumn.getDataType();
        if (this.columnType.contains("CHAR") || this.columnType.contains("CLOB")) {
            return dataType.contains("CHAR") || dataType.contains("CLOB");
        }
        if (this.columnType.contains("BINARY") || this.columnType.contains("BLOB")) {
            return dataType.contains("BINARY") || dataType.contains("BLOB");
        }
        return dataType.contains(this.columnType);
    }
    
    private void autoCompleteProcedure(final Sentence sentence) {
        DbSchema dbSchema = sentence.getLastMatchedSchema();
        if (dbSchema == null) {
            dbSchema = this.contents.getDefaultSchema();
        }
        String prefix;
        final String s = prefix = sentence.getQueryUpper();
        final int index = s.indexOf(40);
        if (index != -1) {
            prefix = StringUtils.trimSubstring(s, 0, index);
        }
        final RuleElement ruleElement = new RuleElement("(", "Function");
        final RuleElement ruleElement2 = new RuleElement(")", "Function");
        final RuleElement ruleElement3 = new RuleElement(",", "Function");
        for (final DbProcedure dbProcedure : dbSchema.getProcedures()) {
            final String name = dbProcedure.getName();
            if (name.startsWith(prefix)) {
                RuleList list = new RuleList(new RuleElement(name, "Function"), ruleElement, false);
                if (s.contains("(")) {
                    for (final DbColumn dbColumn : dbProcedure.getParameters()) {
                        if (dbColumn.getPosition() > 1) {
                            list = new RuleList(list, ruleElement3, false);
                        }
                        final DbContextRule dbContextRule = new DbContextRule(this.contents, 0);
                        String columnType = dbColumn.getDataType();
                        if (columnType.contains("(")) {
                            columnType = columnType.substring(0, columnType.indexOf(40));
                        }
                        dbContextRule.setColumnType(columnType);
                        list = new RuleList(list, dbContextRule, false);
                    }
                    list = new RuleList(list, ruleElement2, false);
                }
                list.autoComplete(sentence);
            }
        }
    }
    
    private static String autoCompleteTableAlias(final Sentence sentence, final boolean b) {
        final String query = sentence.getQuery();
        String queryUpper;
        int i;
        char char1;
        for (queryUpper = sentence.getQueryUpper(), i = 0; i < queryUpper.length(); ++i) {
            char1 = queryUpper.charAt(i);
            if (char1 != '_' && !Character.isLetterOrDigit(char1)) {
                break;
            }
        }
        if (i == 0) {
            return query;
        }
        final String substring = queryUpper.substring(0, i);
        if ("SET".equals(substring) || ParserUtil.isKeyword(substring, false)) {
            return query;
        }
        if (b) {
            sentence.addAlias(substring, sentence.getLastTable());
        }
        final HashMap<String, DbTableOrView> aliases = sentence.getAliases();
        if ((aliases == null || !aliases.containsKey(substring)) && sentence.getLastTable() != null) {
            final HashSet<DbTableOrView> tables = sentence.getTables();
            if (tables != null) {
                String s = null;
                for (final DbTableOrView lastMatchedTable : tables) {
                    final String upperEnglish = StringUtils.toUpperEnglish(lastMatchedTable.getName());
                    if (substring.startsWith(upperEnglish) && (s == null || upperEnglish.length() > s.length())) {
                        sentence.setLastMatchedTable(lastMatchedTable);
                        s = upperEnglish;
                    }
                    else {
                        if (query.length() != 0 && !upperEnglish.startsWith(substring)) {
                            continue;
                        }
                        sentence.add(upperEnglish + ".", upperEnglish.substring(query.length()) + ".", 0);
                    }
                }
                if (s != null) {
                    final String substring2 = query.substring(s.length());
                    if (substring2.length() == 0) {
                        sentence.add(substring + ".", ".", 0);
                    }
                    return substring2;
                }
            }
            return query;
        }
        if (b && query.length() == substring.length()) {
            return query;
        }
        final String substring3 = query.substring(substring.length());
        if (substring3.length() == 0) {
            sentence.add(substring + ".", ".", 0);
        }
        return substring3;
    }
}
