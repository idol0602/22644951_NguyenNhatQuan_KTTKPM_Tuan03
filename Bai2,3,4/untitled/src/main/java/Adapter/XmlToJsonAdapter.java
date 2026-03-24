package Adapter;

import java.util.Map;
import java.util.LinkedHashMap;
public class XmlToJsonAdapter implements JsonService {
    private final XmlService xmlService;

    public XmlToJsonAdapter(XmlService xmlService) {
        this.xmlService = xmlService;
    }

    @Override
    public String sendJson(String json) {
        String xmlRequest = jsonToXml(json);
        String xmlResponse = xmlService.sendXml(xmlRequest);
        String jsonResponse = xmlToJson(xmlResponse);
        return jsonResponse;
    }

    private static String jsonToXml(String json) {
        Map<String, String> map = parseSimpleJson(json);
        StringBuilder sb = new StringBuilder();
        sb.append("<request>");
        for (Map.Entry<String, String> e : map.entrySet()) {
            sb.append("<").append(e.getKey()).append(">")
              .append(escapeXml(e.getValue()))
              .append("</").append(e.getKey()).append(">");
        }
        sb.append("</request>");
        return sb.toString();
    }

    private static String xmlToJson(String xml) {
        StringBuilder sb = new StringBuilder();
        sb.append("{\"xmlResponse\":\"");
        sb.append(escapeJson(xml));
        sb.append("\"}");
        return sb.toString();
    }

    private static Map<String, String> parseSimpleJson(String json) {
        Map<String, String> map = new LinkedHashMap<>();
        if (json == null) return map;
        String s = json.trim();
        if (s.startsWith("{")) s = s.substring(1);
        if (s.endsWith("}")) s = s.substring(0, s.length()-1);
        String[] parts = s.split(",");
        for (String p : parts) {
            String[] kv = p.split(":", 2);
            if (kv.length != 2) continue;
            String k = kv[0].trim();
            String v = kv[1].trim();
            k = stripQuotes(k);
            v = stripQuotes(v);
            map.put(k, v);
        }
        return map;
    }

    private static String stripQuotes(String s) {
        s = s.trim();
        if ((s.startsWith("\"") && s.endsWith("\"")) || (s.startsWith("'") && s.endsWith("'"))) {
            return s.substring(1, s.length()-1);
        }
        return s;
    }

    private static String escapeXml(String s) {
        if (s == null) return "";
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;").replace("'", "&apos;");
    }

    private static String escapeJson(String s) {
        if (s == null) return "";
        return s.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n");
    }
}

