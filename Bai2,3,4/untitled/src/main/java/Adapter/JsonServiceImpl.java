package Adapter;

// Simple implementation that expects a JSON input and returns a JSON response.
public class JsonServiceImpl implements JsonService {
    @Override
    public String sendJson(String json) {
        // For demo purposes, just wrap the received JSON in a response object
        return "{\"status\":\"ok\",\"received\":" + json + "}";
    }
}

