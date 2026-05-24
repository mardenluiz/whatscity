package com.mdn.whatscity.api.controller;

import com.mdn.whatscity.api.record.ChatInput;
import com.mdn.whatscity.api.record.ChatOutput;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import org.springframework.web.util.HtmlUtils;

@Controller
public class ChatController {


    @MessageMapping("new-message")
    @SendTo("/topic/whatschat")
    public ChatOutput newMessage(ChatInput input) {
        return new ChatOutput(HtmlUtils.htmlEscape(input.user() + ": " + input.message()));
    }
}
