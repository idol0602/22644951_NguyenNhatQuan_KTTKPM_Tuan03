package Adapter;

import java.util.Map;
import java.util.LinkedHashMap;
public class JsonToXmlAdapter implements XmlService {
    private final JsonService jsonService;

    public JsonToXmlAdapter(JsonService jsonService) {
        this.jsonService = jsonService;
    }

    @Override
    public String sendXml(String xml) {
        String jsonRequest = xmlToJsonRequest(xml);
        String jsonResponse = jsonService.sendJson(jsonRequest);
        String xmlResponse = jsonToXmlResponse(jsonResponse);
        return xmlResponse;
    }

    private static String xmlToJsonRequest(String xml) {
        Map<String, String> map = parseSimpleXml(xml);
        StringBuilder sb = new StringBuilder();
        sb.append('{');
        boolean first = true;
        for (Map.Entry<String, String> e : map.entrySet()) {
            if (!first) sb.append(',');
            first = false;
            sb.append('"').append(escapeJson(e.getKey())).append('"')
              .append(':')
              .append('"').append(escapeJson(e.getValue())).append('"');
        }
        sb.append('}');
        return sb.toString();
    }

    private static String jsonToXmlResponse(String json) {
        StringBuilder sb = new StringBuilder();
        sb.append("<response-json>");
        sb.append("<![CDATA[");
        sb.append(json);
        sb.append("]]>");
        sb.append("</response-json>");
        return sb.toString();
    }

    private static Map<String,String> parseSimpleXml(String xml) {
        Map<String, String> map = new LinkedHashMap<>();
        if (xml == null) return map;
        String s = xml.trim();
        int idx = s.indexOf('>');
        if (idx == -1) return map;
        String inner = s;
        int firstClose = s.indexOf('>');
        int lastOpen = s.lastIndexOf('<');
        if (firstClose != -1 && lastOpen != -1 && lastOpen > firstClose) {
            inner = s.substring(firstClose+1, lastOpen);
        }
        int pos = 0;
        while (pos < inner.length()) {
            int startTagOpen = inner.indexOf('<', pos);
            if (startTagOpen == -1) break;
            int startTagClose = inner.indexOf('>', startTagOpen);
            if (startTagClose == -1) break;
            String tag = inner.substring(startTagOpen+1, startTagClose);
            int endTagStart = inner.indexOf("</" + tag + ">", startTagClose);
            if (endTagStart == -1) break;
            String value = inner.substring(startTagClose+1, endTagStart);
            // strip CDATA if present
            if (value.startsWith("<![CDATA[")) {
                int cEnd = value.indexOf("]]>", 9);
                if (cEnd != -1) {
                    value = value.substring(9, cEnd);
                }
            }
            map.put(tag, value);
            pos = endTagStart + tag.length() + 3;
        }
        return map;
    }

    private static String escapeJson(String s) {
        if (s == null) return "";
        return s.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n");
    }
}

