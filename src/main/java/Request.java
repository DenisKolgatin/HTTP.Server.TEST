import java.io.InputStream;
import java.util.Map;

public class Request {
    private final String method;
    private final String path;
    private final Map<String,String> header;
    private final InputStream body;

    public Request(String method, String path, Map<String, String> header, InputStream body) {
        this.method = method;
        this.path = path;
        this.header = header;
        this.body = body;
    }

    public InputStream getBody() {
        return body;
    }

    public Map<String, String> getHeader() {
        return header;
    }

    public String getPath() {
        return path;
    }

    public String getMethod() {
        return method;
    }
}
