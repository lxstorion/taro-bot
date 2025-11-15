package com.tensei.taro_bot.handler.command.impl;

import com.tensei.taro_bot.handler.command.CommandHandler;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.PartialBotApiMethod;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;

import java.util.List;

@Component
public class HealthCommandHandler implements CommandHandler {
    @Override
    public List<PartialBotApiMethod<?>> handle(Update update) {
        return List.of(
                SendMessage.builder()
                        .chatId(update.getMessage().getChatId())
                        .text("Bot is up and ready to handle incoming messages")
                        .build()
        );
    }

    @Override
    public String getSupportedCommand() {
        return "/health";
    }
}
