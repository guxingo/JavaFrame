package com.guxing.utils;

import java.util.Collection;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Pattern;

/**
 * 字符串工具类
 *
 * @author guxing
 * @date 2025-12-01
 */
public class StringUtils {

    /**
     * 空字符串
     */
    public static final String EMPTY = "";

    /**
     * 空格字符串
     */
    public static final String SPACE = " ";

    /**
     * 逗号分隔符
     */
    public static final String COMMA = ",";

    /**
     * 下划线分隔符
     */
    public static final String UNDERLINE = "_";

    /**
     * 点分隔符
     */
    public static final String DOT = ".";

    /**
     * 冒号分隔符
     */
    public static final String COLON = ":";

    /**
     * 分号分隔符
     */
    public static final String SEMICOLON = ";";

    /**
     * 斜杠分隔符
     */
    public static final String SLASH = "/";

    /**
     * 反斜杠分隔符
     */
    public static final String BACKSLASH = "\\";

    /**
     * 中划线分隔符
     */
    public static final String DASH = "-";

    /**
     * 左括号
     */
    public static final String LEFT_BRACKET = "(";

    /**
     * 右括号
     */
    public static final String RIGHT_BRACKET = ")";

    /**
     * 左大括号
     */
    public static final String LEFT_BRACE = "{";

    /**
     * 右大括号
     */
    public static final String RIGHT_BRACE = "}";

    /**
     * 左方括号
     */
    public static final String LEFT_SQUARE_BRACKET = "[";

    /**
     * 右方括号
     */
    public static final String RIGHT_SQUARE_BRACKET = "]";

    /**
     * 判断字符串是否为null或空字符串
     *
     * @param str 字符串
     * @return 是否为null或空字符串
     */
    public static boolean isEmpty(String str) {
        return str == null || str.length() == 0;
    }

    /**
     * 判断字符串是否不为null且不为空字符串
     *
     * @param str 字符串
     * @return 是否不为null且不为空字符串
     */
    public static boolean isNotEmpty(String str) {
        return !isEmpty(str);
    }

    /**
     * 判断字符串是否为null或空字符串或只包含空格
     *
     * @param str 字符串
     * @return 是否为null或空字符串或只包含空格
     */
    public static boolean isBlank(String str) {
        if (str == null || str.length() == 0) {
            return true;
        }
        for (int i = 0; i < str.length(); i++) {
            if (!Character.isWhitespace(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    /**
     * 判断字符串是否不为null且不为空字符串且不只是包含空格
     *
     * @param str 字符串
     * @return 是否不为null且不为空字符串且不只是包含空格
     */
    public static boolean isNotBlank(String str) {
        return !isBlank(str);
    }

    /**
     * 去除字符串两端的空格
     *
     * @param str 字符串
     * @return 去除两端空格后的字符串
     */
    public static String trim(String str) {
        return str == null ? null : str.trim();
    }

    /**
     * 去除字符串两端的空格，如果结果为空字符串则返回null
     *
     * @param str 字符串
     * @return 去除两端空格后的字符串，如果结果为空字符串则返回null
     */
    public static String trimToNull(String str) {
        String trimmed = trim(str);
        return isEmpty(trimmed) ? null : trimmed;
    }

    /**
     * 去除字符串两端的空格，如果结果为null则返回空字符串
     *
     * @param str 字符串
     * @return 去除两端空格后的字符串，如果结果为null则返回空字符串
     */
    public static String trimToEmpty(String str) {
        return str == null ? EMPTY : str.trim();
    }

    /**
     * 截取字符串，超出部分用指定字符替换
     *
     * @param str        字符串
     * @param maxLength  最大长度
     * @param suffix     后缀
     * @return 截取后的字符串
     */
    public static String truncate(String str, int maxLength, String suffix) {
        if (str == null || str.length() <= maxLength) {
            return str;
        }
        if (suffix == null) {
            suffix = EMPTY;
        }
        return str.substring(0, maxLength - suffix.length()) + suffix;
    }

    /**
     * 截取字符串，超出部分用"..."替换
     *
     * @param str       字符串
     * @param maxLength 最大长度
     * @return 截取后的字符串
     */
    public static String truncate(String str, int maxLength) {
        return truncate(str, maxLength, "...");
    }

    /**
     * 将字符串的首字母转换为大写
     *
     * @param str 字符串
     * @return 首字母大写的字符串
     */
    public static String capitalize(String str) {
        if (str == null || str.length() == 0) {
            return str;
        }
        return Character.toUpperCase(str.charAt(0)) + str.substring(1);
    }

    /**
     * 将字符串的首字母转换为小写
     *
     * @param str 字符串
     * @return 首字母小写的字符串
     */
    public static String uncapitalize(String str) {
        if (str == null || str.length() == 0) {
            return str;
        }
        return Character.toLowerCase(str.charAt(0)) + str.substring(1);
    }

    /**
     * 将下划线分隔的字符串转换为驼峰命名
     *
     * @param str 下划线分隔的字符串
     * @return 驼峰命名的字符串
     */
    public static String underlineToCamel(String str) {
        if (str == null || str.length() == 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        boolean nextUpperCase = false;
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (c == '_') {
                nextUpperCase = true;
            } else {
                if (nextUpperCase) {
                    sb.append(Character.toUpperCase(c));
                    nextUpperCase = false;
                } else {
                    sb.append(c);
                }
            }
        }
        return sb.toString();
    }

    /**
     * 将驼峰命名的字符串转换为下划线分隔的字符串
     *
     * @param str 驼峰命名的字符串
     * @return 下划线分隔的字符串
     */
    public static String camelToUnderline(String str) {
        if (str == null || str.length() == 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (Character.isUpperCase(c)) {
                if (i > 0) {
                    sb.append('_');
                }
                sb.append(Character.toLowerCase(c));
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    /**
     * 判断对象是否为null
     *
     * @param obj 对象
     * @return 是否为null
     */
    public static boolean isNull(Object obj) {
        return obj == null;
    }

    /**
     * 判断对象是否不为null
     *
     * @param obj 对象
     * @return 是否不为null
     */
    public static boolean isNotNull(Object obj) {
        return !isNull(obj);
    }

    /**
     * 判断集合是否为null或空
     *
     * @param collection 集合
     * @return 是否为null或空
     */
    public static boolean isEmpty(Collection<?> collection) {
        return collection == null || collection.isEmpty();
    }

    /**
     * 判断集合是否不为null且不为空
     *
     * @param collection 集合
     * @return 是否不为null且不为空
     */
    public static boolean isNotEmpty(Collection<?> collection) {
        return !isEmpty(collection);
    }

    /**
     * 判断Map是否为null或空
     *
     * @param map Map
     * @return 是否为null或空
     */
    public static boolean isEmpty(Map<?, ?> map) {
        return map == null || map.isEmpty();
    }

    /**
     * 判断Map是否不为null且不为空
     *
     * @param map Map
     * @return 是否不为null且不为空
     */
    public static boolean isNotEmpty(Map<?, ?> map) {
        return !isEmpty(map);
    }

    /**
     * 判断数组是否为null或空
     *
     * @param array 数组
     * @return 是否为null或空
     */
    public static boolean isEmpty(Object[] array) {
        return array == null || array.length == 0;
    }

    /**
     * 判断数组是否不为null且不为空
     *
     * @param array 数组
     * @return 是否不为null且不为空
     */
    public static boolean isNotEmpty(Object[] array) {
        return !isEmpty(array);
    }

    /**
     * 判断字符串是否匹配正则表达式
     *
     * @param str   字符串
     * @param regex 正则表达式
     * @return 是否匹配
     */
    public static boolean matches(String str, String regex) {
        if (str == null || regex == null) {
            return false;
        }
        return Pattern.matches(regex, str);
    }

    /**
     * 判断字符串是否为数字
     *
     * @param str 字符串
     * @return 是否为数字
     */
    public static boolean isNumeric(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            if (!Character.isDigit(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    /**
     * 判断字符串是否为字母
     *
     * @param str 字符串
     * @return 是否为字母
     */
    public static boolean isAlpha(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            if (!Character.isLetter(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    /**
     * 判断字符串是否为字母或数字
     *
     * @param str 字符串
     * @return 是否为字母或数字
     */
    public static boolean isAlphaNumeric(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            if (!Character.isLetterOrDigit(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}
