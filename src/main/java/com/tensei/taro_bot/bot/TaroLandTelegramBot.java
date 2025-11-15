package com.tensei.taro_bot.bot;

import com.tensei.taro_bot.handler.command.TelegramCommandDispatcher;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.BotApiMethod;
import org.telegram.telegrambots.meta.api.methods.PartialBotApiMethod;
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

        try {
            handleUpdate(update);
        } catch (TelegramApiException e) {
            // TODO: log
            System.out.println(String.format("An error occurred: %s", e.getMessage()));
        }

    }

    @Override
    public String getBotUsername() {
        return "TaroLandBot";
    }

    private void handleUpdate(Update update) throws TelegramApiException {

        List<PartialBotApiMethod<?>> methods = commandDispatcher.dispatch(update);

        for (PartialBotApiMethod<?> method : methods) {
            if (method instanceof SendPhoto sendPhoto) {
                execute(sendPhoto);
            }
            else if (method instanceof BotApiMethod<?> botApiMethod) {
                execute(botApiMethod);
            }
        }

    }

}
