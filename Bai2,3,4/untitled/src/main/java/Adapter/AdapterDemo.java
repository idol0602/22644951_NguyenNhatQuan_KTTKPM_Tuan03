package Adapter;

public class AdapterDemo {
    public static void main(String[] args) {
        System.out.println("--- Adapter Pattern Demo ---");

        // Case 1: JSON client wants to call an XML service
        XmlService xmlService = new XmlServiceImpl();
        JsonService xmlToJson = new XmlToJsonAdapter(xmlService);

        String jsonRequest = "{\"name\":\"John\",\"age\":\"30\"}";
        System.out.println("JSON client sending: " + jsonRequest);
        String jsonResponse = xmlToJson.sendJson(jsonRequest);
        System.out.println("JSON client received: " + jsonResponse);

        System.out.println();

        // Case 2: XML client wants to call a JSON service
        JsonService jsonService = new JsonServiceImpl();
        XmlService jsonToXml = new JsonToXmlAdapter(jsonService);

        String xmlRequest = "<person><name>Mary</name><age>25</age></person>";
        System.out.println("XML client sending: " + xmlRequest);
        String xmlResponse = jsonToXml.sendXml(xmlRequest);
        System.out.println("XML client received: " + xmlResponse);
    }
}

