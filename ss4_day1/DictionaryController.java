package ss4_day1;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class DictionaryController {

    private static final Map<String, String> dictionary = new HashMap<>();

    static {
        dictionary.put("hello", "xin chào");
        dictionary.put("apple", "quả táo");
        dictionary.put("dog", "con chó");
        dictionary.put("cat", "con mèo");
    }

    @GetMapping("/dictionary")
    public ResponseEntity<String> translate(@RequestParam String word) {

        String processedWord = word.trim().toLowerCase();

        if (dictionary.containsKey(processedWord)) {
            return ResponseEntity.ok(dictionary.get(processedWord));
        } else {
            return ResponseEntity.status(404)
                    .body("Không tìm thấy từ này trong từ điển.");
        }
    }
}