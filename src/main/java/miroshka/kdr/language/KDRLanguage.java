package miroshka.kdr.language;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.allaymc.api.message.LangCode;
import org.allaymc.api.utils.Utils;
import org.allaymc.api.utils.tuple.Pair;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

import static java.lang.Math.min;

public class KDRLanguage {
    private static final KDRLanguage INSTANCE = new KDRLanguage();

    public static final String DISORDERED_PARAM_S = "%s";
    public static final String DISORDERED_PARAM_D = "%d";

    private final Map<LangCode, Map<String, String>> langMap = new EnumMap<>(LangCode.class);
    private LangCode defaultLangCode = LangCode.en_US;

    private KDRLanguage() {}

    public static KDRLanguage getInstance() {
        return INSTANCE;
    }

    public void load() {
        Gson gson = new Gson();
        for (LangCode lang : LangCode.values()) {
            String path = "/lang/" + lang.name() + ".json";
            try (InputStream in = getClass().getResourceAsStream(path)) {
                if (in != null) {
                    Map<String, String> map = gson.fromJson(new InputStreamReader(in, StandardCharsets.UTF_8), new TypeToken<Map<String, String>>(){}.getType());
                    langMap.computeIfAbsent(lang, k -> new HashMap<>()).putAll(map);
                }
            } catch (Exception e) {
                // Ignore
            }
        }
    }

    public String tr(LangCode langCode, String key, Object... args) {
        String translation = getTranslation(langCode, key);
        if (translation == null) {
            return key;
        }

        String[] strArgs = Utils.objectArrayToStringArray(args);

        Pair<String, Integer> result = replaceUnorderedParams(translation, strArgs);
        translation = replaceOrderedParams(result.left(), result.right(), strArgs);

        return translation;
    }

    public String tr(String key, Object... args) {
        return tr(defaultLangCode, key, args);
    }

    private String getTranslation(LangCode langCode, String key) {
        Map<String, String> map = langMap.get(langCode);
        if (map != null && map.containsKey(key)) {
            return map.get(key);
        }
        map = langMap.get(defaultLangCode);
        if (map != null && map.containsKey(key)) {
            return map.get(key);
        }
        return null;
    }

    private Pair<String, Integer> replaceUnorderedParams(String text, String[] args) {
        int argIndex = 0;
        int paramIndex;
        while ((paramIndex = findUnorderedParamIndex(text)) != -1 && argIndex < args.length) {
            text = new StringBuilder(text).replace(paramIndex, paramIndex + 2, args[argIndex++]).toString();
        }

        for (int order = 1; order <= args.length - argIndex + 1; order++) {
            text = text.replaceAll("%" + order + "\\$s", "%" + order);
            text = text.replaceAll("%" + order + "\\$d", "%" + order);
        }
        return new Pair<>(text, argIndex);
    }

    private String replaceOrderedParams(String text, int startArgIndex, String[] args) {
        int order = 1;
        for (int i = startArgIndex; i < args.length; i++, order++) {
            int paramIndex;
            while ((paramIndex = findOrderedParamIndex(text, order)) != -1) {
                text = new StringBuilder(text).replace(paramIndex, paramIndex + 2, args[i]).toString();
            }
        }
        return text;
    }

    protected int findUnorderedParamIndex(String str) {
        var indexS = str.indexOf(DISORDERED_PARAM_S);
        var indexD = str.indexOf(DISORDERED_PARAM_D);
        if (indexS == -1) {
            return indexD;
        } else if (indexD == -1) {
            return indexS;
        } else {
            return min(indexS, indexD);
        }
    }

    protected int findOrderedParamIndex(String str, int order) {
        return str.indexOf("%" + order);
    }
}
