import java.io.IOException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class VersionController {

    @Value("classpath:version.txt")
    private Resource versionResource;

    @GetMapping("/version")
    public String getVersion() throws IOException {
        // 使用 InputStream 讀取，避免 jar 包內 getFile() 出錯
    	return new String(versionResource.getInputStream().readAllBytes()).trim();
    }
}

