package com.tensei.taro_bot.bot;

import com.tensei.taro_bot.handler.command.TelegramCommandDispatcher;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.BotApiMethod;
import org.telegram.telegrambots.meta.api.methods.PartialBotApiMethod;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.methods.send.SendPhoto;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

import java.util.List;

@Component
public class TaroLandTelegramBot extends TelegramLongPollingBot {

    private final TelegramCommandDispatcher commandDispatcher;

    public TaroLandTelegramBot(
            @Value("${bot.token}") String token,
            TelegramCommandDispatcher commandDispatcher
    ) {
        super(token);
        this.commandDispatcher = commandDispatcher;
    }

    @Override
    public void onUpdateReceived(Update update) {
        List<Object> apiMethods = handleUpdate(update);

        apiMethods.forEach(apiMethod -> {
            try {
                if (apiMethod instanceof BotApiMethod<?> method) {
                    sendApiMethod(method);
                }
                else if (apiMethod instanceof SendPhoto sendPhoto) {
                    execute(sendPhoto);
                }
            } catch (TelegramApiException e) {
                // TODO log this
                System.out.println(e.getMessage());

            }
        });
    }

    @Override
    public String getBotUsername() {
        return "TaroLandBot";
    }

    private List<Object> handleUpdate(Update update) {

        List<Object> apiMethods;

        try {
            apiMethods = commandDispatcher.dispatch(update);
        } catch (TelegramApiException e) {

            return List.of(
                    SendMessage.builder()
                            .chatId(update.getMessage().getChatId())
                            .text(e.getMessage())
                            .build()
            );

        }

        return apiMethods;

    }
}
