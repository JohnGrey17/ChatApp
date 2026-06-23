package chat.app.ChatApp;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MessageController {

    @GetMapping("/send")
    public String sendMessage(@RequestParam String text) throws Exception {
        MyWebSocketHandler.broadcast(text);
        return "Повідомлення відправлено: " + text;
    }
}