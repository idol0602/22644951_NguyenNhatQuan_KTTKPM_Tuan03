package Adapter;

// Simple implementation that expects an XML input and returns an XML response.
public class XmlServiceImpl implements XmlService {
    @Override
    public String sendXml(String xml) {
        // For demo, return a simple XML response containing the received XML as CDATA
        return "<response><status>ok</status><received><![CDATA[" + xml + "]]></received></response>";
    }
}

