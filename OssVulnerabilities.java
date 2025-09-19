import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.io.IOUtils;
import org.yaml.snakeyaml.Yaml;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;

public class OssVulnerabilities {

    // Using a vulnerable library version (e.g., an old version of Jackson)
    public void vulnerableJackson() throws IOException {
        // VULNERABLE: Assumes usage of a vulnerable version of Jackson databind
        ObjectMapper mapper = new ObjectMapper();
        mapper.enableDefaultTyping(); // Vulnerable configuration
        String json = "{\"name\":\"John\", \"age\":30}";
        mapper.readValue(json, Object.class);
    }

    // Using vulnerable YAML loading
    public Map<String, Object> loadConfig(String configFile) throws IOException {
        // VULNERABLE: yaml.load() without safe loading
        Yaml yaml = new Yaml();
        try (InputStream in = new FileInputStream(configFile)) {
            return yaml.load(in);
        }
    }

    // Using a library with known SSL verification issues (simulation)
    public String fetchData(String url) throws IOException {
        // VULNERABLE: Simulating disabled SSL verification
        // In a real scenario, this would involve using a misconfigured HttpClient
        URL u = new URL(url);
        URLConnection conn = u.openConnection();
        // This doesn't disable SSL verification itself, but simulates the concept
        // of using a library insecurely.
        return IOUtils.toString(conn.getInputStream(), "UTF-8");
    }

    // Using a vulnerable XML parsing library (e.g., old Xerces)
    public void parseXmlUnsafe(String xmlString) throws Exception {
        // VULNERABLE: No protection against XML bombs/XXE
        // This depends on the specific XML parser configuration, which can be insecure by default
        javax.xml.parsers.DocumentBuilderFactory factory = javax.xml.parsers.DocumentBuilderFactory.newInstance();
        javax.xml.parsers.DocumentBuilder builder = factory.newDocumentBuilder();
        builder.parse(new org.xml.sax.InputSource(new java.io.StringReader(xmlString)));
    }

    // Example of a vulnerable dependency in a pom.xml (for context)
    public String getVulnerablePomXml() {
        return "<dependencies>\n" 
                + "    <!-- VULNERABLE: Known security vulnerabilities -->\n" 
                + "    <dependency>\n" 
                + "        <groupId>com.fasterxml.jackson.core</groupId>\n" 
                + "        <artifactId>jackson-databind</artifactId>\n" 
                + "        <version>2.9.8</version> <!-- CVE-2019-12384 -->\n" 
                + "    </dependency>\n" 
                + "    <dependency>\n" 
                + "        <groupId>org.yaml</groupId>\n" 
                + "        <artifactId>snakeyaml</artifactId>\n" 
                + "        <version>1.18</version> <!-- CVE-2017-18342 -->\n" 
                + "    </dependency>\n" 
                + "</dependencies>";
    }
}
